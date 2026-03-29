package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Batch2 {
	public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8", "root",
				"Dattu@123");
		String sql = "INSERT INTO Student (ID, Name, fees) VALUES (?, ?, ?)";

	        // Create a prepared statement
	        PreparedStatement stmt = con.prepareStatement(sql);

	        // Set values for the parameters
	        stmt.setInt(1, 48);
	        stmt.setString(2, "vinay");
	        stmt.setDouble(3, 20000);
	        stmt.addBatch();
	        stmt.setInt(1, 49);
	        stmt.setString(2, "bharath");
	        stmt.setDouble(3, 25000);
	        stmt.addBatch();
	        stmt.setInt(1, 47);
	        stmt.setString(2, "karthik");
	        stmt.setDouble(3, 30000);
	        stmt.addBatch();
	        int[] executeBatch = stmt.executeBatch();
			for(int i=0;i<executeBatch.length;i++) {
				System.out.println(executeBatch[i]);
			}
			con.close();

	}

 }
