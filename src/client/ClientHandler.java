package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable{
	private Socket clientSocket;
	private int clientId;
	public ClientHandler(Socket socket,int id) {
		this.clientSocket = socket;
		this.clientId = id;
	}
	public void run() {
		try {
			PrintWriter out = new PrintWriter(clientSocket.getOutputStream(),true);
			BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			out.println("bienvenu dans le client :"+clientId);
			String msg;
			while((msg= in.readLine()) != null) {
				System.out.println("client "+clientId +"dit"+msg);
				out.println("echo :"+msg);
				}
			clientSocket.close();
		
		
	}catch(IOException e) {
		System.out.println("erreur avec le client :"+clientId);
	}
	

}
}