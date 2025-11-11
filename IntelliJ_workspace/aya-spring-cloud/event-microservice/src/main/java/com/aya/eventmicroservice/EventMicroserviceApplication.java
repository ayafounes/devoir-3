package com.aya.eventmicroservice;

import com.aya.eventmicroservice.config.Configuration;
import com.aya.eventmicroservice.entities.Event;
import com.aya.eventmicroservice.repos.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients
@SpringBootApplication
@EnableConfigurationProperties(Configuration.class)
public class EventMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(EventRepository eventRepository) {
        return args -> {
            // ✅ CHANGÉ : utiliser stageId au lieu de lieuStage
            eventRepository.save(Event.builder()
                    .nomEvent("Festival de musique")
                    .nomPres("Lana Del Rey")
                    .stageId(1L)  // ✅ Assurez-vous que le stage avec ID=1 existe
                    .build());
        };
    }

    @Bean
    public WebClient webClient() {
        return WebClient.builder().build();
    }

    @Bean
    public Configuration configuration() {
        return new Configuration();
    }
}