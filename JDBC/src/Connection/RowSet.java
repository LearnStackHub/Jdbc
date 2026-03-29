package Connection;

import java.sql.SQLException;

import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class RowSet {
public static void main(String[] args) throws SQLException, ClassNotFoundException {
	RowSetFactory newFactory = RowSetProvider.newFactory();
	JdbcRowSet jdbcrowset = newFactory.createJdbcRowSet();
	 Class.forName("com.mysql.jdbc.Driver");

	jdbcrowset.setUrl("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8");
	jdbcrowset.setUsername("root");
	jdbcrowset.setPassword("Dattu@123");
	jdbcrowset.setCommand("SELECT * FROM student");
	jdbcrowset.close();
	// Execute the query and populate the row set
	jdbcrowset.execute();
	jdbcrowset.absolute(3);
 	while (jdbcrowset.next()) {
		 int id = jdbcrowset.getInt(1);
         String name = jdbcrowset.getString(2);
         System.out.println("ID: " + id + ", Name: " + name);
	}
}
}
