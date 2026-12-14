package inhabitant;

import building.Farm;
import interfaces.ResourceGatherer;
import resource.Resource;

public class Farmer extends Inhabitant implements ResourceGatherer {

    private double farmingRate;
    private int assignedFieldCount;
    private boolean planted;

    public Farmer(int inhabitantId, String name) {
        super(inhabitantId, name);
        this.farmingRate = 1.0;
        this.assignedFieldCount = 1;
    }

    public double getFarmingRate() {
        return farmingRate;
    }

    public int getAssignedFieldCount() {
        return assignedFieldCount;
    }

    @Override
    public String getRole() {
        return "Farmer";
    }

    public int workAtFarm(Farm farm) {
        if (!farm.hasFarmer(this)) {
            farm.assignFarmer(this);
        }
        plantCrops();
        return harvestCrops();
    }

    public void plantCrops() {
        planted = true;
    }

    public int harvestCrops() {
        if (planted) {
            planted = false;
            return calculateFoodOutput();
        }
        return 0;
    }

    public int calculateFoodOutput() {
        return (int) (farmingRate * assignedFieldCount * 5);
    }

    @Override
    public Resource gatherResource() {
        return new Resource(0, "Food", calculateFoodOutput());
    }
}
