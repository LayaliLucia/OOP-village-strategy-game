package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import player.Player;

public class ProfileForm extends JFrame {

    private Player player;

    private Color bgColor;
    private Color fgColor;

    public ProfileForm(Player player) {
        this.player = player;

        setTitle("My Profile");
        setSize(500, 400);

        Container c = getContentPane();

        bgColor = new Color(34, 49, 38);
        fgColor = new Color(245, 238, 220);

        c.setLayout(new BorderLayout(10, 10));
        c.setBackground(bgColor);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(bgColor);

        JLabel title = new JLabel("Player Profile", JLabel.CENTER);
        title.setForeground(fgColor);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel info = new JPanel(new GridLayout(5, 1, 8, 8));
        info.setBackground(bgColor);

        JLabel idLabel = new JLabel("Player ID: " + player.getPlayerId());
        JLabel usernameLabel = new JLabel("Username: " + player.getUsername());
        JLabel emailLabel = new JLabel("Email: " + player.getEmail());
        JLabel villageLabel = new JLabel("Villages: " + player.getVillageCount());

        JLabel[] labels = {
            idLabel, usernameLabel, emailLabel,
            villageLabel
        };

        for (JLabel label : labels) {
            label.setForeground(fgColor);
            label.setFont(new Font("Arial", Font.PLAIN, 16));
            info.add(label);
        }

        JPanel wrapper = new JPanel();
        wrapper.setBackground(bgColor);
        wrapper.add(info);

        mainPanel.add(wrapper, BorderLayout.CENTER);

        c.add(mainPanel, BorderLayout.CENTER);
    }
}
