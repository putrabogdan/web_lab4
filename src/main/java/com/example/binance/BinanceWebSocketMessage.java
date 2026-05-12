package com.example.binance;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.databind.JsonNode;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BinanceWebSocketMessage {

    @JsonProperty("data")
    private JsonNode data;

    public String getPrice() {
        return data.get("p").asText();
    }

    public String getSymbol() {
        return data.get("s").asText();
    }

    public long getEventTime() {
        return data.get("E").asLong();
    }
}
