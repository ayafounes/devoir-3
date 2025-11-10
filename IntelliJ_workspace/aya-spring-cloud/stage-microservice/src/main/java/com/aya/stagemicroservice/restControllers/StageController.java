package com.aya.stagemicroservice.restControllers;

import com.aya.stagemicroservice.config.Configuration;
import com.aya.stagemicroservice.dto.StageDto;
import com.aya.stagemicroservice.service.StageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stages")
public class StageController {

    private final StageService stageService;

    @Value("${build.version}")
    private String buildVersion;

    private final Configuration configuration;

    @Autowired
    public StageController(StageService stageService, Configuration configuration) {
        this.stageService = stageService;
        this.configuration = configuration;
    }

    @GetMapping("{lieuStage}")
    public ResponseEntity<StageDto> getStageBylieuStage(@PathVariable("lieuStage") String lieuStage) {
        return new ResponseEntity<>(stageService.getStageBylieuStage(lieuStage), HttpStatus.OK);
    }

    @GetMapping("/version")
    public ResponseEntity<String> version() {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        // Affiche les valeurs injectées depuis Config Server
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName() + " " + configuration.getEmail());
    }
}
