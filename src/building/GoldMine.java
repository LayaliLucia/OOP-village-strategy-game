package building;

import inhabitant.Inhabitant;
import resource.Gold;

public class GoldMine extends ProductionBuilding {

    private int goldPerCycle;
    private int remainingGold;
    private int workersRequired;

    public GoldMine(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(150);
        this.goldPerCycle = 15;
        this.remainingGold = 1000;
        this.workersRequired = 2;
    }

    public int getGoldPerCycle() {
        return goldPerCycle;
    }

    public int getRemainingGold() {
        return remainingGold;
    }

    public void setRemainingGold(int remainingGold) {
        if (remainingGold >= 0) {
            this.remainingGold = remainingGold;
        }
    }

    @Override
    public int getWorkersRequired() {
        return workersRequired;
    }

    public Gold extractGold() {
        int amount = calculateGoldOutput();
        if (amount > remainingGold) {
            amount = remainingGold;
        }
        remainingGold -= amount;
        return new Gold(0, amount);
    }

    public int calculateGoldOutput() {
        if (!canWork()) {
            return 0;
        }
        int output = (int) (goldPerCycle * getProductionRate() * getLevel());
        if (output > getProductionCapacity()) {
            output = getProductionCapacity();
        }
        return output;
    }

    public boolean isDepleted() {
        return remainingGold <= 0;
    }

    public boolean assignWorker(Inhabitant worker) {
        return addWorker(worker);
    }

    @Override
    public Gold produce() {
        return extractGold();
    }

    @Override
    public String getType() {
        return "GoldMine";
    }
}
