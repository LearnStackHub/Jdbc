package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Read {
	static void ReadData(Connection conn, Scanner sc) throws SQLException {

 		try {
		
				Class.forName("com.mysql.jdbc.Driver");
				Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123");
				java.sql.Statement stmt=con.createStatement();
				
				java.sql.ResultSet rs= stmt.executeQuery("select * from Student  ");
				while (rs.next()) {
				System.out.println(rs.getString("ID")+"    "+ rs.getString("NAME")+"    " +rs.getString("fees"));
				
				} 
				rs.close();
				con.close();
				stmt.close();
			
			}
			 
		 catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}  
		 
 	} 
}
