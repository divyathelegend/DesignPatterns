package StatePattern.VendingMachine;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {

    State idleState;
    State hasCoinState;
    State outOfStockState;
    State dispensingState;
    State currentState;

    String selectedProduct;
    Integer stock;

    Map<String,Integer> inventory = new HashMap<>();

    public VendingMachine() {
        idleState = new IdleState(this);
        hasCoinState = new HasCoinState(this);
        outOfStockState = new OutOfStockState(this);
        currentState = idleState;

        inventory.put("Coke", 2);
        inventory.put("Pepsi", 1);
    }
    public void addProduct(String productCode, Integer price) {
        inventory.put(productCode, price);
    }
    public Integer getProductPrice() {
        return inventory.get(selectedProduct);
    }

    public boolean isInStock(String productName) {
        return inventory.get(productName) > 0;
    }

    public  void setState(State currentState) {
        this.currentState = currentState;
    }

    public State getHasCoinState() {
        return hasCoinState;
    }

    public State getIdleState() {
        return idleState;
    }
    public State getOutOfStockState() {
        return outOfStockState;
    }

    public State getDispenseProductState() {
        return dispensingState;
    }

    public void setSelectedProduct(String productName){
        this.selectedProduct = selectedProduct;
    }
    public String getSelectedProduct() {
        return selectedProduct;
    }
    public boolean isEmpty() {
        for (Integer quantity : inventory.values()) {
            if (quantity > 0) {
                return false;
            }
        }
        return true;
    }
    public void dispensedProduct(String productName, Integer quantity) {
        if (inventory.get(productName) >= quantity) {
            inventory.put(productName, inventory.get(productName) - quantity);
            System.out.println("Dispensed " + quantity + " of " + productName);
        } else {
            System.out.println("Not enough stock for " + productName);
        }
    }


}
