package com.gyarsilalsolanki011.portfolio.scheduler;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Component
@Slf4j
public class RenderKeepAliveScheduler {

    private final HttpClient httpClient;

    @Value("${render.keep-alive.url}")
    private String keepAliveUrl;

    public RenderKeepAliveScheduler() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    @Scheduled(
            initialDelayString = "${render.keep-alive.initial-delay-ms:60000}",
            fixedRateString = "${render.keep-alive.interval-ms:600000}"
    )
    public void pingRenderService() {

        try {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(keepAliveUrl))
                    .timeout(Duration.ofSeconds(15))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() >= 200 &&
                    response.statusCode() < 300) {

                log.info(
                        "Render keep-alive successful. Status: {}",
                        response.statusCode()
                );

            } else {

                log.warn(
                        "Render keep-alive failed. Status: {}, Response: {}",
                        response.statusCode(),
                        response.body()
                );
            }

        } catch (Exception exception) {

            log.error(
                    "Render keep-alive request failed: {}",
                    exception.getMessage(),
                    exception
            );
        }
    }
}