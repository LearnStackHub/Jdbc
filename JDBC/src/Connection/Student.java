 package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.mysql.jdbc.ResultSet;
import com.mysql.jdbc.Statement;

public class Student {
	 
 	public static void main(String[] args) {
 
 		Scanner sc=new Scanner(System.in);
		
		System.out.println("select the option between 1-5\n 1.show the table data\n "
				+ "2.add the data in table\n "
				+ "3.delete the data\n"
				+ "4.update the data\n"
				+ "5.exit");
		int data=sc.nextInt();
		if(data==1) {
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
		 
 	}else if(data==2) {
 		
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
   
 	else if(data == 3){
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
}else if(data==4) {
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
}