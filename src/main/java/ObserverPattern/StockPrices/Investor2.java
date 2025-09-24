package ObserverPattern.StockPrices;

public class Investor2 implements Observers{
    @Override
    public void update(Double price) {
        System.out.println("Investor 2 has been notified of the stock price change to: " + price);
    }
}
