package com.example.binance;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import java.io.IOException;
import java.util.concurrent.ExecutionException;

@Component
public class BinanceWebSocketTickerStreamClient implements WebSocketHandler{
    @Value("${binance.websocket.base-url}")
    private String baseUrl;

    @Value("${binance.websocket.streams}")
    private String streams;

    private final WebSocketClient client;
    private final BinanceTickerMessageHandler messageHandler;
    private final BinanceWebSocketMessageSerDe messageSerDe;

    public BinanceWebSocketTickerStreamClient(BinanceTickerMessageHandler messageHandler, BinanceWebSocketMessageSerDe messageSerDe) {
        this.client = new StandardWebSocketClient();
        this.messageHandler = messageHandler;
        this.messageSerDe = messageSerDe;
    }

    public void connect(){
        var url = createStreamUrl();
        System.out.println("Connecting to "+url);
        try{
            client.execute(this, url).get();
            System.out.println("Connected to Binance WebSocket");
        }catch (InterruptedException | ExecutionException e){
            System.err.println("Failed to connect to Binance WebSocket: "+e.getMessage());
        }
    }
    private String createStreamUrl() {
        return baseUrl + "/stream?streams="+streams;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("WebSocket connection established");
    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        try{
            BinanceWebSocketMessage wsMessage = messageSerDe.deserialize(message);
            messageHandler.handleMessage(wsMessage);
        }catch (BinanceMessageSerializationException e){
            System.err.println("Error while handling message: "+ e.getMessage()
            );
        }
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        System.err.println("Transport error: " + exception.getMessage());
        try {
            if (session.isOpen()) {
                session.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing broken session: "+ e.getMessage());
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        System.out.println("WebSocket connection closed: "+ closeStatus);
        reconnect();
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }

    private void reconnect() {

        System.out.println("Reconnecting to Binance WebSocket...");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        connect();
    }
    public void sendMessage(String message, WebSocketSession session) {

        try {
            session.sendMessage(new TextMessage(message));
        } catch (Exception e) {
            System.out.println("Failed to send WebSocket message "+e.getMessage());
        }
    }
}
