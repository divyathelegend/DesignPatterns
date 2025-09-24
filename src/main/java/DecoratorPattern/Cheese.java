package DecoratorPattern;

public class Cheese extends PizzaDecorator{

    public Cheese(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " Cheese added";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 20.00 ;
    }

}
