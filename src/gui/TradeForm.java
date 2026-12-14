/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import player.Player;
import village.Village;
import network.GameClient;

/**
 *
 * @author Abdelmoniem
 */
public class TradeForm extends JFrame {
    private Player player;
    private Village village;
    private GameClient gameClient;

    private JTextField receiverField;
    private JTextField amountField;
    private JComboBox<String> resourceBox;
    private JTextArea output;
    private JButton sendButton;

    public TradeForm(Player player, Village village, GameClient gameClient){

        this.player = player;
        this.village = village;
        this.gameClient = gameClient;

        setTitle("Player Trading");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));

        inputPanel.add(new JLabel("Recipient Username:"));
        receiverField = new JTextField();
        inputPanel.add(receiverField);

        inputPanel.add(new JLabel("Resource:"));
        resourceBox = new JComboBox<>(new String[]{"Gold", "Wood", "Iron"});
        inputPanel.add(resourceBox);

        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);

        sendButton = new JButton("Send Trade");
        inputPanel.add(new JLabel());
        inputPanel.add(sendButton);

        output = new JTextArea();
        output.setEditable(false);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        sendButton.addActionListener(new ButtonHandler());

    }

    private class ButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            String receiver = receiverField.getText().trim();
            String resource = (String) resourceBox.getSelectedItem();

            if (receiver.length() == 0) {
                output.append("Enter a recipient username.\n");
                return;
            }

            if (receiver.equals(player.getUsername())) {
                output.append("You cannot trade with yourself.\n");
                return;
            }

            int amount;

            try {
                amount = Integer.parseInt(amountField.getText());
            } catch (NumberFormatException ex) {
                output.append("Enter a valid amount.\n");
                return;
            }

            if (amount <= 0) {
                output.append("Amount must be greater than zero.\n");
                return;
            }

            if (village.getTotalStored(resource) < amount) {
                output.append("You do not have enough " + resource + ".\n");
                return;
            }

            if (!gameClient.isConnected()) {
                output.append("You are not connected to the server.\n");
                return;
            }

            if (village.spend(resource, amount)) {

            String message = "TRADE|" + receiver + "|" + resource + "|" + amount;

            gameClient.sendMessage(message);

            output.append("Trade request sent to " + receiver + ".\n");
            output.append(amount + " " + resource + " reserved.\n");

        } else {
            output.append("Not enough resources.\n");
        }
            output.append("Resource: " + resource + "\n");
            output.append("Amount: " + amount + "\n");

}
}
}
