package StatePattern.VendingMachine;

public class IdleState implements State{

    VendingMachine vendingMachine;

    public IdleState  (VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin inserted");
        vendingMachine.setState(vendingMachine.getHasCoinState());
    }

    @Override
    public void selectProduct(String productCode, Integer amount) {
        System.out.println("Please insert a coin first");
    }

    @Override
    public void dispenseProduct(String productName, Integer quantity) {
        System.out.println("Please select a product first");
    }


}
