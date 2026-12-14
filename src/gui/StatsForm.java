package gui;

import java.awt.BorderLayout;
import java.awt.Container;
import javax.swing.JFrame;
import player.PlayerProfile;
import village.Village;

public class StatsForm extends JFrame {

    public StatsForm(Village village, PlayerProfile profile) {
        setTitle("Village Statistics");
        setSize(400, 300);

        Container c = getContentPane();
        c.setLayout(new BorderLayout());
        StatsPanel panel = new StatsPanel(
            village.getTotalStored("Gold"),
            village.getTotalStored("Wood"),
            village.getTotalStored("Iron"),
            profile.getVictories(),
            profile.getDefeats()
        );

        c.add(panel, BorderLayout.CENTER);
    }
}
