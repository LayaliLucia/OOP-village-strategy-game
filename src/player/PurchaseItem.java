package player;

import java.io.Serializable;
import interfaces.Costly;

public class PurchaseItem implements Costly, Serializable {

    private static final long serialVersionUID = 1L;

    public static final String PENDING = "PENDING";
    public static final String COMPLETED = "COMPLETED";
    public static final String CANCELLED = "CANCELLED";

    private int itemId;
    private String itemName;
    private double price;
    private String purchaseDate;
    private String status;

    public PurchaseItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.purchaseDate = "";
        this.status = PENDING;
    }

    public PurchaseItem(int itemId, String itemName, double price, String purchaseDate, String status) {
        this(itemId, itemName, price);
        this.purchaseDate = purchaseDate;
        this.status = status;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public String getStatus() {
        return status;
    }

    public boolean validatePurchase() {
        return price > 0 && itemName != null && itemName.trim().length() > 0 && status.equals(PENDING);
    }

    public void completePurchase(String date) {
        if (validatePurchase()) {
            status = COMPLETED;
            purchaseDate = date;
        }
    }

    public void cancelPurchase() {
        if (status.equals(PENDING)) {
            status = CANCELLED;
        }
    }

    public String getReceipt() {
        String date = purchaseDate;
        if (date.length() == 0) {
            date = "-";
        }
        String receipt = "";
        receipt += "==========================================\n";
        receipt += "            VILLAGE GAME RECEIPT\n";
        receipt += "==========================================\n";
        receipt += " Receipt No : " + itemId + "\n";
        receipt += " Item       : " + itemName + "\n";
        receipt += " Date       : " + date + "\n";
        receipt += " Status     : " + status + "\n";
        receipt += "------------------------------------------\n";
        receipt += " TOTAL      : " + calculateCost() + " gold\n";
        receipt += "==========================================";
        return receipt;
    }

    @Override
    public double calculateCost() {
        return price;
    }
}
