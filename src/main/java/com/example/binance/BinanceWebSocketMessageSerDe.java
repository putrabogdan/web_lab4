package com.example.binance;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketMessage;
import tools.jackson.databind.ObjectMapper;

@Component
public class BinanceWebSocketMessageSerDe{
    private final ObjectMapper objectMapper;

    public BinanceWebSocketMessageSerDe(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public BinanceWebSocketMessage deserialize(WebSocketMessage<?> message) {

        if (!(message instanceof TextMessage textMessage)) {
            throw new BinanceMessageSerializationException("Unsupported WebSocket message type");
        }
        try {
            String payload = textMessage.getPayload();
            return objectMapper.readValue(payload,BinanceWebSocketMessage.class);

        } catch (Exception e) {
            throw new BinanceMessageSerializationException("Failed to deserialize Binance message", e);
        }
    }

    public String serialize(BinanceTickerMessage message) {
        try {
            return objectMapper.writeValueAsString(message);

        } catch (Exception e) {
            throw new BinanceMessageSerializationException("Failed to serialize Binance message", e);
        }
    }
}
