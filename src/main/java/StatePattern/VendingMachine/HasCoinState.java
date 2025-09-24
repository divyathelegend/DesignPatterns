package StatePattern.VendingMachine;

public class HasCoinState implements State{

    VendingMachine vendingMachine;

    public HasCoinState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin already inserted");
    }

    @Override
    public void selectProduct(String productCode, Integer amount) {
        if (vendingMachine.isInStock(productCode)) {
            System.out.println("Product not found");
            vendingMachine.setState(vendingMachine.getIdleState());
            return;
        } else if (vendingMachine.getProductPrice() > amount) {
            System.out.println("Not enough money");
            vendingMachine.setState(vendingMachine.getIdleState());
        } else {
            System.out.println("Product selected: " + productCode);
            vendingMachine.setSelectedProduct(productCode);
            vendingMachine.setState(vendingMachine.getDispenseProductState());
        }
    }

    @Override
    public void dispenseProduct(String productName, Integer quantity) {
        System.out.println("Please select a product first");
    }
}
