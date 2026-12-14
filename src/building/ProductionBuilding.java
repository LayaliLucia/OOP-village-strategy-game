package building;

import inhabitant.Inhabitant;
import resource.Resource;

public abstract class ProductionBuilding extends Building {

    public static final int MAX_WORKERS = 10;

    private double productionRate;
    private int productionCapacity;
    private boolean isProducing;

    private Inhabitant[] workers;
    private int workerCount;

    public ProductionBuilding(int buildingId, String name) {
        super(buildingId, name);
        this.productionRate = 1.0;
        this.productionCapacity = 100;
        this.isProducing = false;
        this.workers = new Inhabitant[MAX_WORKERS];
        this.workerCount = 0;
    }

    public double getProductionRate() {
        return productionRate;
    }

    public int getProductionCapacity() {
        return productionCapacity;
    }

    public boolean isProducing() {
        return isProducing;
    }

    public int getWorkersRequired() {
        return 1;
    }

    public int getWorkerCount() {
        return workerCount;
    }

    public boolean isStaffed() {
        return workerCount >= getWorkersRequired();
    }

    protected boolean canWork() {
        return isProducing && isWorking() && isStaffed();
    }

    public boolean addWorker(Inhabitant worker) {
        if (worker == null || !worker.isAvailable() || !worker.isAlive() || workerCount >= getWorkersRequired()) {
            return false;
        }
        workers[workerCount] = worker;
        workerCount++;
        worker.performTask();
        return true;
    }

    public void removeAllWorkers() {
        for (int i = 0; i < workerCount; i++) {
            workers[i].setAvailable(true);
            workers[i] = null;
        }
        workerCount = 0;
    }

    public void startProduction() {
        if (isWorking()) {
            isProducing = true;
        }
    }

    public void stopProduction() {
        isProducing = false;
    }

    public Resource produce() {
        return new Resource(0, "Goods", (int) calculateProduction());
    }

    public double calculateProduction() {
        if (!canWork()) {
            return 0;
        }
        double output = productionRate * 10 * getLevel();
        if (output > productionCapacity) {
            output = productionCapacity;
        }
        return output;
    }

    @Override
    public boolean construct() {
        if (super.construct()) {
            startProduction();
            return true;
        }
        return false;
    }
}
