package Connection;
 
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Video {

	public static void main(String[] args) throws Exception {
		retriveBnaryFromDB();
	}

	/*public static void insertIntoDB() throws Exception {
		Class.forName("com.mysql.jdbc.Driver");

		Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123");
		String insertQuery = "insert into clob values(?,?,?)";
		try (PreparedStatement preparedStatement = con.prepareStatement(insertQuery)) {
			// Set the ID parameter
			preparedStatement.setInt(1, 2);
			preparedStatement.setString(2, "raja");

			InputStream inputStream = new FileInputStream("C:\\Users\\Bharath Kumar\\Desktop\\bharath\\resume.docx");
			preparedStatement.setBinaryStream(3, inputStream);

			// Set the BLOB parameter

			preparedStatement.executeUpdate();

		}
		con.close();
	}*/

	public static void retriveBnaryFromDB() throws Exception {
		Class.forName("com.mysql.jdbc.Driver");

		Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123");
		Statement stmt = con.createStatement();
		ResultSet rs = stmt.executeQuery("select * from clob");

		while (rs.next()) {
			
			System.out.print(rs.getInt(1) + "   ");
			int id = rs.getInt(1);
			String name = rs.getString(2);
			System.out.print(rs.getString(2) + "  ");
			
			
			InputStream inputStream = rs.getBinaryStream(3);
			String fileloc =   "C:\\Users\\dattu\\Videos\\Blob" + name +""+id+ ".mp4";
			OutputStream outputStream = new FileOutputStream(fileloc);
			byte[] buffer = new byte[4096];
			int bytesRead;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				outputStream.write(buffer, 0, bytesRead);
			}
			System.out.println("file:"+fileloc);
		}
		con.close();

	}

}
