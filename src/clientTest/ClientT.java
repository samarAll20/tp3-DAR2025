package clientTest;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientT {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("entrez l'adresse ip du serveur :");
            String serverIp = sc.nextLine();

            InetAddress serverAdr = InetAddress.getByName(serverIp);
            InetSocketAddress serverSocketAddress = new InetSocketAddress(serverAdr, 1234);

            Socket socket = new Socket();
            socket.connect(serverSocketAddress, 5000); // connexion avec timeout 5s

            System.out.println("Connecté au serveur : " + socket.getRemoteSocketAddress());

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Thread pour lire les messages du serveur
            Thread lec = new Thread(() -> {
                String rep;
                try {
                    while ((rep = in.readLine()) != null) {
                        System.out.println("Serveur : " + rep);
                    }
                } catch (IOException e) {
                    System.out.println("Connexion fermée par le serveur");
                }
            });
            lec.start();

            // Envoi de messages au serveur
            String msg;
            while (true) {
                msg = sc.nextLine();
                if (msg.equalsIgnoreCase("exit")) {
                    System.out.println("Déconnexion...");
                    break;
                }
                out.println(msg);
            }

            socket.close();
            sc.close();

        } catch (IOException e) {
            System.out.println("Erreur de connexion au serveur : " + e.getMessage());
        }
    }
}
