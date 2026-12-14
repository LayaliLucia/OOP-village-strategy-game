package resource;

public class Iron extends Resource {

    private String grade;

    public Iron(int resourceId, int quantity) {
        this(resourceId, quantity, "Standard");
    }

    public Iron(int resourceId, int quantity, String grade) {
        super(resourceId, "Iron", quantity, 3.0);
        this.grade = grade;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public double calculateMarketValue() {
        double multiplier = 1.0;
        if (grade.equals("Fine")) {
            multiplier = 1.4;
        } else if (grade.equals("Scrap")) {
            multiplier = 0.4;
        }
        return getTotalValue() * multiplier;
    }

    public boolean isSuitableForForging() {
        return !grade.equals("Scrap") && getQuantity() > 0;
    }
}
