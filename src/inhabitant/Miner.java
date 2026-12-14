package inhabitant;

import building.GoldMine;
import building.IronMine;
import interfaces.ResourceGatherer;
import resource.Gold;
import resource.Iron;
import resource.Resource;

public class Miner extends Inhabitant implements ResourceGatherer {

    private double miningRate;
    private int stamina;
    private String mineType;

    public Miner(int inhabitantId, String name) {
        super(inhabitantId, name);
        this.miningRate = 1.0;
        this.stamina = 100;
        this.mineType = "Gold";
    }

    public double getMiningRate() {
        return miningRate;
    }

    public int getStamina() {
        return stamina;
    }

    public String getMineType() {
        return mineType;
    }

    public void setMineType(String mineType) {
        this.mineType = mineType;
    }

    @Override
    public String getRole() {
        return "Miner";
    }

    public Gold mineGold(GoldMine mine) {
        if (stamina < 10) {
            return new Gold(0, 0);
        }
        stamina -= 10;
        return mine.extractGold();
    }

    public Iron mineIron(IronMine mine) {
        if (stamina < 10) {
            return new Iron(0, 0);
        }
        stamina -= 10;
        return mine.extractIron();
    }

    public void restoreStamina(int amount) {
        if (amount > 0) {
            stamina = stamina + amount;
            if (stamina > 100) {
                stamina = 100;
            }
        }
    }

    public int calculateMiningOutput() {
        return (int) (10 * miningRate * (stamina / 100.0));
    }

    @Override
    public Resource gatherResource() {
        if (mineType.equals("Iron")) {
            return new Iron(0, calculateMiningOutput());
        }
        return new Gold(0, calculateMiningOutput());
    }
}
