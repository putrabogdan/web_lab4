package com.example.binance;

public class BinanceTickerMessage {
    private String coin;
    private Double price;
    private Long timestamp;

    public BinanceTickerMessage() {
    }

    public BinanceTickerMessage(
            String coin,
            Double price,
            Long timestamp
    ) {
        this.coin = coin;
        this.price = price;
        this.timestamp = timestamp;
    }

    public String getCoin() {
        return coin;
    }

    public void setCoin(String coin) {
        this.coin = coin;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }
}
