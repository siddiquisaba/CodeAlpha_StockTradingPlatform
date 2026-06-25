package com.alpha.stocktrading;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)
            throws Exception {

        Scanner sc = new Scanner(System.in);

        TradingService service =
                new TradingService();

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");

            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    service.displayStocks();
                    break;

                case 2:
                    System.out.print("Symbol: ");
                    service.buyStock(
                            sc.next().toUpperCase(),
                            sc.nextInt());
                    break;

                case 3:
                    System.out.print("Symbol: ");
                    service.sellStock(
                            sc.next().toUpperCase(),
                            sc.nextInt());
                    break;

                case 4:
                    service.viewPortfolio();
                    break;

                case 5:
                    service.viewHistory();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;
            }

        } while(choice != 6);

        sc.close();
    }
}
