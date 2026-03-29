package Connection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CallableEx {
	public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8", "root",
				"Dattu@123");

		CallableStatement cstmt = con.prepareCall("{CALL InsertProc(?,?,?)}");
		                             
         cstmt.setInt(1, 755);
         cstmt.setString(2, "ram");
         cstmt.setString(3,"1200");
         cstmt.execute();
	}
}
