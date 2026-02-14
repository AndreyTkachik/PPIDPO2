package ru.sbt.hw.currency_rate_provider.service;

import ru.sbt.hw.currency_rate_provider.dto.RateResponse;

public interface RateService {
    RateResponse getRate(String currencyPair);
}
