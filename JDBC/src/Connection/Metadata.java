package Connection;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Metadata {
	 public static void main(String[] args) throws ClassNotFoundException, SQLException {
		 Class.forName("com.mysql.jdbc.Driver");
	

	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8", "root",
			"Dattu@123");
	DatabaseMetaData metaData = con.getMetaData();
	System.out.println(metaData.getDatabaseMajorVersion());
	System.out.println(metaData.getDatabaseMinorVersion());
	System.out.println(metaData.getURL());
	System.out.println(metaData.getUserName());
	System.out.println(metaData.getDriverName());
	
	 }
}
