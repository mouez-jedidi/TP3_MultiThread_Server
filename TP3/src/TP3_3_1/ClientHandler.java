package TP3_3_1;

import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {
    private Socket socket;
    private int clientId;

    public ClientHandler(Socket socket, int clientId) {
        this.socket = socket;
        this.clientId = clientId;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {
            out.println("Bienvenue vous etes le client num " + clientId);
            String message;

            while ((message = in.readLine()) != null) {
                System.out.println("Client " + clientId + " dit : " + message);
                out.println("Echo du serveur : " + message);
            }

        } catch (IOException e) {
            System.out.println("Le client " + clientId + " s'est déconnecté.");
        }
    }
}

