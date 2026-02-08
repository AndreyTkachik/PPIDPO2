package ru.sbt.hw.currency_rate_provider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.sbt.hw.currency_rate_provider.dto.RateResponse;

import java.util.concurrent.ThreadLocalRandom;

@RestController
public class RateController {

    private double rate = 50.00;

    @GetMapping("/api/rate")
    public RateResponse getCurrentRate() {
        double randomOffset = ThreadLocalRandom.current().nextDouble(-10.0, 10.0);
        rate = rate + randomOffset;

        if (rate <= 0.0) {
            rate = 0.0;
        }

        return new RateResponse("USDRUB", rate);
    }

}
