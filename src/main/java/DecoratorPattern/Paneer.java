package DecoratorPattern;

public class Paneer extends PizzaDecorator{

    public Paneer(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + "Panner added";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 10.00;
    }
}
