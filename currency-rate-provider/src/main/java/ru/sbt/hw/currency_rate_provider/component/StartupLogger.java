package ru.sbt.hw.currency_rate_provider.component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class StartupLogger {

    private final Logger logger = LoggerFactory.getLogger(StartupLogger.class);

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReadyEvent() {
        String version = "0.0.1-SNAPSHOT";
        logger.info("CurrentRateProvide запущен. Версия: {}", version);
    }
}
