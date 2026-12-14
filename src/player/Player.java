package player;

import java.io.Serializable;
import village.Village;

public class Player implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int MAX_VILLAGES = 5;

    private int playerId;
    private String username;
    private String password;
    private String email;
    private boolean isOnline;
    private PlayerProfile profile;

    private Village[] villages;
    private int villageCount;

    public Player(int playerId, String username, String email) {
        this.playerId = playerId;
        this.username = username;
        this.email = email;
        this.isOnline = false;
        this.password = "";
        this.profile = new PlayerProfile(playerId, username);
        this.villages = new Village[MAX_VILLAGES];
        this.villageCount = 0;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public boolean isOnline() {
        return isOnline;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setProfile(PlayerProfile profile) {
        if (profile != null) {
            this.profile = profile;
        }
    }

    public boolean login(String password) {
        if (password != null && this.password.equals(password)) {
            isOnline = true;
            return true;
        }
        return false;
    }

    public void logout() {
        isOnline = false;
    }

    public Village createVillage(String name) {
        if (villageCount >= MAX_VILLAGES || name == null || name.trim().length() < 3 || name.indexOf(",") >= 0) {
            return null;
        }
        int id = playerId * 100 + 1;
        while (findVillageById(id) != null) {
            id++;
        }
        Village village = new Village(id, name.trim());
        village.initializeStartingBuildings();
        addVillage(village);
        return village;
    }

    public void addVillage(Village village) {
        if (village != null && villageCount < villages.length) {
            villages[villageCount] = village;
            villageCount++;
        }
    }

    public void removeVillage(Village village) {
        for (int i = 0; i < villageCount; i++) {
            if (villages[i] == village) {
                for (int j = i; j < villageCount - 1; j++) {
                    villages[j] = villages[j + 1];
                }
                villages[villageCount - 1] = null;
                villageCount--;
                return;
            }
        }
    }

    public int getVillageCount() {
        return villageCount;
    }

    public Village getVillage(int index) {
        if (index >= 0 && index < villageCount) {
            return villages[index];
        }
        return null;
    }

    public Village findVillageById(int id) {
        for (int i = 0; i < villageCount; i++) {
            if (villages[i].getVillageId() == id) {
                return villages[i];
            }
        }
        return null;
    }

    public PlayerProfile getProfile() {
        return profile;
    }

    public void updateUsername(String username) {
        if (username != null && username.trim().length() >= 3 && username.indexOf(",") < 0
                && username.indexOf(" ") < 0) {
            this.username = username.trim();
        }
    }
}
