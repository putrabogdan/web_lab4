package com.example.websocket;

import com.example.binance.BinanceTickerMessage;
import com.example.binance.BinanceTickerUpdateListener;
import com.example.binance.BinanceWebSocketMessage;
import com.example.binance.BinanceWebSocketMessageSerDe;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class UserSessionStore implements BinanceTickerUpdateListener {

    private final Map<String, UserSession> sessions = new HashMap<>();
    private final BinanceWebSocketMessageSerDe mapper;

    public UserSessionStore(BinanceWebSocketMessageSerDe mapper) {
        this.mapper = mapper;
    }


    public void addSession(WebSocketSession session, String userId) {
        sessions.put(session.getId(), new UserSession(session, userId));
    }

    public void removeSession(String id)
    {
        sessions.remove(id);
    }
    @Override
    public void onUpdate(BinanceWebSocketMessage message) {

        var response =ticker.Ticker.BinanceTickerMessage
                        .newBuilder()
                        .setCoin(message.getSymbol())
                        .setPrice(Double.parseDouble(message.getPrice()))
                        .setTimestamp(message.getEventTime())
                        .build();

        byte[] bytes = response.toByteArray();
        BinaryMessage binaryMessage = new BinaryMessage(bytes);

        sessions.values().forEach(session -> {
            try {
                if (session.getSession().isOpen()) {
                    session.getSession().sendMessage(binaryMessage);
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        }
}
