package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

import com.mysql.jdbc.ResultSet;
import com.mysql.jdbc.Statement;

public class del {
	 
 	public static void main(String[] args) {
		try {
			Scanner sc=new Scanner(System.in);
			
			System.out.println("select the option between 1-5\n 1.show the table data\n "
					+ "2.add the data in table\n "
					+ "3.delete the data\n"
					+ "4.update the data\n"
					+ "5.exit");
			int data=sc.nextInt();
			if(data==1) {
			
			Class.forName("com.mysql.jdbc.Driver");
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123");
		java.sql.Statement stmt=con.createStatement();
		
		 boolean excute= stmt.execute("select * from user905  ");
 		if(excute==true) {
 		java.sql.ResultSet rs	=stmt.getResultSet();
 		while (rs.next()) {
 			System.out.println( rs.getString("NAME")+" " +rs.getString("EMAIL"));
 			
 			}
 		}
 		else {
 				int updateCount=stmt.getUpdateCount();
 			
 		}
		
  			con.close();
 			stmt.close();
 		}
 	 
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
	}
	}


