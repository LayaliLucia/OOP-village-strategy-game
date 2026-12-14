package building;

import inhabitant.Farmer;

public class Farm extends Building {

    private int foodPerCycle;
    private int fieldCapacity;
    private int farmerCount;
    private Farmer[] farmers;

    public Farm(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(80);
        this.foodPerCycle = 10;
        this.fieldCapacity = 5;
        this.farmers = new Farmer[fieldCapacity];
        this.farmerCount = 0;
    }

    public int getFoodPerCycle() {
        return foodPerCycle;
    }

    public int getFieldCapacity() {
        return fieldCapacity;
    }

    public int getFarmerCount() {
        return farmerCount;
    }

    public Farmer getFarmer(int index) {
        if (index >= 0 && index < farmerCount) {
            return farmers[index];
        }
        return null;
    }

    public boolean hasFarmer(Farmer farmer) {
        for (int i = 0; i < farmerCount; i++) {
            if (farmers[i] == farmer) {
                return true;
            }
        }
        return false;
    }

    public int produceFood() {
        if (!isWorking()) {
            return 0;
        }
        return calculateFoodOutput();
    }

    public boolean assignFarmer(Farmer farmer) {
        if (farmer == null || !farmer.isAvailable() || !farmer.isAlive() || farmerCount >= farmers.length) {
            return false;
        }
        farmers[farmerCount] = farmer;
        farmerCount++;
        farmer.performTask();
        return true;
    }

    public void removeFarmer(Farmer farmer) {
        for (int i = 0; i < farmerCount; i++) {
            if (farmers[i] == farmer) {
                for (int j = i; j < farmerCount - 1; j++) {
                    farmers[j] = farmers[j + 1];
                }
                farmers[farmerCount - 1] = null;
                farmerCount--;
                farmer.setAvailable(true);
                return;
            }
        }
    }

    public void removeAllFarmers() {
        while (farmerCount > 0) {
            removeFarmer(farmers[0]);
        }
    }

    public int calculateFoodOutput() {
        int total = foodPerCycle * getLevel();
        for (int i = 0; i < farmerCount; i++) {
            if (farmers[i].isAlive()) {
                total += farmers[i].calculateFoodOutput();
            }
        }
        return total;
    }

    @Override
    public String getType() {
        return "Farm";
    }
}
