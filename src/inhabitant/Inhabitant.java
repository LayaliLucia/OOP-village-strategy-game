package inhabitant;

import java.io.Serializable;
import interfaces.Damageable;

public class Inhabitant implements Damageable, Serializable {

    private static final long serialVersionUID = 1L;

    private int inhabitantId;
    private String name;
    private int health;
    private int maxHealth;
    private int age;
    private boolean isAvailable;

    public Inhabitant(int inhabitantId, String name) {
        this.inhabitantId = inhabitantId;
        this.name = name;
        this.maxHealth = 100;
        this.health = 100;
        this.age = 18;
        this.isAvailable = true;
    }

    public int getInhabitantId() {
        return inhabitantId;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public String getRole() {
        return "Inhabitant";
    }

    public void performTask() {
        isAvailable = false;
    }

    @Override
    public void takeDamage(int amount) {
        if (amount > 0) {
            health = Math.max(0, health - amount);
        }
    }

    public void restoreHealth(int amount) {
        if (amount > 0) {
            health = health + amount;
            if (health > maxHealth) {
                health = maxHealth;
            }
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void rest() {
        if (isAlive()) {
            restoreHealth(10);
        }
    }
}
