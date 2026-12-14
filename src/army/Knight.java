package army;

public class Knight extends ArmyUnit {

    private int armor;
    private int swordDamage;
    private int chargePower;

    public Knight(int unitId, String name) {
        super(unitId, name);
        setMaxHealth(150);
        setAttackDamage(12);
        setDefense(8);
        this.armor = 5;
        this.swordDamage = 15;
        this.chargePower = 25;
    }

    public int getArmor() {
        return armor;
    }

    public int getSwordDamage() {
        return swordDamage;
    }

    public int getChargePower() {
        return chargePower;
    }

    @Override
    public String getType() {
        return "Knight";
    }

    public void charge(Enemy enemy) {
        enemy.takeDamage(calculateChargeDamage());
    }

    public int blockAttack(int damage) {
        return Math.max(0, damage - armor);
    }

    public void performSwordAttack(Enemy enemy) {
        enemy.takeDamage(calculateDamage());
    }

    public int calculateChargeDamage() {
        return chargePower + getAttackDamage();
    }

    @Override
    public int calculateDamage() {
        return super.calculateDamage() + swordDamage;
    }

    @Override
    public void attack(Enemy enemy) {
        performSwordAttack(enemy);
    }

    @Override
    public void takeDamage(int amount) {
        super.takeDamage(blockAttack(amount));
    }

    @Override
    public boolean upgrade() {
        if (super.upgrade()) {
            armor += 2;
            swordDamage += 3;
            chargePower += 3;
            return true;
        }
        return false;
    }
}
