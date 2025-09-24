package ObserverPattern.StockPrices;

public class Inverstor1 implements Observers{

    @Override
    public void update(Double price){
        System.out.println("Investor 1 has been notified of the stock price change to: " + price);

    }
}
