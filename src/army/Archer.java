package army;

import building.ArcherTower;

public class Archer extends ArmyUnit {

    private int arrowCount;
    private double accuracy;
    private double range;
    private ArcherTower tower;

    public Archer(int unitId, String name) {
        super(unitId, name);
        setMaxHealth(70);
        setAttackDamage(10);
        setDefense(3);
        setMovementSpeed(1.2);
        this.arrowCount = 20;
        this.accuracy = 0.8;
        this.range = 8.0;
    }

    public int getArrowCount() {
        return arrowCount;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public double getRange() {
        return range;
    }

    public ArcherTower getTower() {
        return tower;
    }

    public void setTower(ArcherTower tower) {
        this.tower = tower;
    }

    @Override
    public String getType() {
        return "Archer";
    }

    public void shoot(Enemy enemy) {
        if (arrowCount > 0) {
            arrowCount--;
            enemy.takeDamage(calculateDamage());
        }
    }

    public void reloadArrows(int amount) {
        if (amount > 0) {
            arrowCount = arrowCount + amount;
            if (arrowCount > 20) {
                arrowCount = 20;
            }
        }
    }

    public double calculateHitChance() {
        return accuracy * 100;
    }

    public boolean occupyTower(ArcherTower tower) {
        return tower.assignArcher(this);
    }

    @Override
    public int calculateDamage() {
        return (int) (super.calculateDamage() * accuracy);
    }

    @Override
    public void attack(Enemy enemy) {
        shoot(enemy);
    }
}
