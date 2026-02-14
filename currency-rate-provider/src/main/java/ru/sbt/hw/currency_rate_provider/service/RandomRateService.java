package ru.sbt.hw.currency_rate_provider.service;

import org.springframework.stereotype.Service;
import ru.sbt.hw.currency_rate_provider.dto.RateResponse;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class RandomRateService implements RateService {

    private double rate = 50.00;

    @Override
    public RateResponse getRate(String currencyPair) {
        double randomOffset = ThreadLocalRandom.current().nextDouble(-10.0, 10.0);
        rate = rate + randomOffset;

        if (rate <= 0.0) {
            rate = 0.0;
        }

        return new RateResponse(currencyPair, rate);
    }
}
