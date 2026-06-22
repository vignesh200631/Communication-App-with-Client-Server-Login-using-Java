package server;

import java.io.IOException;
import java.sql.SQLException;
import databaseconnection.DatabaseConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;

public class SignUpController {
	
	@FXML
	TextField usernameId;
	@FXML
	TextField passwordId;
	
	DatabaseConnection database;
	
	Parent root;
	Stage stage;
	Scene scene;
	ActionEvent actionEvent;
	
	String username;
	String password;
	
	
	public void signUp(ActionEvent e) throws ClassNotFoundException, SQLException, IOException {
		
		database = new DatabaseConnection();
		
		username = usernameId.getText();
		password = passwordId.getText();
		
		actionEvent = e;
		
		if(database.getData(username,password,"serverdetail")) {
			System.out.println("Successfully login");
			switchToChatScene();
		}
		else
			System.out.println("Login Failed");
	}
	
	public void switchToChatScene() throws IOException {
		
		FXMLLoader loader = new FXMLLoader(getClass().getResource("ServerChatScene.fxml"));
		root = loader.load();
		
		//ServerChatController chatcontrol = loader.getController(); 
		//chatcontrol.setUsername(username);
		
		//chatcontrol.setLabel();
		
		stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	
	public String getUsername() {
		return username;
	}
	
}
