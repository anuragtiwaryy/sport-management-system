package com.demo.sbs.service.client;

import com.demo.sbs.dto.SportsApiResponse;
import com.demo.sbs.exception.ApiException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class SportsApiClient {

    private final WebClient webClient;

    @Value("${sports.fetch_url}")
    private String sportsUrl;

    public SportsApiResponse fetchSportsFromExternalAPI() {
        try {
            return webClient.get()
                    .uri(sportsUrl)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .bodyToMono(SportsApiResponse.class)
                    .block();
        } catch (Exception ex) {
            log.error("Failed to fetch sports from API", ex);
            throw new ApiException("Unable to fetch sports from external API");
        }
    }

}
