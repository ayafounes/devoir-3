package com.aya.stagemicroservice.restControllers;

import com.aya.stagemicroservice.config.Configuration;
import com.aya.stagemicroservice.dto.StageDto;
import com.aya.stagemicroservice.service.StageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stages")
public class StageController {

    private final StageService stageService;

    @Autowired
    public StageController(StageService stageService, Configuration configuration) {
        this.stageService = stageService;
    }

    // ✅ CHANGÉ : Recherche par ID au lieu de lieuStage
    @GetMapping("/{id}")
    public ResponseEntity<StageDto> getStageById(@PathVariable("id") Long id) {
        return new ResponseEntity<>(stageService.getStageById(id), HttpStatus.OK);
    }

//    @GetMapping("/version")
//    public ResponseEntity<String> version() {
//        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//
//    @GetMapping("/author")
//    public ResponseEntity<String> retrieveAuthorInfo() {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(configuration.getName() + " " + configuration.getEmail());
//    }
}