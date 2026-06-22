package server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import javafx.scene.layout.VBox;

public class Server {
	
	ServerSocket serverSocket;
	Socket socket;
	BufferedReader bufferedReader;
	BufferedWriter bufferedWriter;
	
	public Server(ServerSocket serverSocket){
		
		try {
			
			this.serverSocket = serverSocket;
			this.socket = serverSocket.accept();
			bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
			
		} catch (IOException e) {
			
			System.out.println("Error from connection client!");
			e.printStackTrace();
			closeEverthing(serverSocket,socket,bufferedReader,bufferedWriter);
		}
	}
	
	public void sendMessageToClient(String messageToSend) {
		
		try {
			
			bufferedWriter.write(messageToSend);
			bufferedWriter.newLine();
			bufferedWriter.flush();
			
		}catch(IOException e) {
			System.out.println("Error from sending message to client");
			e.printStackTrace();
			closeEverthing(serverSocket,socket,bufferedReader,bufferedWriter);
		}
	}
	
	public void receiveMessageFromClient(VBox vbox) {
		
		new Thread(new Runnable() {

			@Override
			public void run() {
				while(socket.isConnected()) {
					try {
						
						String receiveMessage = bufferedReader.readLine();
						ServerChatController.addLabel(receiveMessage, vbox);
						
					}catch (IOException e) {
						System.out.println("Error from receive message from client");
						e.printStackTrace();
						closeEverthing(serverSocket,socket,bufferedReader,bufferedWriter);
						break;
					}
				}
				
			}
			
		}).start();
	}
	
	public void closeEverthing(ServerSocket serverSocket, Socket socket,BufferedReader bufferedReader,BufferedWriter bufferedWriter) {
		try {
			if(serverSocket != null) {
				serverSocket.close();
			}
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
