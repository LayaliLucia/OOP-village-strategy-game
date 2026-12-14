package village;

import java.io.Serializable;
import army.Archer;
import army.ArmyUnit;
import army.Catapult;
import army.Enemy;
import army.Knight;
import building.ArcherTower;
import building.Building;
import building.Cannon;
import building.DefenseBuilding;
import building.Farm;
import building.ProductionBuilding;
import building.StorageBuilding;
import building.VillageHall;
import exceptions.NotEnoughResourcesException;
import exceptions.VillageFullException;
import inhabitant.Collector;
import inhabitant.Farmer;
import inhabitant.Inhabitant;
import inhabitant.Miner;
import interfaces.Attackable;
import interfaces.Costly;
import interfaces.DamageDealer;
import interfaces.Damageable;
import interfaces.Defendable;
import interfaces.ResourceGatherer;
import interfaces.Upgradeable;
import resource.Gold;
import resource.Iron;
import resource.Resource;
import resource.Wood;

public class Village implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int MAX_BUILDINGS = 30;
    public static final int MAX_PEOPLE = 120;
    public static final int MAX_BATTLE_ROUNDS = 10;
    public static final int INHABITANT_COST = 20;

    private int villageId;
    private String name;
    private int level;
    private int populationLimit;
    private int food;
    private boolean isUnderAttack;

    private Building[] buildings;
    private int buildingCount;
    private Inhabitant[] inhabitants;
    private int inhabitantCount;
    private ArmyUnit[] army;
    private int unitCount;

    private int nextId;
    private String lastBattleReport;
    private boolean lastBattleWon;

    public Village(int villageId, String name) {
        this.villageId = villageId;
        this.name = name;
        this.level = 1;
        this.populationLimit = 20;
        this.food = 100;
        this.isUnderAttack = false;
        this.buildings = new Building[MAX_BUILDINGS];
        this.inhabitants = new Inhabitant[MAX_PEOPLE];
        this.army = new ArmyUnit[MAX_PEOPLE];
        this.nextId = 1;
        this.lastBattleReport = "";
    }

    public int getVillageId() {
        return villageId;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level >= 1) {
            this.level = level;
        }
    }

    public int getPopulationLimit() {
        return populationLimit;
    }

    public void setPopulationLimit(int populationLimit) {
        if (populationLimit > 0) {
            this.populationLimit = populationLimit;
        }
    }

    public int getFood() {
        return food;
    }

    public void setFood(int food) {
        if (food >= 0) {
            this.food = food;
        }
    }

    public boolean isUnderAttack() {
        return isUnderAttack;
    }

    public int getNextId() {
        return nextId;
    }

    public void setNextId(int nextId) {
        if (nextId >= 1) {
            this.nextId = nextId;
        }
    }

    public int generateId() {
        nextId++;
        return nextId - 1;
    }

    public String getLastBattleReport() {
        return lastBattleReport;
    }

    public boolean wasLastBattleWon() {
        return lastBattleWon;
    }

    public int getBuildingCount() {
        return buildingCount;
    }

    public Building getBuilding(int index) {
        if (index >= 0 && index < buildingCount) {
            return buildings[index];
        }
        return null;
    }

    public int getInhabitantCount() {
        return inhabitantCount;
    }

    public Inhabitant getInhabitant(int index) {
        if (index >= 0 && index < inhabitantCount) {
            return inhabitants[index];
        }
        return null;
    }

    public int getUnitCount() {
        return unitCount;
    }

    public ArmyUnit getUnit(int index) {
        if (index >= 0 && index < unitCount) {
            return army[index];
        }
        return null;
    }

    public Building findBuildingById(int id) {
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i].getBuildingId() == id) {
                return buildings[i];
            }
        }
        return null;
    }

    public VillageHall getVillageHall() {
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof VillageHall) {
                return (VillageHall) buildings[i];
            }
        }
        return null;
    }

    public void initializeStartingBuildings() {
        VillageHall hall = new VillageHall(generateId(), "Village Hall");
        hall.construct();
        addBuilding(hall);

        StorageBuilding storage = new StorageBuilding(generateId(), "Storage");
        storage.construct();
        addBuilding(storage);
        storage.storeResource(new Wood(0, 300));
        storage.storeResource(new Gold(0, 300));
        storage.storeResource(new Iron(0, 100));

        Farm farm = new Farm(generateId(), "Farm");
        farm.construct();
        addBuilding(farm);

        int id = generateId();
        addInhabitant(new Farmer(id, "Farmer " + id));
        id = generateId();
        addInhabitant(new Collector(id, "Collector " + id));
        id = generateId();
        addInhabitant(new Miner(id, "Miner " + id));
        id = generateId();
        addUnit(new Knight(id, "Knight " + id));
        id = generateId();
        addUnit(new Archer(id, "Archer " + id));
        assignWorkers();
    }

    public void addBuilding(Building building) {
        if (building != null && buildingCount < buildings.length) {
            buildings[buildingCount] = building;
            buildingCount++;
        }
    }

    public void removeBuilding(Building building) {
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] == building) {
                for (int j = i; j < buildingCount - 1; j++) {
                    buildings[j] = buildings[j + 1];
                }
                buildings[buildingCount - 1] = null;
                buildingCount--;
                return;
            }
        }
    }

    public boolean purchaseBuilding(Building building) throws NotEnoughResourcesException, VillageFullException {
        VillageHall hall = getVillageHall();
        if (hall == null || !hall.unlockBuilding(building.getName())) {
            throw new NotEnoughResourcesException("The Village Hall level is too low for " + building.getName());
        }
        if (buildingCount >= buildings.length) {
            throw new VillageFullException("The village has no room for more buildings");
        }
        Costly item = building;
        int gold = (int) item.calculateCost();
        int wood = gold / 2;
        if (getTotalStored("Gold") < gold || getTotalStored("Wood") < wood) {
            throw new NotEnoughResourcesException("Not enough Gold or Wood for " + building.getName());
        }
        spend("Gold", gold);
        spend("Wood", wood);
        building.construct();
        addBuilding(building);
        assignWorkers();
        return true;
    }

    public boolean upgradeBuilding(Building building) {
        int gold = building.calculateUpgradeCost();
        int iron = gold / 4;
        if (!building.canUpgrade() || getTotalStored("Gold") < gold || getTotalStored("Iron") < iron) {
            return false;
        }
        spend("Gold", gold);
        spend("Iron", iron);
        return upgradeThing(building);
    }

    private boolean upgradeThing(Upgradeable thing) {
        return thing.upgrade();
    }

    public int calculateRepairCost(Building building) {
        return (building.getMaxHealth() - building.getHealth() + 1) / 2;
    }

    public boolean repairBuilding(Building building) {
        int missing = building.getMaxHealth() - building.getHealth();
        if (!building.isConstructed() || missing <= 0 || !spend("Wood", calculateRepairCost(building))) {
            return false;
        }
        building.repair(missing);
        return true;
    }

    public int calculateVillageUpgradeCost() {
        VillageHall hall = getVillageHall();
        if (hall == null) {
            return 0;
        }
        return hall.getUpgradeRequirement() * level;
    }

    public boolean upgradeVillage() {
        VillageHall hall = getVillageHall();
        if (hall == null || !hall.isWorking() || level >= hall.getVillageLevelLimit()) {
            return false;
        }
        if (!spend("Gold", calculateVillageUpgradeCost())) {
            return false;
        }
        level++;
        populationLimit += 10;
        return true;
    }

    public void addInhabitant(Inhabitant inhabitant) {
        if (inhabitant != null && calculatePopulation() < populationLimit && inhabitantCount < inhabitants.length) {
            inhabitants[inhabitantCount] = inhabitant;
            inhabitantCount++;
        }
    }

    public boolean hireInhabitant(Inhabitant inhabitant) throws NotEnoughResourcesException, VillageFullException {
        if (calculatePopulation() >= populationLimit) {
            throw new VillageFullException("The village is full");
        }
        if (!spend("Gold", INHABITANT_COST)) {
            throw new NotEnoughResourcesException("Not enough Gold to hire " + inhabitant.getName());
        }
        addInhabitant(inhabitant);
        assignWorkers();
        return true;
    }

    public void addUnit(ArmyUnit unit) {
        if (unit != null && calculatePopulation() < populationLimit && unitCount < army.length) {
            army[unitCount] = unit;
            unitCount++;
        }
    }

    public int calculateUnitCost(ArmyUnit unit) {
        return (unit.getAttackDamage() + unit.getDefense() + unit.getMaxHealth() / 10) * 2;
    }

    public boolean recruitUnit(ArmyUnit unit) throws NotEnoughResourcesException, VillageFullException {
        if (calculatePopulation() >= populationLimit) {
            throw new VillageFullException("The village is full");
        }
        if (!spend("Gold", calculateUnitCost(unit))) {
            throw new NotEnoughResourcesException("Not enough Gold to recruit " + unit.getName());
        }
        addUnit(unit);
        assignWorkers();
        return true;
    }

    public int calculateUnitUpgradeCost(ArmyUnit unit) {
        return unit.getLevel() * 30;
    }

    public boolean upgradeUnit(ArmyUnit unit) {
        int gold = calculateUnitUpgradeCost(unit);
        int iron = gold / 3;
        if (unit.getLevel() >= ArmyUnit.MAX_LEVEL || getTotalStored("Gold") < gold || getTotalStored("Iron") < iron) {
            return false;
        }
        spend("Gold", gold);
        spend("Iron", iron);
        return upgradeThing(unit);
    }

    public int calculatePopulation() {
        return inhabitantCount + unitCount;
    }

    public int calculateTotalDefense() {
        DamageDealer[] dealers = new DamageDealer[buildingCount + unitCount];
        int n = 0;
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof DefenseBuilding && buildings[i].isWorking()) {
                dealers[n] = (DefenseBuilding) buildings[i];
                n++;
            }
        }
        for (int i = 0; i < unitCount; i++) {
            dealers[n] = army[i];
            n++;
        }
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += dealers[i].calculateDamage();
        }
        return total;
    }

    public void assignWorkers() {

        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof ProductionBuilding) {
                ((ProductionBuilding) buildings[i]).removeAllWorkers();
            } else if (buildings[i] instanceof Farm) {
                ((Farm) buildings[i]).removeAllFarmers();
            } else if (buildings[i] instanceof ArcherTower) {
                ArcherTower tower = (ArcherTower) buildings[i];
                while (tower.getArcherCount() > 0) {
                    tower.removeArcher(tower.getArcher(0));
                }
            }
        }

        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof Farm) {
                for (int p = 0; p < inhabitantCount; p++) {
                    if (inhabitants[p] instanceof Farmer) {
                        ResourceGatherer gatherer = (Farmer) inhabitants[p];
                        ((Farm) buildings[i]).assignFarmer((Farmer) gatherer);
                    }
                }
            }
        }
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof ProductionBuilding) {
                for (int p = 0; p < inhabitantCount; p++) {
                    ((ProductionBuilding) buildings[i]).addWorker(inhabitants[p]);
                }
            } else if (buildings[i] instanceof ArcherTower) {
                for (int u = 0; u < unitCount; u++) {
                    if (army[u] instanceof Archer) {
                        ((ArcherTower) buildings[i]).assignArcher((Archer) army[u]);
                    }
                }
            }
        }
    }

    public synchronized int getTotalStored(String resourceType) {
        int total = 0;
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof StorageBuilding) {
                total += ((StorageBuilding) buildings[i]).getStoredAmount(resourceType);
            }
        }
        return total;
    }

    public int getTotalCapacity() {
        int total = 0;
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof StorageBuilding) {
                total += ((StorageBuilding) buildings[i]).getStorageCapacity();
            }
        }
        return total;
    }

    public int getTotalUsage() {
        int total = 0;
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof StorageBuilding) {
                total += ((StorageBuilding) buildings[i]).getCurrentUsage();
            }
        }
        return total;
    }

    public synchronized boolean spend(String resourceType, int amount) {
        if (amount < 0 || getTotalStored(resourceType) < amount) {
            return false;
        }
        int remaining = amount;
        for (int i = 0; i < buildingCount && remaining > 0; i++) {
            if (buildings[i] instanceof StorageBuilding) {
                StorageBuilding storage = (StorageBuilding) buildings[i];
                int take = storage.getStoredAmount(resourceType);
                if (take > remaining) {
                    take = remaining;
                }
                if (take > 0 && storage.removeResource(new Resource(0, resourceType, 0), take)) {
                    remaining -= take;
                }
            }
        }
        return true;
    }

    public synchronized boolean deposit(Resource resource) {
        int remaining = resource.getQuantity();
        for (int i = 0; i < buildingCount && remaining > 0; i++) {
            if (buildings[i] instanceof StorageBuilding) {
                StorageBuilding storage = (StorageBuilding) buildings[i];
                int put = storage.getAvailableCapacity();
                if (put > remaining) {
                    put = remaining;
                }
                if (put > 0 && storage.storeResource(new Resource(0, resource.getName(), put, resource.getUnitValue()))) {
                    remaining -= put;
                }
            }
        }
        return remaining == 0;
    }

    public synchronized void produceOneCycle() {
        for (int i = 0; i < buildingCount; i++) {
            Building b = buildings[i];
            if (b instanceof ProductionBuilding) {
                Resource made = ((ProductionBuilding) b).produce();
                deposit(made);
            }
        }
    }

    public String processDay() {
        String report = "";
        assignWorkers();

        VillageHall hall = getVillageHall();
        if (hall != null && hall.isWorking()) {
            int tax = (int) hall.calculateTax();
            deposit(new Gold(0, tax));
            report += "  Taxes collected: +" + tax + " Gold\n";
        }

        for (int i = 0; i < buildingCount; i++) {
            Building b = buildings[i];
            if (b instanceof ProductionBuilding) {

                Resource made = ((ProductionBuilding) b).produce();
                if (made.getQuantity() > 0) {
                    boolean fitted = deposit(made);
                    report += "  " + b.getName() + ": +" + made.getQuantity() + " " + made.getName();
                    if (fitted) {
                        report += "\n";
                    } else {
                        report += " (storage full, some was lost!)\n";
                    }
                }
            } else if (b instanceof Farm) {
                int harvest = ((Farm) b).produceFood();
                food += harvest;
                report += "  " + b.getName() + ": +" + harvest + " Food\n";
            }
        }

        int eaten = calculatePopulation();
        food -= eaten;
        report += "  The villagers ate " + eaten + " Food.\n";
        if (food < 0) {
            food = 0;
            report += "  FAMINE! Everybody lost 10 health.\n";
            Damageable[] everyone = new Damageable[inhabitantCount + unitCount];
            int n = 0;
            for (int i = 0; i < inhabitantCount; i++) {
                everyone[n] = inhabitants[i];
                n++;
            }
            for (int i = 0; i < unitCount; i++) {
                everyone[n] = army[i];
                n++;
            }
            for (int i = 0; i < n; i++) {
                everyone[i].takeDamage(10);
            }
        }

        for (int i = 0; i < inhabitantCount; i++) {
            inhabitants[i].rest();
        }
        for (int i = 0; i < unitCount; i++) {
            if (army[i] instanceof Archer) {
                ((Archer) army[i]).reloadArrows(20);
            } else if (army[i] instanceof Catapult) {
                ((Catapult) army[i]).reload();
            }
        }
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof Cannon) {
                ((Cannon) buildings[i]).reload();
            }
        }
        int dead = removeDeadInhabitants() + removeDeadUnits();
        if (dead > 0) {
            report += "  " + dead + " villager(s) did not survive.\n";
        }
        return report;
    }

    private int removeDeadInhabitants() {
        int removed = 0;
        int i = 0;
        while (i < inhabitantCount) {
            if (inhabitants[i].isAlive()) {
                i++;
            } else {
                for (int j = i; j < inhabitantCount - 1; j++) {
                    inhabitants[j] = inhabitants[j + 1];
                }
                inhabitants[inhabitantCount - 1] = null;
                inhabitantCount--;
                removed++;
            }
        }
        return removed;
    }

    private int removeDeadUnits() {
        int removed = 0;
        int i = 0;
        while (i < unitCount) {
            if (army[i].isAlive()) {
                i++;
            } else {
                for (int j = i; j < unitCount - 1; j++) {
                    army[j] = army[j + 1];
                }
                army[unitCount - 1] = null;
                unitCount--;
                removed++;
            }
        }
        return removed;
    }

    public void receiveAttack(Enemy enemy) {
        isUnderAttack = true;
        String log = "  " + enemy.getName() + " (difficulty " + enemy.getDifficultyLevel() + ", HP "
                + enemy.getHealth() + ") attacks " + name + "!\n";

        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i] instanceof Defendable) {
                ((Defendable) buildings[i]).defend();
            }
        }
        for (int i = 0; i < unitCount; i++) {
            army[i].defend();
        }

        int round = 1;
        while (round <= MAX_BATTLE_ROUNDS && !enemy.isDefeated()) {
            int hpBefore = enemy.getHealth();

            Attackable[] attackers = new Attackable[buildingCount + unitCount];
            int n = 0;
            for (int i = 0; i < buildingCount; i++) {
                if (buildings[i] instanceof DefenseBuilding) {
                    attackers[n] = (DefenseBuilding) buildings[i];
                    n++;
                }
            }
            for (int i = 0; i < unitCount; i++) {
                if (army[i].isAlive()) {
                    attackers[n] = army[i];
                    n++;
                }
            }
            for (int i = 0; i < n; i++) {
                attackers[i].attack(enemy);
            }
            log += "  Round " + round + ": defenders deal " + (hpBefore - enemy.getHealth())
                    + " damage, enemy HP " + enemy.getHealth() + "\n";
            if (enemy.isDefeated()) {
                break;
            }
            log += enemyStrikes(enemy);
            round++;
        }

        lastBattleWon = enemy.isDefeated();
        if (lastBattleWon) {
            int reward = enemy.calculateReward();
            deposit(new Gold(0, reward));
            log += "  VICTORY! The enemy is defeated. Reward: +" + reward + " Gold\n";
        } else {
            int stolen = getTotalStored("Gold") / 5;
            spend("Gold", stolen);
            log += "  DEFEAT! The enemy runs away with " + stolen + " Gold.\n";
        }
        removeDeadUnits();
        isUnderAttack = false;
        lastBattleReport = log;
    }

    private String enemyStrikes(Enemy enemy) {
        for (int i = 0; i < unitCount; i++) {
            if (army[i].isAlive()) {
                enemy.attackUnit(army[i]);
                String text = "           the enemy hits " + army[i].getName() + " (HP " + army[i].getHealth()
                        + "/" + army[i].getMaxHealth() + ")\n";
                if (!army[i].isAlive()) {
                    text += "           " + army[i].getName() + " has fallen!\n";
                }
                return text;
            }
        }
        for (int i = 0; i < buildingCount; i++) {
            if (buildings[i].isWorking()) {
                buildings[i].takeDamage(enemy.calculateDamage());
                return "           the enemy smashes the " + buildings[i].getName() + " (HP "
                        + buildings[i].getHealth() + "/" + buildings[i].getMaxHealth() + ")\n";
            }
        }
        return "";
    }
}
