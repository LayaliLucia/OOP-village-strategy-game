package building;

import army.Enemy;
import interfaces.Attackable;
import interfaces.DamageDealer;
import interfaces.Defendable;

public abstract class DefenseBuilding extends Building implements Attackable, DamageDealer, Defendable {

    private double attackRange;
    private int damage;
    private double attackSpeed;
    private String targetType;

    public DefenseBuilding(int buildingId, String name) {
        super(buildingId, name);
        this.attackRange = 10.0;
        this.damage = 10;
        this.attackSpeed = 1.0;
        this.targetType = "Ground";
    }

    public double getAttackRange() {
        return attackRange;
    }

    public void setAttackRange(double attackRange) {
        if (attackRange > 0) {
            this.attackRange = attackRange;
        }
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        if (damage >= 0) {
            this.damage = damage;
        }
    }

    public double getAttackSpeed() {
        return attackSpeed;
    }

    public String getTargetType() {
        return targetType;
    }

    public void setTargetType(String targetType) {
        this.targetType = targetType;
    }

    @Override
    public void attack(Enemy target) {
        if (canAttack(target)) {
            target.takeDamage(calculateDamage());
        }
    }

    public boolean canAttack(Enemy target) {
        return isWorking() && target != null && !target.isDefeated();
    }

    @Override
    public int calculateDamage() {
        return damage * getLevel();
    }

    public void upgradeDefense() {
        damage += 5;
        attackRange += 1;
    }

    @Override
    public boolean upgrade() {
        if (super.upgrade()) {
            upgradeDefense();
            return true;
        }
        return false;
    }

    @Override
    public void defend() {
        repair(getMaxHealth() / 20);
    }
}
