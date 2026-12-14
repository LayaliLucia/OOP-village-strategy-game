package building;

import army.Archer;
import army.Enemy;

public class ArcherTower extends DefenseBuilding {

    public static final int MAX_ARCHERS = 5;

    private int arrowCapacity;
    private int archerCount;
    private double accuracy;
    private Archer[] archers;

    public ArcherTower(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(120);
        setDamage(12);
        setAttackRange(14.0);
        this.arrowCapacity = 30;
        this.accuracy = 0.85;
        this.archers = new Archer[MAX_ARCHERS];
        this.archerCount = 0;
    }

    public int getArrowCapacity() {
        return arrowCapacity;
    }

    public int getArcherCount() {
        return archerCount;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public Archer getArcher(int index) {
        if (index >= 0 && index < archerCount) {
            return archers[index];
        }
        return null;
    }

    public boolean assignArcher(Archer archer) {
        if (archer == null || archerCount >= archers.length || archer.getTower() != null) {
            return false;
        }
        archers[archerCount] = archer;
        archerCount++;
        archer.setTower(this);
        return true;
    }

    public void removeArcher(Archer archer) {
        for (int i = 0; i < archerCount; i++) {
            if (archers[i] == archer) {
                for (int j = i; j < archerCount - 1; j++) {
                    archers[j] = archers[j + 1];
                }
                archers[archerCount - 1] = null;
                archerCount--;
                archer.setTower(null);
                return;
            }
        }
    }

    public void shoot(Enemy target) {
        if (canAttack(target)) {
            target.takeDamage(calculateArrowDamage());
        }
    }

    public int calculateArrowDamage() {
        return (int) ((getDamage() * getLevel() + archerCount * 5) * accuracy);
    }

    @Override
    public boolean canAttack(Enemy target) {
        return super.canAttack(target) && archerCount > 0;
    }

    @Override
    public int calculateDamage() {
        return calculateArrowDamage();
    }

    @Override
    public void attack(Enemy target) {
        shoot(target);
    }

    @Override
    public String getType() {
        return "ArcherTower";
    }
}
