package building;

import army.Enemy;

public class Cannon extends DefenseBuilding {

    public static final int MAX_AMMUNITION = 10;

    private int ammunition;
    private double explosionRadius;
    private double reloadTime;

    public Cannon(int buildingId, String name) {
        super(buildingId, name);
        setConstructionCost(200);
        setDamage(25);
        setAttackRange(12.0);
        this.ammunition = MAX_AMMUNITION;
        this.explosionRadius = 3.0;
        this.reloadTime = 2.0;
    }

    public int getAmmunition() {
        return ammunition;
    }

    public void setAmmunition(int ammunition) {
        if (ammunition >= 0 && ammunition <= MAX_AMMUNITION) {
            this.ammunition = ammunition;
        }
    }

    public double getExplosionRadius() {
        return explosionRadius;
    }

    public double getReloadTime() {
        return reloadTime;
    }

    public void loadAmmunition(int amount) {
        if (amount > 0) {
            ammunition = ammunition + amount;
            if (ammunition > MAX_AMMUNITION) {
                ammunition = MAX_AMMUNITION;
            }
        }
    }

    public void fire(Enemy target) {
        if (canAttack(target)) {
            ammunition--;
            target.takeDamage(calculateAreaDamage());
        }
    }

    public int calculateAreaDamage() {
        return (int) (getDamage() * getLevel() * 1.5 + explosionRadius * 2);
    }

    public void reload() {
        ammunition = MAX_AMMUNITION;
    }

    @Override
    public boolean canAttack(Enemy target) {
        return super.canAttack(target) && ammunition > 0;
    }

    @Override
    public int calculateDamage() {
        return calculateAreaDamage();
    }

    @Override
    public void attack(Enemy target) {
        fire(target);
    }

    @Override
    public String getType() {
        return "Cannon";
    }
}
