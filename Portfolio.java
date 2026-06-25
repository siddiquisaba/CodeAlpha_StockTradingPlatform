package com.alpha.stocktrading;
import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    private Map<String,Integer> holdings =
            new HashMap<>();

    public void buyStock(String symbol,
                         int quantity) {

        holdings.put(symbol,
                holdings.getOrDefault(symbol,0)
                        + quantity);
    }

    public boolean sellStock(String symbol,
                             int quantity) {

        if(!holdings.containsKey(symbol))
            return false;

        int currentQty = holdings.get(symbol);

        if(currentQty < quantity)
            return false;

        holdings.put(symbol,
                currentQty - quantity);

        if(holdings.get(symbol) == 0)
            holdings.remove(symbol);

        return true;
    }

    public Map<String,Integer> getHoldings() {
        return holdings;
    }
}
