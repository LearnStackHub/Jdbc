package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Create {
static void createData(Connection conn, Scanner sc) throws SQLException  {
  		
  		try {
  	        // Register JDBC driver
  	        Class.forName("com.mysql.jdbc.Driver");

  	        // Open a connection
  	        //System.out.println("Connecting to database...");
  	       Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123");

            // Get user input for data to be inserted
            System.out.println("Enter ID");
            int id = sc.nextInt();

            System.out.println("Enter NAME");
            String name = sc.nextLine();
            sc.nextLine(); // Consume the newline character

            System.out.println("Enter FEES");
            double fees = sc.nextDouble();
  	        // SQL query to insert data
  	        String sql = "INSERT INTO Student (ID, Name, fees) VALUES (?, ?, ?)";

  	        // Create a prepared statement
  	        PreparedStatement stmt = con.prepareStatement(sql);

  	        // Set values for the parameters
  	        stmt.setInt(1, id);
  	        stmt.setString(2, name);
  	        stmt.setDouble(3, fees);

  	        // Execute the insert statement
  	        stmt.executeUpdate();

  	        System.out.println("Data inserted successfully.");

  	    } catch (SQLException | ClassNotFoundException e) {
  	        e.printStackTrace();
  	    }
  	}
}
