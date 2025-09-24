package StatePattern.VendingMachine;

public class DispenseProductState implements State{
    VendingMachine vendingMachine;

    public DispenseProductState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin already inserted");
    }

    @Override
    public void selectProduct(String productCode, Integer amount) {
        System.out.println("Product already selected");
    }

    @Override
    public void dispenseProduct(String productName, Integer quantity) {
        String product = vendingMachine.getSelectedProduct();
        vendingMachine.dispensedProduct( productName, quantity);
        System.out.println("Dispensed: " + product);

        if (vendingMachine.isEmpty()) {
            vendingMachine.setState(vendingMachine.getOutOfStockState());
        } else {
            vendingMachine.setState(vendingMachine.getIdleState());
        }
    }
}
