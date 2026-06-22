package databaseconnection;

import java.sql.*;


public class DatabaseConnection {
	
	Connection con;
	PreparedStatement pstat;
	Statement st;
	ResultSet resultSet;
	String sql;
	
	String username;
	String password;
	String tablename;

	
	public DatabaseConnection() throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url = "jdbc:mysql://localhost:3306/chatapp";
		String user = "root";
		String password = "vicky";
		
		con = DriverManager.getConnection(url,user,password);
		
		
		
	}
	
	public boolean getData(String username,String password,String tablename) throws SQLException { 
		
		this.username = username;
		this.password = password;
		this.tablename = tablename;
		sql = "SELECT * FROM "+tablename;
		
		st = con.createStatement();
		resultSet = st.executeQuery(sql);
		
		while(resultSet.next()) {
			if(resultSet.getString(2).equals(username) && resultSet.getString(3).equals(password))
				return true;
		}
		
		return false;
	}
	
	public void registerData(String username, String password) throws SQLException {
		sql = "INSERT INTO userdetail(username, password) VALUES (?, ?)";
		
		pstat = con.prepareStatement(sql);
		
		pstat.setString(1, username);
		pstat.setString(2, password);
		
		int rowsInserted = pstat.executeUpdate();
        
        if (rowsInserted > 0) {
            System.out.println("A new user was inserted successfully!");
        }
	}
	
}
