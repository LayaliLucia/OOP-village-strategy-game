package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import player.Player;
import storage.GameFile;

public class LoginForm extends JFrame {
    private JPasswordField password;
    private JTextField email;

    private JTextArea output;
    private GameFile gameFile;

    private Color bgColor;
    private Color fgColor;

    private JButton registerButton;
    private JButton loginButton;
    public LoginForm() {
        gameFile = new GameFile("data");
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
        JPanel fields = new JPanel(new GridLayout(4,1,8,8));
        fields.setBackground(bgColor);

        JLabel emailLabel = new JLabel("Username:");
        emailLabel.setForeground(fgColor);
        fields.add(emailLabel);
        email = new JTextField(15);
        email.setBackground(fgColor);
        fields.add(email);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(fgColor);
        fields.add(passLabel);
        password = new JPasswordField(15);
        password.setBackground(fgColor);
        fields.add(password);

        JPanel wrapper = new JPanel();
        wrapper.setBackground(bgColor);
        wrapper.add(fields);
        mainPanel.add(wrapper, BorderLayout.CENTER);

        output = new JTextArea(3, 30);
        output.setEditable(false);
        output.setBackground(fgColor);
        mainPanel.add(output, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 8));
        buttons.setBackground(bgColor);

        registerButton = new JButton("Go To Registration");
        registerButton.setBackground(new Color(139, 94, 52));
        registerButton.setForeground(Color.WHITE);
        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(76, 130, 74));
        loginButton.setForeground(Color.WHITE);

        buttons.add(loginButton);
        buttons.add(registerButton);

        loginButton.addActionListener(new MyHandler());
        registerButton.addActionListener(new MyHandler());

        mainPanel.add(buttons, BorderLayout.SOUTH);
        c.add(mainPanel, BorderLayout.CENTER);
    }
    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource().equals(loginButton)) {

    String em = email.getText();
    String p = new String(password.getPassword());

    if (em.isEmpty()) {
        output.setText("Please enter your username.");
    }
    else if (p.isEmpty()) {
        output.setText("Please enter your password.");
    }
    else {
        Player player = gameFile.findByUsername(em);

        if (player == null) {
            output.setText("Username not found.");
        }
        else if (player.login(p)) {
            gameFile.update(player);
            new PlayerForm(player, gameFile).setVisible(true);
            setVisible(false);
        }
        else {
            output.setText("Incorrect password.");
        }
    }
}
            else if (e.getSource().equals(registerButton)) {
            new RegisterForm().setVisible(true);
            setVisible(false);
        }
        }

    }
}
