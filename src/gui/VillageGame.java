package gui;

import javax.swing.*;
import player.Player;
import storage.GameFile;
import village.Village;

public class VillageGame {

    public static void main(String[] args) {
        GameFile gameFile = new GameFile("data");

        Player player = gameFile.findByUsername("tester");
        if (player == null) {
            player = new Player(gameFile.nextPlayerId(), "tester", "tester@mail.com");
            player.setPassword("1234");
            gameFile.register(player);
        }
        if (player.getVillageCount() == 0) {
            player.createVillage("Testville");
            gameFile.update(player);
        }
        Village village = player.getVillage(0);

        VillageForm f = new VillageForm(player, village, gameFile);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
