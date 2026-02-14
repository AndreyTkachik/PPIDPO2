package ru.sbt.hw.currency_rate_provider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.sbt.hw.currency_rate_provider.dto.RateResponse;
import ru.sbt.hw.currency_rate_provider.service.RateService;

@RestController
public class RateController {

    private final RateService rateService;

    public RateController(RateService rateService) {
        this.rateService = rateService;
    }

    @GetMapping("/api/rate")
    public RateResponse getCurrentRate() {
        return rateService.getRate("USDRUB");
    }

}
