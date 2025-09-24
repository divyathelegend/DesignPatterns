package ObserverPattern.StockPrices;

public class Inverstor3 implements  Observers{
    @Override
    public void update(Double price) {
        System.out.println("Investor 3 has been notified of the stock price change to: " + price);
    }
}
