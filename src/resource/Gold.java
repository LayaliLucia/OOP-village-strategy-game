package resource;

public class Gold extends Resource {

    private double purity;

    public Gold(int resourceId, int quantity) {
        this(resourceId, quantity, 0.9);
    }

    public Gold(int resourceId, int quantity, double purity) {
        super(resourceId, "Gold", quantity, 5.0);
        setPurity(purity);
    }

    public double getPurity() {
        return purity;
    }

    public void setPurity(double purity) {
        if (purity > 0 && purity <= 1) {
            this.purity = purity;
        }
    }

    public double calculatePurityValue() {
        return getTotalValue() * purity;
    }

    public double calculateMarketValue() {
        return calculatePurityValue() * 1.1;
    }
}
