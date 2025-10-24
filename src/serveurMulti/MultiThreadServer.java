package serveurMulti;
import client.ClientHandler;
import java.io.*;
import java.net.*;

public class MultiThreadServer {
    private static int clientCount = 0;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            System.out.println("Serveur lancé sur le port 1234");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                clientCount++;
                int clientId = clientCount;
                System.out.println("Nouveau client connecté : " 
                    + clientSocket.getRemoteSocketAddress()
                    + " | Client n° " + clientId);

                ClientHandler handler = new ClientHandler(clientSocket, clientId);
                new Thread(handler).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
