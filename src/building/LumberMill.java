package building;

import inhabitant.Inhabitant;
import resource.Wood;

public class LumberMill extends ProductionBuilding {

    private int woodPerCycle;
    private int workersRequired;

    public LumberMill(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(100);
        this.woodPerCycle = 20;
        this.workersRequired = 2;
    }

    public int getWoodPerCycle() {
        return woodPerCycle;
    }

    @Override
    public int getWorkersRequired() {
        return workersRequired;
    }

    public Wood produceWood() {
        return new Wood(0, calculateWoodOutput());
    }

    public int calculateWoodOutput() {
        if (!canWork()) {
            return 0;
        }
        int output = (int) (woodPerCycle * getProductionRate() * getLevel());
        if (output > getProductionCapacity()) {
            output = getProductionCapacity();
        }
        return output;
    }

    public boolean assignWorker(Inhabitant worker) {
        return addWorker(worker);
    }

    @Override
    public Wood produce() {
        return produceWood();
    }

    @Override
    public String getType() {
        return "LumberMill";
    }
}
