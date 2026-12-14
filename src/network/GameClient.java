package network;

import java.io.*;
import java.net.*;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import resource.Gold;
import resource.Wood;
import resource.Iron;
import resource.Resource;
import village.Village;

public class GameClient {

    private Socket ClientSocket;
    private BufferedReader bf;
    private PrintWriter pw;

    private String playerName;
    private boolean connected;

    private JTextArea output;
    private Village village;

    public GameClient(String playerName, JTextArea output, Village village) {
        this.playerName = playerName;
        this.output = output;
        connected = false;
        this.village = village;
    }

    public void connect() {
        try {
            ClientSocket = new Socket("127.0.0.1", 3000);

            InputStream is = ClientSocket.getInputStream();
            bf = new BufferedReader(new InputStreamReader(is));

            OutputStream os = ClientSocket.getOutputStream();
            pw = new PrintWriter(os, true);

            pw.println(playerName);

            connected = true;

            Thread listener = new Thread(new ServerListener());
            listener.start();

        } catch (IOException ex) {
            System.out.println("Trouble contacting the server: " + ex);
        }
    }

    public void sendMessage(String message) {
        if (connected) {
            pw.println(message);
        }
    }

    public void disconnect() {
        try {
            connected = false;

            if (ClientSocket != null) {
                ClientSocket.close();
            }

        } catch (IOException ex) {
            System.out.println("Error closing connection: " + ex);
        }
    }

    public boolean isConnected() {
        return connected;
    }

    
    private class ServerListener implements Runnable {

    public void run() {
        try {
            String ServerMessage;

            while ((ServerMessage = bf.readLine()) != null) {

                String[] parts = ServerMessage.split("\\|");

                if (parts[0].equals("TRADE") && parts.length == 4) {

                    String sender = parts[1];
                    String resourceName = parts[2];
                    int amount = Integer.parseInt(parts[3]);

                    int choice = JOptionPane.showConfirmDialog(
                        null,
                        sender + " wants to send you " + amount + " " + resourceName,
                        "Incoming Trade",
                        JOptionPane.YES_NO_OPTION
                    );

                    if (choice == JOptionPane.YES_OPTION) {

                        int freeSpace = village.getTotalCapacity()
                                - village.getTotalUsage();

                        if (freeSpace >= amount) {

                            Resource resource = null;

                            if (resourceName.equals("Gold")) {
                                resource = new Gold(0, amount);
                            } else if (resourceName.equals("Wood")) {
                                resource = new Wood(0, amount);
                            } else if (resourceName.equals("Iron")) {
                                resource = new Iron(0, amount);
                            }

                            if (resource != null && village.deposit(resource)) {
                                sendMessage("ACCEPT|" + sender + "|" + resourceName + "|" + amount);
                                output.append("Received " + amount + " " + resourceName
                                        + " from " + sender + ".\n");
                            }

                        } else {
                            sendMessage("DECLINE|" + sender + "|" + resourceName + "|" + amount);
                            output.append("Trade declined: not enough storage space.\n");
                        }

                    } else {
                        sendMessage("DECLINE|" + sender + "|" + resourceName + "|" + amount);
                    }

                } else if (parts[0].equals("TRADE_ACCEPTED")) {

                output.append(parts[1] + " accepted your trade!\n");

                } else if (parts[0].equals("TRADE_DECLINED")) {

                    String resourceName = parts[2];
                    int amount = Integer.parseInt(parts[3]);

                    Resource resource = null;

                    if (resourceName.equals("Gold")) {
                        resource = new Gold(0, amount);
                    } else if (resourceName.equals("Wood")) {
                        resource = new Wood(0, amount);
                    } else if (resourceName.equals("Iron")) {
                        resource = new Iron(0, amount);
                    }

                    if (resource != null) {
                        village.deposit(resource);
                    }

                    output.append(parts[1] + " declined your trade. Resources refunded.\n");

                } else {
                    output.append(ServerMessage + "\n");
                }
            }

        } catch (IOException ex) {
            System.out.println("Connection lost: " + ex);
        }

        connected = false;
    }
}

    }
