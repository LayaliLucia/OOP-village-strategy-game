package building;

import interfaces.Defendable;

public class VillageHall extends Building implements Defendable {

    private int maxVillageLevel;
    private int upgradeRequirement;
    private double taxRate;

    public VillageHall(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(300);
        setMaxHealth(200);
        setHealth(200);
        this.maxVillageLevel = 10;
        this.upgradeRequirement = 150;
        this.taxRate = 0.05;
    }

    public int getMaxVillageLevel() {
        return maxVillageLevel;
    }

    public int getUpgradeRequirement() {
        return upgradeRequirement;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean upgradeVillageHall() {
        if (getLevel() >= maxVillageLevel) {
            return false;
        }
        return upgrade();
    }

    public double calculateTax() {
        if (!isWorking()) {
            return 0;
        }
        return taxRate * 100 * getLevel();
    }

    public boolean unlockBuilding(String buildingName) {
        if (buildingName.equals("Cannon") || buildingName.equals("Iron Mine")) {
            return getLevel() >= 2;
        }
        return !buildingName.equals("Village Hall");
    }

    public int getVillageLevelLimit() {
        int limit = getLevel() + 1;
        if (limit > maxVillageLevel) {
            limit = maxVillageLevel;
        }
        return limit;
    }

    @Override
    public void defend() {
        repair(getMaxHealth() / 20);
    }

    @Override
    public String getType() {
        return "VillageHall";
    }
}
