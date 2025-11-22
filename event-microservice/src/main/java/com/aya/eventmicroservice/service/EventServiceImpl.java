package com.aya.eventmicroservice.service;

import com.aya.eventmicroservice.dto.APIResponseDto;
import com.aya.eventmicroservice.dto.EventDto;
import com.aya.eventmicroservice.dto.StageDto;
import com.aya.eventmicroservice.entities.Event;
import com.aya.eventmicroservice.repos.EventRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class EventServiceImpl implements EventService {
    private EventRepository eventRepository;
    private APIClient apiClient;


    @Override
    public APIResponseDto getEventById(Long id) {
        String dname;
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));

        StageDto stageDto = apiClient.getStageById(event.getStageId());
        if (stageDto == null)
            dname="NOT AVAILABLE";
        else
            dname = stageDto.getNomStage();

        EventDto eventDto = new EventDto(
                event.getId(),
                event.getNomEvent(),
                event.getNomPres(),
                event.getStageId(),
                dname
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEventDto(eventDto);
        apiResponseDto.setStageDto(stageDto);

        return apiResponseDto;
    }
}