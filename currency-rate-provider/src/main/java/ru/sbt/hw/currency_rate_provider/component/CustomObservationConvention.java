package ru.sbt.hw.currency_rate_provider.component;

import io.micrometer.common.KeyValue;
import io.micrometer.common.KeyValues;
import org.springframework.http.server.observation.DefaultServerRequestObservationConvention;
import org.springframework.http.server.observation.ServerRequestObservationContext;
import org.springframework.stereotype.Component;

@Component
public class CustomObservationConvention extends DefaultServerRequestObservationConvention {

    @Override
    public KeyValues getLowCardinalityKeyValues(ServerRequestObservationContext context) {
        KeyValues keyValues = super.getLowCardinalityKeyValues(context);

        String clientId = context.getCarrier().getHeader("X-Client-Id");

        if (clientId == null || clientId.isEmpty()) {
            clientId = "unknown";
        }

        return keyValues.and(KeyValue.of("client_id", clientId));
    }

}
