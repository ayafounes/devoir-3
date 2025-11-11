package com.aya.eventmicroservice.service;


import com.aya.eventmicroservice.dto.StageDto;
import org.springframework.stereotype.Component;
@Component
public class DeptFallBack implements APIClient {



    @Override
    public StageDto getStageById(Long id) {
        return null;
    }
}

