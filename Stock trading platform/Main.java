public class Main {
    public static void main(String[] args) {

        Stock stock = new Stock("TCS", 3500);
        UserPortfolio user = new UserPortfolio();

        user.buyStock(stock.getSymbol(), 10);
        user.sellStock(stock.getSymbol(), 2);

        user.showPortfolio();
    }
}
