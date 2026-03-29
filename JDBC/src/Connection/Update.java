package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Update {
	 static void updateData(Connection conn, Scanner sc) throws SQLException {

		 try {
	         // Register JDBC driver
	         Class.forName("com.mysql.jdbc.Driver");

	         // Open a connection
	         //System.out.println("Connecting to database...");
	         Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123" );

	         // Get user input for conditions to identify rows to update
	         System.out.println("Enter ID to update:");
	         int idToUpdate = sc.nextInt();
	         sc.nextLine(); // Consume the newline character

	         // Get user input for new data
	         System.out.println("Enter new Name:");
	         String newName = sc.nextLine();

	         System.out.println("Enter new Fees:");
	         double newFees = sc.nextDouble();
	         sc.nextLine(); // Consume the newline character

	 
				//String sql = null;
				PreparedStatement stmt = con.prepareStatement(newName);

	         // SQL query to update data based on conditions
	         String sql1 = "UPDATE Student SET Name = ?, Fees = ? WHERE ID = ?";

	         // Create a prepared statement
	         stmt = con.prepareStatement(sql1);

	         // Set values for the parameters
	         stmt.setString(1, newName);
	         stmt.setDouble(2, newFees);
	         stmt.setInt(3, idToUpdate);
	          
	         // Execute the update statement
	         int rowsAffected = stmt.executeUpdate();

	         if (rowsAffected > 0) {
	             System.out.println("Data updated successfully.");
	         } else {
	             System.out.println("No matching data found for update.");
	         }

	     } catch (SQLException | ClassNotFoundException e) {
	         e.printStackTrace();
	     } 
	}
}
