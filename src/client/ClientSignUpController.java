package client;

import java.io.IOException;
import java.sql.SQLException;

import databaseconnection.DatabaseConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ClientSignUpController {
	
	Parent root;
	Stage stage;
	Scene scene;
	
	@FXML
	TextField usernameId;
	@FXML
	TextField passwordId;
	
	DatabaseConnection database;
	
	public void login(ActionEvent e) throws ClassNotFoundException, SQLException, IOException {
		
		database = new DatabaseConnection();
		
		String username = usernameId.getText();
		String password = passwordId.getText();
		
		if(database.getData(username, password,"userdetail")) {
			switchChatScene(e);
		}else {
			System.out.println("Login Failed");
		}
		
	}
	
	public void switchChatScene(ActionEvent e) throws IOException {
		root = FXMLLoader.load(getClass().getResource("ClientChatScene.fxml"));
		stage = (Stage)((Node)e.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	
	
	public void switchToRegister(ActionEvent e) throws IOException {
		
		root = FXMLLoader.load(getClass().getResource("ClientRegisterPage.fxml"));
		stage = (Stage)((Node)e.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
}
