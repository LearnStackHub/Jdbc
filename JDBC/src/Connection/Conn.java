package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.jdbc.ResultSet;


public class Conn {
public static void main(String[] args) {
	try {
		Class.forName("com.mysql.jdbc.Driver");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	try {
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123");
	java.sql.Statement stmt=con.createStatement();
	
	java.sql.ResultSet rs= stmt.executeQuery("select * from user905  ");
	while (rs.next()) {
	System.out.println( rs.getString("NAME")+" " +rs.getString("EMAIL"));
	
	} 
	rs.close();
	con.close();
	stmt.close();
	}catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	 
}
}
