package building;

import inhabitant.Inhabitant;
import resource.Iron;

public class IronMine extends ProductionBuilding {

    private int ironPerCycle;
    private int remainingIron;
    private int workersRequired;

    public IronMine(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(150);
        this.ironPerCycle = 10;
        this.remainingIron = 800;
        this.workersRequired = 2;
    }

    public int getIronPerCycle() {
        return ironPerCycle;
    }

    public int getRemainingIron() {
        return remainingIron;
    }

    public void setRemainingIron(int remainingIron) {
        if (remainingIron >= 0) {
            this.remainingIron = remainingIron;
        }
    }

    @Override
    public int getWorkersRequired() {
        return workersRequired;
    }

    public Iron extractIron() {
        int amount = calculateIronOutput();
        if (amount > remainingIron) {
            amount = remainingIron;
        }
        remainingIron -= amount;
        return new Iron(0, amount);
    }

    public int calculateIronOutput() {
        if (!canWork()) {
            return 0;
        }
        int output = (int) (ironPerCycle * getProductionRate() * getLevel());
        if (output > getProductionCapacity()) {
            output = getProductionCapacity();
        }
        return output;
    }

    public boolean isDepleted() {
        return remainingIron <= 0;
    }

    public boolean assignWorker(Inhabitant worker) {
        return addWorker(worker);
    }

    @Override
    public Iron produce() {
        return extractIron();
    }

    @Override
    public String getType() {
        return "IronMine";
    }
}
