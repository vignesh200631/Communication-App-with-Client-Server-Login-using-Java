package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

public class ServerChatController implements Initializable{

	@FXML 
	TextField tf_message;
	@FXML
	Button send_button;
	@FXML
	ScrollPane sp_main;
	@FXML
	VBox vbox_message;
	
	private Server server;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		try {
			server = new Server(new ServerSocket(1234));
			
		}catch (IOException e){
			e.printStackTrace();
			System.out.println("Server creating error");
		}
		
		vbox_message.heightProperty().addListener(new ChangeListener<Number>() {

			@Override
			public void changed(ObservableValue<? extends Number> arg0, Number arg1, Number arg2) {
				sp_main.setVvalue((Double) arg2);
			}
		});
		
		server.receiveMessageFromClient(vbox_message);
		
		send_button.setOnAction(new EventHandler<ActionEvent>(){

			@Override
			public void handle(ActionEvent arg0) {
				String sendmessage = tf_message.getText();
				
				if(!sendmessage.isEmpty()) {
					
					HBox hbox = new HBox();
					hbox.setAlignment(Pos.CENTER_RIGHT);
					hbox.setPadding(new Insets(5,5,5,10));
					
					
					Text text = new Text(sendmessage);
					TextFlow textflow = new TextFlow(text);
					
					textflow.setStyle("-fx-color: rgb(239,242,255); " +
							"-fx-background-color: rgb(15,125,242); " +
							"-fx-background-radius: 20px;"
							);
					
					textflow.setPadding(new Insets(5,10,5,10));
					text.setFill(Color.color(0.954, 0.945, 0.996));
					
					hbox.getChildren().add(textflow);
					vbox_message.getChildren().add(hbox);
					
					server.sendMessageToClient(sendmessage);
					tf_message.clear();
				}
			}
			
		});
	}
	
	public static void addLabel(String messagefromclient,VBox vbox) {
		
		HBox hbox = new HBox();
		hbox.setAlignment(Pos.CENTER_LEFT);
		hbox.setPadding(new Insets(5,5,5,10));
		
		Text text = new Text(messagefromclient);
		TextFlow textflow = new TextFlow(text);
		textflow.setStyle("-fx-background-color: rgb(233,233,235); " +
				"-fx-background-radius: 20px;"
				);
		textflow.setPadding(new Insets(5,10,5,10));
		hbox.getChildren().add(textflow);
		
		Platform.runLater(new Runnable() {

			@Override
			public void run() {
				vbox.getChildren().add(hbox);
				
			}
			
		});
	}
	
	
}
