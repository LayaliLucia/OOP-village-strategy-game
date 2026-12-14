package resource;

public class Wood extends Resource {

    private String quality;

    public Wood(int resourceId, int quantity) {
        this(resourceId, quantity, "Common");
    }

    public Wood(int resourceId, int quantity, String quality) {
        super(resourceId, "Wood", quantity, 2.0);
        this.quality = quality;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public double calculateBuildingValue() {
        double multiplier = 1.0;
        if (quality.equals("Premium")) {
            multiplier = 1.5;
        } else if (quality.equals("Poor")) {
            multiplier = 0.5;
        }
        return getTotalValue() * multiplier;
    }

    public boolean isSuitableForConstruction() {
        return !quality.equals("Poor") && getQuantity() > 0;
    }
}
