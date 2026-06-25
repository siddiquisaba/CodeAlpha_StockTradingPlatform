package com.alpha.stocktrading;
import java.io.*;
import java.util.*;

public class TradingService {

    private Map<String,Stock> market =
            new HashMap<>();

    private Portfolio portfolio =
            new Portfolio();

    private List<Transaction> history =
            new ArrayList<>();

    private double balance = 100000;

    public TradingService() {

        market.put("TCS",
                new Stock("TCS",
                        "Tata Consultancy Services",
                        3500));

        market.put("INFY",
                new Stock("INFY",
                        "Infosys",
                        1800));

        market.put("RELIANCE",
                new Stock("RELIANCE",
                        "Reliance Industries",
                        2800));
    }

    public void displayStocks() {

        market.values()
                .forEach(System.out::println);
    }

    public void buyStock(String symbol,
                         int qty) {

        Stock stock = market.get(symbol);

        if(stock == null) {
            System.out.println("Stock Not Found");
            return;
        }

        double total =
                stock.getPrice() * qty;

        if(balance >= total) {

            balance -= total;

            portfolio.buyStock(symbol, qty);

            history.add(
                    new Transaction(
                            symbol,
                            "BUY",
                            qty,
                            total));

            System.out.println(
                    "Purchase Successful");
        }
        else {
            System.out.println(
                    "Insufficient Balance");
        }
    }

    public void sellStock(String symbol,
                          int qty) {

        Stock stock = market.get(symbol);

        if(stock == null)
            return;

        boolean sold =
                portfolio.sellStock(
                        symbol,
                        qty);

        if(sold) {

            double amount =
                    stock.getPrice() * qty;

            balance += amount;

            history.add(
                    new Transaction(
                            symbol,
                            "SELL",
                            qty,
                            amount));

            System.out.println(
                    "Sale Successful");
        }
        else {
            System.out.println(
                    "Not enough shares");
        }
    }

    public void viewPortfolio() {

        System.out.println(
                "\nPortfolio");

        portfolio.getHoldings()
                .forEach((k,v) ->
                        System.out.println(
                                k + " : " + v));

        System.out.println(
                "Balance : ₹" + balance);
    }

    public void viewHistory() {

        history.forEach(System.out::println);
    }

    public void savePortfolio()
            throws IOException {

        ObjectOutputStream out =
                new ObjectOutputStream(
                        new FileOutputStream(
                                "portfolio.dat"));

        out.writeObject(
                portfolio.getHoldings());

        out.close();
    }
}