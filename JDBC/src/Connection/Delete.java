package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Delete {
	 static void deleteData(Connection conn, Scanner sc) throws SQLException {

	    	try {
	            // Register JDBC driver
	            Class.forName("com.mysql.jdbc.Driver");

	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123");
	           System.out.println("Enter the value for  ID to identify rows to delete:");
	            int deleteID = sc.nextInt();

	             
	             
	             

	            // SQL query to delete data
	            String sql = "DELETE FROM Student WHERE ID = ?";
				PreparedStatement stmt = con.prepareStatement(sql);

	            // Create a prepared statement
	            stmt = con.prepareStatement(sql);

	            // Set value for the parameter
	            stmt.setInt(1, deleteID);
	             
	            // Execute the delete statement
	            int rowsAffected = stmt.executeUpdate();

	            if (rowsAffected > 0) {
	                System.out.println("Data deleted successfully.");
	            } else {
	                System.out.println("No matching data found for deletion.");
	            }

	        } catch (SQLException | ClassNotFoundException e) {
	            e.printStackTrace();
	        } finally {
	    	
	    }  
} 
}
