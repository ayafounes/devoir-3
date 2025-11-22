package com.aya.stagemicroservice.service;

import com.aya.stagemicroservice.dto.StageDto;
import com.aya.stagemicroservice.entities.Stage;
import com.aya.stagemicroservice.repos.StageRepository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class StageServiceImpl implements StageService {

    private StageRepository stageRepository;

    @Override
    public StageDto getStageById(Long id) {
        Stage st = stageRepository.findById(id).get();

        StageDto stageDto = new StageDto(
                st.getId(),
                st.getNomStage(),
                st.getLieuStage()
        );
        return stageDto;
    }
}
//.orElseThrow(() -> new RuntimeException("Stage not found with id: " + id));