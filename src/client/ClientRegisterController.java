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

public class ClientRegisterController {
	Parent root;
	Stage stage;
	Scene scene;
	
	DatabaseConnection database;
	
	@FXML
	TextField usernameId;
	@FXML
	TextField passwordId;
	@FXML
	TextField conformPasswordId;
	
	String username;
	String password;
	String conformPassword;
	
	public void Register(ActionEvent e) throws ClassNotFoundException, SQLException, IOException {
		
		username = usernameId.getText();
		password = passwordId.getText();
		conformPassword = conformPasswordId.getText();
		
		database = new DatabaseConnection();
		
		if(password.equals(conformPassword)) {
			if(database.getData(username, password, "USERDETAIL")) {
				System.out.println("Username is Already Exist");
			}else {
				database.registerData(username, conformPassword);
				System.out.println("Register Complete");
				switchToSignUp(e);
			}
		}else {
			System.out.println("Pasword is not match");
		}
	}
	
	
	public void switchToSignUp(ActionEvent e) throws IOException {
		
		root = FXMLLoader.load(getClass().getResource("ClientSignUpPage.fxml"));
		stage = (Stage)((Node)e.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
}
