package com.example.websocket;

import org.springframework.web.socket.WebSocketSession;

public class UserSession {
    private WebSocketSession session;
    private String userId;

    public UserSession(WebSocketSession session, String userId) {
        this.session = session;
        this.userId = userId;
    }

    public WebSocketSession getSession() {
        return session;
    }

    public void setSession(WebSocketSession session) {
        this.session = session;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
