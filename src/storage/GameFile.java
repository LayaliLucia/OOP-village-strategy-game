package storage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import player.Player;

public class GameFile {

    private File file;
    private ArrayList<Player> players;
    private HashMap<String, String> loginTable;
    private String lastError;

    public GameFile(String folder) {
        this.file = new File(folder + "/game.bin");
        this.players = new ArrayList<Player>();
        this.loginTable = new HashMap<String, String>();
        this.lastError = "";
        load();
    }

    public String getLastError() {
        return lastError;
    }

    public String getPath() {
        return file.getPath();
    }

    public int countPlayers() {
        return players.size();
    }

    @SuppressWarnings("unchecked")
    public boolean load() {
        if (!file.exists()) {
            return false;
        }
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            players = (ArrayList<Player>) input.readObject();
            fillLoginTable();
            return true;
        } catch (IOException e) {
            lastError = "Could not read " + file.getPath();
            return false;
        } catch (ClassNotFoundException e) {
            lastError = "The Player class was not found.";
            return false;
        }
    }

    private void fillLoginTable() {
        loginTable = new HashMap<String, String>();
        for (int i = 0; i < players.size(); i++) {
            loginTable.put(players.get(i).getUsername(), players.get(i).getPassword());
        }
    }

    public boolean save() {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file))) {
            output.writeObject(players);
            return true;
        } catch (IOException e) {
            lastError = "Could not write " + file.getPath();
            return false;
        }
    }

    public Player findByUsername(String username) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getUsername().equals(username)) {
                return players.get(i);
            }
        }
        return null;
    }

    public Player findById(int id) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getPlayerId() == id) {
                return players.get(i);
            }
        }
        return null;
    }

    public boolean usernameExists(String username) {
        return loginTable.get(username) != null;
    }

    public boolean checkPassword(String username, String password) {
        String saved = loginTable.get(username);
        return saved != null && saved.equals(password);
    }

    public int nextPlayerId() {
        int max = 0;
        for (int i = 0; i < players.size(); i++) {
            max = Math.max(max, players.get(i).getPlayerId());
        }
        return max + 1;
    }

    public boolean register(Player p) {
        players.add(0, p);
        loginTable.put(p.getUsername(), p.getPassword());
        return save();
    }

    public boolean update(Player p) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getPlayerId() == p.getPlayerId()) {
                players.set(i, p);
                fillLoginTable();
                return save();
            }
        }
        lastError = "No player with id " + p.getPlayerId();
        return false;
    }

    public boolean delete(int playerId) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getPlayerId() == playerId) {
                players.remove(i);
                fillLoginTable();
                return save();
            }
        }
        lastError = "No player with id " + playerId;
        return false;
    }
}
