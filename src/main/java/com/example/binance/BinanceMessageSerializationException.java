package com.example.binance;

public class BinanceMessageSerializationException extends RuntimeException {
    public BinanceMessageSerializationException(String message) {
        super(message);
    }
    public BinanceMessageSerializationException(String message,Throwable cause) {
        super(message, cause);
    }

}
