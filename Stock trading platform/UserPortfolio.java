import java.util.*;

public class UserPortfolio {

    private Map<String, Integer> holdings = new HashMap<>();

    public void buyStock(String symbol, int qty) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + qty);
    }

    public void sellStock(String symbol, int qty) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) - qty);
    }

    public void showPortfolio() {
        System.out.println("Portfolio:");
        for (String s : holdings.keySet()) {
            System.out.println(s + " : " + holdings.get(s));
        }
    }
}
