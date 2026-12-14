package inhabitant;

import building.StorageBuilding;
import interfaces.ResourceGatherer;
import resource.Resource;
import resource.Wood;

public class Collector extends Inhabitant implements ResourceGatherer {

    private double collectionRate;
    private int carryingCapacity;
    private Resource carried;

    public Collector(int inhabitantId, String name) {
        super(inhabitantId, name);
        this.collectionRate = 1.0;
        this.carryingCapacity = 20;
    }

    public double getCollectionRate() {
        return collectionRate;
    }

    public int getCarryingCapacity() {
        return carryingCapacity;
    }

    @Override
    public String getRole() {
        return "Collector";
    }

    public int collectResource(Resource resource) {
        int amount = calculateCollectionAmount();
        if (amount > resource.getQuantity()) {
            amount = resource.getQuantity();
        }
        if (amount > 0 && resource.removeQuantity(amount)) {
            carried = new Resource(resource.getResourceId(), resource.getName(), amount, resource.getUnitValue());
            return amount;
        }
        return 0;
    }

    public boolean deliverResource(StorageBuilding storage) {
        if (carried == null) {
            return false;
        }
        if (storage.storeResource(carried)) {
            carried = null;
            return true;
        }
        return false;
    }

    public int calculateCollectionAmount() {
        return (int) (carryingCapacity * collectionRate);
    }

    @Override
    public Resource gatherResource() {
        return new Wood(0, calculateCollectionAmount());
    }
}
