package client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

import javafx.scene.layout.VBox;
import server.ServerChatController;

public class Client {
	
	private Socket socket;
	private BufferedReader bufferedReader;
	private BufferedWriter bufferedWriter;

	public Client(Socket socket) {
		try {
			this.socket = socket;
			this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
		}catch (IOException e) {
			e.printStackTrace();
			System.out.println("Error from client");
		}
		
	}
	
	public void sendMessageToServer(String messageToSend) {
		
		try {
			
			bufferedWriter.write(messageToSend);
			bufferedWriter.newLine();
			bufferedWriter.flush();
			
		}catch(IOException e) {
			System.out.println("Error from sending message to server");
			e.printStackTrace();
			closeEverthing(socket,bufferedReader,bufferedWriter);
		}
	}
	
	public void receiveMessageFromServer(VBox vbox) {
		
		new Thread(new Runnable() {

			@Override
			public void run() {
				while(socket.isConnected()) {
					try {
						
						String receiveMessage = bufferedReader.readLine();
						ServerChatController.addLabel(receiveMessage, vbox);
						
					}catch (IOException e) {
						System.out.println("Error from receive message from server");
						e.printStackTrace();
						closeEverthing(socket,bufferedReader,bufferedWriter);
						break;
					}
				}
				
			}
			
		}).start();
	}
	
	public void closeEverthing(Socket socket,BufferedReader bufferedReader,BufferedWriter bufferedWriter) {
		try {
			if(socket != null) {
				socket.close();
			}
			if(bufferedReader != null) {
				bufferedReader.close();
			}
			if(bufferedWriter !=null) {
				bufferedWriter.close();
			}
			
		}catch(IOException e) {
			System.out.println("Error from close connection");
			e.printStackTrace();
		}
	}

}
