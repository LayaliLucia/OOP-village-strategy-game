package army;

public class Catapult extends ArmyUnit {

    private int stoneCapacity;
    private double range;
    private double reloadTime;
    private int stonesLoaded;

    public Catapult(int unitId, String name) {
        super(unitId, name);
        setMaxHealth(80);
        setAttackDamage(20);
        setDefense(2);
        setMovementSpeed(0.5);
        this.stoneCapacity = 8;
        this.range = 15.0;
        this.reloadTime = 3.0;
        this.stonesLoaded = stoneCapacity;
    }

    public int getStoneCapacity() {
        return stoneCapacity;
    }

    public double getRange() {
        return range;
    }

    public double getReloadTime() {
        return reloadTime;
    }

    public int getStonesLoaded() {
        return stonesLoaded;
    }

    @Override
    public String getType() {
        return "Catapult";
    }

    public boolean loadStone() {
        if (stonesLoaded < stoneCapacity) {
            stonesLoaded++;
            return true;
        }
        return false;
    }

    public void launchProjectile(Enemy enemy) {
        if (stonesLoaded > 0) {
            stonesLoaded--;
            enemy.takeDamage(calculateSiegeDamage());
        }
    }

    public int calculateSiegeDamage() {
        return getAttackDamage() * 2 + getLevel() * 2;
    }

    public void reload() {
        stonesLoaded = stoneCapacity;
    }

    @Override
    public int calculateDamage() {
        return calculateSiegeDamage();
    }

    @Override
    public void attack(Enemy enemy) {
        launchProjectile(enemy);
    }
}
