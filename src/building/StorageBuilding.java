package building;

import interfaces.Defendable;
import resource.Resource;

public class StorageBuilding extends Building implements Defendable {

    public static final int MAX_RESOURCE_TYPES = 10;

    private int storageCapacity;
    private int currentUsage;
    private Resource[] stored;
    private int storedCount;

    public StorageBuilding(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(100);
        this.storageCapacity = 1000;
        this.currentUsage = 0;
        this.stored = new Resource[MAX_RESOURCE_TYPES];
        this.storedCount = 0;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public int getCurrentUsage() {
        return currentUsage;
    }

    public int getStoredTypeCount() {
        return storedCount;
    }

    public Resource getStoredResource(int index) {
        if (index >= 0 && index < storedCount) {
            return stored[index];
        }
        return null;
    }

    private int findIndex(String resourceType) {
        for (int i = 0; i < storedCount; i++) {
            if (stored[i].getName().equals(resourceType)) {
                return i;
            }
        }
        return -1;
    }

    public boolean storeResource(Resource resource) {
        if (resource == null || resource.getQuantity() <= 0 || resource.getQuantity() > getAvailableCapacity()) {
            return false;
        }
        int index = findIndex(resource.getName());
        if (index >= 0) {
            stored[index].addQuantity(resource.getQuantity());
        } else if (storedCount < stored.length) {
            stored[storedCount] = new Resource(resource.getResourceId(), resource.getName(),
                    resource.getQuantity(), resource.getUnitValue());
            storedCount++;
        } else {
            return false;
        }
        currentUsage += resource.getQuantity();
        return true;
    }

    public boolean removeResource(Resource resource, int amount) {
        int index = findIndex(resource.getName());
        if (index >= 0 && stored[index].removeQuantity(amount)) {
            currentUsage -= amount;
            return true;
        }
        return false;
    }

    public int getStoredAmount(String resourceType) {
        int index = findIndex(resourceType);
        if (index >= 0) {
            return stored[index].getQuantity();
        }
        return 0;
    }

    public int getAvailableCapacity() {
        return storageCapacity - currentUsage;
    }

    public boolean isFull() {
        return currentUsage >= storageCapacity;
    }

    @Override
    public boolean upgrade() {
        if (super.upgrade()) {
            storageCapacity += 500;
            return true;
        }
        return false;
    }

    @Override
    public void defend() {
        repair(getMaxHealth() / 20);
    }

    @Override
    public String getType() {
        return "StorageBuilding";
    }
}
