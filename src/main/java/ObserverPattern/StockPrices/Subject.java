package ObserverPattern.StockPrices;

public interface Subject {


    public void registerObserver(Observers observer);
    public void removeObserver(Observers observer);
    public void notifyObservers();

}
