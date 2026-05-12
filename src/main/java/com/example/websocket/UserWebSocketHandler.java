package com.example.websocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;

@Component
public class UserWebSocketHandler extends TextWebSocketHandler {

    private final UserSessionStore sessionStore;

    @Autowired
    public UserWebSocketHandler(UserSessionStore sessionStore){
        this.sessionStore = sessionStore;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session){
        String userId = (String) session.getAttributes().get("userId");
        if(userId == null){
            try{
                session.close(CloseStatus.POLICY_VIOLATION.withReason("Unauthorized: Invalid or missing userId"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            return;
        }
        System.out.println("Connection established for session: "+session.getId()+" userId: "+userId);
        sessionStore.addSession(session, userId);
    }
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status){
        sessionStore.removeSession(session.getId());
        System.out.println("Connection closed for session: "+session.getId());
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception){
        sessionStore.removeSession(session.getId());
        System.out.println("Transport error for session: "+session.getId()+", error: "+exception.getMessage());
    }
}
