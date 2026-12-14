package resource;

import java.io.Serializable;

public class Resource implements Serializable {

    private static final long serialVersionUID = 1L;

    private int resourceId;
    private String name;
    private int quantity;
    private double unitValue;

    public Resource(int resourceId, String name, int quantity) {
        this(resourceId, name, quantity, 1.0);
    }

    public Resource(int resourceId, String name, int quantity, double unitValue) {
        this.resourceId = resourceId;
        this.name = name;
        setQuantity(quantity);
        setUnitValue(unitValue);
    }

    public int getResourceId() {
        return resourceId;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public double getUnitValue() {
        return unitValue;
    }

    public void setUnitValue(double unitValue) {
        if (unitValue > 0) {
            this.unitValue = unitValue;
        }
    }

    public void addQuantity(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    public boolean removeQuantity(int amount) {
        if (amount > 0 && isAvailable(amount)) {
            quantity -= amount;
            return true;
        }
        return false;
    }

    public double getTotalValue() {
        return quantity * unitValue;
    }

    public boolean isAvailable(int amount) {
        return amount >= 0 && quantity >= amount;
    }
}
