package player;

import java.io.Serializable;
import java.util.ArrayList;

public class PlayerProfile implements Serializable {

    private static final long serialVersionUID = 1L;

    private int profileId;
    private String displayName;
    private int level;
    private int experience;
    private int victories;
    private int defeats;
    private ArrayList<PurchaseItem> purchaseHistory;

    public PlayerProfile(int profileId, String displayName) {
        this.profileId = profileId;
        this.displayName = displayName;
        this.level = 1;
        this.experience = 0;
        this.victories = 0;
        this.defeats = 0;
        this.purchaseHistory = new ArrayList<PurchaseItem>();
    }

    public PlayerProfile(int profileId, String displayName, int experience, int victories, int defeats) {
        this(profileId, displayName);
        this.experience = Math.max(0, experience);
        this.victories = Math.max(0, victories);
        this.defeats = Math.max(0, defeats);
        this.level = calculateLevel();
    }

    public int getProfileId() {
        return profileId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public int getVictories() {
        return victories;
    }

    public int getDefeats() {
        return defeats;
    }

    public void updateDisplayName(String name) {
        if (name != null && name.trim().length() >= 3) {
            this.displayName = name.trim();
        }
    }

    public void addExperience(int amount) {
        if (amount > 0) {
            experience += amount;
            level = calculateLevel();
        }
    }

    public int calculateLevel() {
        return 1 + experience / 100;
    }

    public void recordVictory() {
        victories++;
    }

    public void recordDefeat() {
        defeats++;
    }

    public double getWinRate() {
        int battles = victories + defeats;
        if (battles == 0) {
            return 0;
        }
        return victories * 100.0 / battles;
    }

    public void addPurchase(PurchaseItem item) {
        if (item != null) {
            purchaseHistory.add(item);
        }
    }

    public int getPurchaseCount() {
        return purchaseHistory.size();
    }

    public ArrayList<PurchaseItem> viewPurchaseHistory() {
        return purchaseHistory;
    }
}
