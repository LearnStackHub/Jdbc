package Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.mysql.jdbc.jdbc2.optional.MysqlConnectionPoolDataSource;
import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;

public class ConnectionPool {
public static void main(String[] args) throws SQLException {
while (true){
	MysqlDataSource pool=new MysqlDataSource();

pool.setUrl("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8");
pool.setUser("root");
pool.setPassword("Dattu@123");
Connection con= pool.getConnection();
String sql = "INSERT INTO Student (ID, Name, fees) VALUES (?, ?, ?)";

  // Create a prepared statement
  PreparedStatement stmt = con.prepareStatement(sql);

  // Set values for the parameters
  stmt.setInt(1, 50);
  stmt.setString(2, "DAttu");
  stmt.setDouble(3, 30000);

  // Execute the insert statement
  int executeUpdate = stmt.executeUpdate();
System.out.println(executeUpdate);
}
//con.close();
}
}
