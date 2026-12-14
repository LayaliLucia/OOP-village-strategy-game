package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import player.Player;
import storage.GameFile;
import village.Village;

public class PlayerForm extends JFrame {
    private Player player;
    private GameFile gameFile;

    private Color bgColor;
    private Color fgColor;

    private JButton profileButton;
    private JButton createButton;
    private JButton enterButton;
    private JButton deleteVillageButton;
    private JButton historyButton;
    private JButton usernameButton;
    private JButton deleteAccountButton;
    private JButton logoutButton;
    private JButton StatsButton;

    public PlayerForm(Player player, GameFile gameFile) {
        this.player = player;
        this.gameFile = gameFile;
        setTitle("Village Strategy Game");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        bgColor = new Color(34,49,38);
        fgColor = new Color(245,238,220);
        c.setLayout(new BorderLayout(10,10));
        c.setBackground(bgColor);
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBackground(bgColor);
        JPanel buttons = new JPanel(new GridLayout(8,1,8,8));
        buttons.setBackground(bgColor);

        profileButton = new JButton("My Profile");
        createButton = new JButton("Create Village");
        enterButton = new JButton("Enter Village");
        deleteVillageButton = new JButton("Delete Village");
        historyButton = new JButton("Purchase History");
        usernameButton = new JButton("Change Username");
        deleteAccountButton = new JButton("Delete Account");
        logoutButton = new JButton("Save And Logout");
        StatsButton = new JButton("Stats");

        buttons.add(profileButton);
        buttons.add(createButton);
        buttons.add(enterButton);
        buttons.add(historyButton);
        buttons.add(usernameButton);
        buttons.add(StatsButton);
        buttons.add(logoutButton);
        buttons.add(deleteAccountButton);
        buttons.add(deleteVillageButton);

        profileButton.addActionListener(new MyHandler());
        createButton.addActionListener(new MyHandler());
        enterButton.addActionListener(new MyHandler());
        deleteVillageButton.addActionListener(new MyHandler());
        historyButton.addActionListener(new MyHandler());
        usernameButton.addActionListener(new MyHandler());
        deleteAccountButton.addActionListener(new MyHandler());
        logoutButton.addActionListener(new MyHandler());
        StatsButton.addActionListener(new MyHandler());
        deleteVillageButton.setBackground(new Color(139, 94, 52));
        deleteAccountButton.setBackground(new Color(139, 94, 52));

        JPanel wrapper = new JPanel();
        wrapper.setBackground(bgColor);
        wrapper.add(buttons);
        mainPanel.add(wrapper, BorderLayout.CENTER);
        c.add(mainPanel, BorderLayout.CENTER);
    }
    private class MyHandler implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource().equals(profileButton))
            showProfile();

        else if (e.getSource().equals(createButton))
            createVillage();

        else if (e.getSource().equals(enterButton))
            enterVillage();

        else if (e.getSource().equals(deleteVillageButton))
            deleteVillage();

        else if (e.getSource().equals(historyButton))
            showHistory();

        else if (e.getSource().equals(usernameButton))
            changeUsername();

        else if (e.getSource().equals(deleteAccountButton))
            deleteAccount();

        else if (e.getSource().equals(logoutButton))
            logout();
        else if (e.getSource().equals(StatsButton)){
        Stats();
    }
    }

}

private void showProfile() {
    ProfileForm form = new ProfileForm(player);
    form.setVisible(true);
}

private void createVillage() {
    String name = JOptionPane.showInputDialog("Village name:");
    player.createVillage(name);
    gameFile.update(player);
}

private void enterVillage() {
    int i = Integer.parseInt(JOptionPane.showInputDialog("Village number:"));
    Village village = player.getVillage(i - 1);
    if (village == null) {
        JOptionPane.showMessageDialog(this, "There is no village number " + i + ".");
    }
    else {
        new VillageForm(player, village, gameFile).setVisible(true);
    }
}

private void deleteVillage() {
    int i = Integer.parseInt(JOptionPane.showInputDialog("Village number:"));
    Village village = player.getVillage(i - 1);
    if (village == null) {
        JOptionPane.showMessageDialog(this, "There is no village number " + i + ".");
        return;
    }
    player.removeVillage(village);
    gameFile.update(player);
}

private void showHistory() {
    JOptionPane.showMessageDialog(this, player.getProfile().viewPurchaseHistory());
}

private void changeUsername() {
    String n = JOptionPane.showInputDialog("New username:");

    if (n == null || n.isEmpty()) {
        return;
    }
    else if (gameFile.usernameExists(n)) {
        JOptionPane.showMessageDialog(this, "Username already exists.");
    }
    else {
        player.updateUsername(n);
        player.getProfile().updateDisplayName(n);
        gameFile.update(player);
    }
}

private void deleteAccount() {
    gameFile.delete(player.getPlayerId());
    new LoginForm().setVisible(true);
    setVisible(false);
}

private void logout() {
    gameFile.update(player);
    player.logout();
    new LoginForm().setVisible(true);
    setVisible(false);
}
private void Stats() {
    int i = Integer.parseInt(JOptionPane.showInputDialog("Village number:"));
    Village village = player.getVillage(i - 1);
    if (village == null) {
        JOptionPane.showMessageDialog(this, "There is no village number " + i + ".");
    }
    else {
        new StatsForm(village, player.getProfile()).setVisible(true);
    }
}
}
