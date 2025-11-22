package com.aya.eventmicroservice.service;

import com.aya.eventmicroservice.dto.APIResponseDto;

public interface EventService {
    APIResponseDto getEventById(Long id);
}