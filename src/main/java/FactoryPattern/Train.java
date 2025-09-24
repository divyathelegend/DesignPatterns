package FactoryDesignPattern;

public class Train implements Transport {
    @Override
    public void deliver() {
        System.out.println("Delivering by train");
    }
}
