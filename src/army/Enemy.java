package army;

import interfaces.Damageable;
import interfaces.DamageDealer;
import interfaces.Defendable;
import village.Village;

public class Enemy implements Damageable, DamageDealer, Defendable {

    private int enemyId;
    private String name;
    private int health;
    private int attackDamage;
    private int defense;
    private int difficultyLevel;
    private boolean guarding;

    public Enemy(int enemyId, String name) {
        this(enemyId, name, 1);
    }

    public Enemy(int enemyId, String name, int difficultyLevel) {
        this.enemyId = enemyId;
        this.name = name;
        setDifficultyLevel(difficultyLevel);
    }

    public int getEnemyId() {
        return enemyId;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public int getDefense() {
        return defense;
    }

    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(int difficultyLevel) {
        if (difficultyLevel >= 1) {
            this.difficultyLevel = difficultyLevel;
            this.health = 60 + 30 * difficultyLevel;
            this.attackDamage = 8 + 4 * difficultyLevel;
            this.defense = 2 + 2 * difficultyLevel;
        }
    }

    public void attackVillage(Village village) {
        village.receiveAttack(this);
    }

    public void attackUnit(ArmyUnit unit) {
        unit.takeDamage(calculateDamage());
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

    public boolean isDefeated() {
        return health <= 0;
    }

    public int calculateReward() {
        return difficultyLevel * 40 + 20;
    }

    @Override
    public int calculateDamage() {
        return attackDamage;
    }

    @Override
    public void defend() {
        guarding = true;
    }
}
