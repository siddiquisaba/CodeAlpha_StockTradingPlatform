package com.alpha.stocktrading;
import java.time.LocalDateTime;

public class Transaction {

    private String stockSymbol;
    private String type;
    private int quantity;
    private double amount;
    private LocalDateTime dateTime;

    public Transaction(String stockSymbol,
                       String type,
                       int quantity,
                       double amount) {

        this.stockSymbol = stockSymbol;
        this.type = type;
        this.quantity = quantity;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return dateTime + 
        		" | " +
                type +
                " | " +
                stockSymbol +
                " | Qty: " +
                quantity +
                " | ₹" +
                amount;
    }
}
