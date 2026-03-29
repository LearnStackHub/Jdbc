package Connection;

import java.sql.Connection;
import java.sql.DriverManager;

import com.mysql.jdbc.Statement;

public class Batch {
	public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8", "root",
				"Dattu@123");
		java.sql.Statement stmt=con.createStatement();
		stmt.addBatch("DELETE FROM Student where ID=122");
		stmt.addBatch("UPDATE Student SET Name = 'Dattu', Fees = 20000 WHERE ID = 121");
		stmt.addBatch("INSERT INTO Student (ID, Name, fees) VALUES (111,'raj',45000)");
		int[] executeBatch = stmt.executeBatch();
		for(int i=0;i<executeBatch.length;i++) {
			System.out.println(executeBatch[i]);
		}
		con.close();

}
}