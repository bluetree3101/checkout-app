package com.example.checkout_app;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SaleEntry {
    private int amount;
    private int cost;
    private LocalDateTime timestamp;

    public SaleEntry(int amount, int cost) {
        this.amount = amount;
        this.cost = cost;
        this.timestamp = LocalDateTime.now();
    }

    public int getAmount() {
        return amount;
    }

    public int getCost() {
        return cost;
    }

    public String getTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }
}