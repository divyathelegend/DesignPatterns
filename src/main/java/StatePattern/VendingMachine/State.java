package StatePattern.VendingMachine;

public interface State {

    public void insertCoin();
    public void selectProduct(String productCode, Integer amount);
    public void dispenseProduct(String productName, Integer quantity);
}
