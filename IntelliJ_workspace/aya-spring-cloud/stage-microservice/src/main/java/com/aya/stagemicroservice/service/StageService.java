package com.aya.stagemicroservice.service;

import com.aya.stagemicroservice.dto.StageDto;

public interface StageService {
    StageDto getStageById(Long id);  // ✅ CHANGÉ : par ID au lieu de lieuStage
}