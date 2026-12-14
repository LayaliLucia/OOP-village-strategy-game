package army;

import java.io.Serializable;
import interfaces.Attackable;
import interfaces.Damageable;
import interfaces.DamageDealer;
import interfaces.Defendable;
import interfaces.Upgradeable;

public class ArmyUnit implements Attackable, Damageable, Upgradeable, DamageDealer, Defendable, Serializable {

    private static final long serialVersionUID = 1L;

    public static final int MAX_LEVEL = 10;

    private int unitId;
    private String name;
    private int health;
    private int maxHealth;
    private int attackDamage;
    private int defense;
    private double movementSpeed;
    private int level;
    private int positionX;
    private int positionY;
    private boolean guarding;

    public ArmyUnit(int unitId, String name) {
        this.unitId = unitId;
        this.name = name;
        this.maxHealth = 100;
        this.health = 100;
        this.attackDamage = 10;
        this.defense = 5;
        this.movementSpeed = 1.0;
        this.level = 1;
    }

    public int getUnitId() {
        return unitId;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health >= 0 && health <= maxHealth) {
            this.health = health;
        }
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        if (maxHealth > 0) {
            this.maxHealth = maxHealth;
            this.health = maxHealth;
        }
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public void setAttackDamage(int attackDamage) {
        if (attackDamage >= 0) {
            this.attackDamage = attackDamage;
        }
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        if (defense >= 0) {
            this.defense = defense;
        }
    }

    public double getMovementSpeed() {
        return movementSpeed;
    }

    public void setMovementSpeed(double movementSpeed) {
        if (movementSpeed > 0) {
            this.movementSpeed = movementSpeed;
        }
    }

    public int getLevel() {
        return level;
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public String getType() {
        return "Soldier";
    }

    @Override
    public void attack(Enemy enemy) {
        enemy.takeDamage(calculateDamage());
    }

    @Override
    public void takeDamage(int amount) {
        int damage = Math.max(1, amount - defense);
        if (guarding) {
            damage = Math.max(1, damage / 2);
            guarding = false;
        }
        health = Math.max(0, health - damage);
    }

    public void moveTo(int x, int y) {
        this.positionX = x;
        this.positionY = y;
    }

    @Override
    public boolean upgrade() {
        if (level >= MAX_LEVEL || !isAlive()) {
            return false;
        }
        level++;
        attackDamage += 3;
        defense += 2;
        setMaxHealth(maxHealth + 20);
        return true;
    }

    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public int calculateDamage() {
        return attackDamage + level * 2;
    }

    @Override
    public void defend() {
        guarding = true;
    }
}
