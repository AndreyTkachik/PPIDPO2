package ru.sbt.hw.rate_printer.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.sbt.hw.rate_printer.dto.RateResponse;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class RateScheduledService {

    private final RestTemplate restTemplate;
    private final String PROVIDER_URL = "http://currency-rate-provider/api/rate";
    private final Logger logger = LoggerFactory.getLogger(RateScheduledService.class);

    public RateScheduledService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Scheduled(fixedRate = 5000)
    public void fetchAndPrintRate() {
        try {
            RateResponse response = restTemplate.getForObject(PROVIDER_URL, RateResponse.class);

            if (response != null) {
                String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                logger.info("[{}] Курс {}: {}", time, response.currencyPair(), response.rate());
            }
        } catch (Exception e) {
            logger.error("Ошибка при получении ответа: {}", e.getMessage());
        }
    }
}
