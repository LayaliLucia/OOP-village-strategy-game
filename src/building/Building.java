package building;

import java.io.Serializable;
import interfaces.Costly;
import interfaces.Damageable;
import interfaces.Upgradeable;

public abstract class Building implements Upgradeable, Costly, Damageable, Serializable {

    private static final long serialVersionUID = 1L;

    public static final int MAX_LEVEL = 5;

    private int buildingId;
    private String name;
    private int level;
    private int health;
    private int maxHealth;
    private int constructionCost;
    private boolean isConstructed;

    public Building(int buildingId, String name) {
        this.buildingId = buildingId;
        this.name = name;
        this.level = 1;
        this.maxHealth = 100;
        this.health = 100;
        this.constructionCost = 100;
        this.isConstructed = false;
    }

    public int getBuildingId() {
        return buildingId;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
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
        }
    }

    public int getConstructionCost() {
        return constructionCost;
    }

    public void setConstructionCost(int constructionCost) {
        if (constructionCost > 0) {
            this.constructionCost = constructionCost;
        }
    }

    public boolean isConstructed() {
        return isConstructed;
    }

    public boolean isWorking() {
        return isConstructed && !isDestroyed();
    }

    public boolean construct() {
        if (isConstructed) {
            return false;
        }
        isConstructed = true;
        health = maxHealth;
        return true;
    }

    public boolean canUpgrade() {
        return isWorking() && level < MAX_LEVEL;
    }

    @Override
    public boolean upgrade() {
        if (!canUpgrade()) {
            return false;
        }
        level++;
        maxHealth += 50;
        health = maxHealth;
        return true;
    }

    @Override
    public void takeDamage(int amount) {
        if (amount > 0) {
            health = Math.max(0, health - amount);
        }
    }

    public void repair(int amount) {
        if (amount > 0) {
            health = health + amount;
            if (health > maxHealth) {
                health = maxHealth;
            }
        }
    }

    public boolean isDestroyed() {
        return health <= 0;
    }

    public int calculateUpgradeCost() {
        return constructionCost * level;
    }

    @Override
    public double calculateCost() {
        return constructionCost;
    }

    public abstract String getType();
}
