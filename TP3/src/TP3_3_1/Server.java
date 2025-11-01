package TP3_3_1;

import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Server {
    public static void main(String[] args) {
        int port = 1234;
        AtomicInteger clientCount = new AtomicInteger(0); 

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur démarré sur le port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                int clientId = clientCount.incrementAndGet(); 

                System.out.println("Nouveau client connecté : " + socket.getRemoteSocketAddress());
                System.out.println("→ Client n°" + clientId);
                Thread t = new Thread(new ClientHandler(socket, clientId));
                t.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
