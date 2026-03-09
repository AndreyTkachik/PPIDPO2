package ru.sbt.hw.rate_printer.api.pact;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactBuilder;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.web.client.RestTemplate;
import ru.sbt.hw.rate_printer.dto.RateResponse;

import java.util.Map;

import static au.com.dius.pact.consumer.dsl.LambdaDsl.newJsonBody;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "currency-rate-provider")
public class PactTest {

    @Pact(consumer = "rate-printer")
    public V4Pact createPact(PactBuilder builder) {
        return builder
                .usingLegacyDsl()
                .given("rate exists")
                .uponReceiving("a request for current rate")
                .path("/api/rate")
                .method("GET")
                .willRespondWith()
                .status(200)
                .headers(Map.of("Content-Type", "application/json"))
                .body(newJsonBody(body -> {
                    body.stringType("currencyPair", "USDRUB");
                    body.numberType("rate", 65.5);
                }).build())
                .toPact()
                .asV4Pact().get();
    }

    @Test
    @PactTestFor(pactMethod = "createPact", port = "8888")
    void testGetRate(MockServer mockServer) {
        RestTemplate restTemplate = new RestTemplate();
        RateResponse response = restTemplate.getForObject(mockServer.getUrl() + "/api/rate", RateResponse.class);

        assertEquals("USDRUB", response.currencyPair());
    }
}