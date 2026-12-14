package network;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class GameServer {

    static final int PORT_NUMBER = 3000;

    static ArrayList<String> PlayerNames = new ArrayList<>();
    static ArrayList<PrintWriter> PlayerWriters = new ArrayList<>();

    public static void main(String[] args) {

        try {
            ServerSocket MyServerSocket = new ServerSocket(PORT_NUMBER);

            System.out.println("Server is waiting for connections...");

            while (true) {

                Socket ClientSocket = MyServerSocket.accept();

                System.out.println("A new player connected.");

                InputStream is = ClientSocket.getInputStream();
                BufferedReader bf = new BufferedReader(new InputStreamReader(is));

                OutputStream os = ClientSocket.getOutputStream();
                PrintWriter pw = new PrintWriter(os, true);

                String PlayerName = bf.readLine();

                PlayerNames.add(PlayerName);
                PlayerWriters.add(pw);

                pw.println("Welcome to the game, " + PlayerName + "!");

                ClientHandler client = new ClientHandler(
                    ClientSocket, bf, pw, PlayerName
                );

                client.start();
            }

        } catch (IOException ex) {
            System.out.println("Server error: " + ex);
        }
    }

    static class ClientHandler extends Thread {

        Socket ClientSocket;
        BufferedReader bf;
        PrintWriter pw;
        String PlayerName;

        public ClientHandler(Socket ClientSocket, BufferedReader bf,
                PrintWriter pw, String PlayerName) {

            this.ClientSocket = ClientSocket;
            this.bf = bf;
            this.pw = pw;
            this.PlayerName = PlayerName;
        }

        
        public void run() {

    try {
        String message;

        while ((message = bf.readLine()) != null) {

            String[] parts = message.split("\\|");

            if (parts[0].equals("TRADE") && parts.length == 4) {

                String ReceiverName = parts[1];
                String Resource = parts[2];
                String Amount = parts[3];

                boolean found = false;

                for (int i = 0; i < PlayerNames.size(); i++) {

                    if (PlayerNames.get(i).equals(ReceiverName)) {

                        PlayerWriters.get(i).println(
                            "TRADE|" + PlayerName + "|" +
                            Resource + "|" + Amount
                        );

                        pw.println("Trade request sent to " + ReceiverName);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    pw.println("Player not found or offline.");
                }

            } else if (parts[0].equals("ACCEPT") && parts.length == 4) {

                String SenderName = parts[1];
                String Resource = parts[2];
                String Amount = parts[3];

                for (int i = 0; i < PlayerNames.size(); i++) {

                    if (PlayerNames.get(i).equals(SenderName)) {

                        PlayerWriters.get(i).println(
                            "TRADE_ACCEPTED|" + PlayerName + "|" +
                            Resource + "|" + Amount
                        );

                        break;
                    }
                }

            } else if (parts[0].equals("DECLINE") && parts.length == 4) {

                String SenderName = parts[1];
                String Resource = parts[2];
                String Amount = parts[3];

                for (int i = 0; i < PlayerNames.size(); i++) {

                    if (PlayerNames.get(i).equals(SenderName)) {

                        PlayerWriters.get(i).println(
                            "TRADE_DECLINED|" + PlayerName + "|" +
                            Resource + "|" + Amount
                        );

                        break;
                    }
                }
            }
        }

    } catch (IOException ex) {
        System.out.println(PlayerName + " disconnected.");
    }
}

    }
}
