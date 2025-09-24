package ObserverPattern.StockPrices;

import java.util.ArrayList;
import java.util.List;

public  class StockPriceUpdate implements  Subject {

    List<Observers> investors = new ArrayList<>();
    private double stockPrice;


    public void setStockPrice(double stockPrice) {
        this.stockPrice = stockPrice;
        notifyObservers();
    }


    @Override
    public void registerObserver(Observers observer) {
        investors.add(observer);
    }

    @Override
    public void removeObserver(Observers observer) {
        investors.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for(Observers observer : investors) {
            observer.update(stockPrice);
        }
    }



}

