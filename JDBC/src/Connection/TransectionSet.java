package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class TransectionSet {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
	Scanner sc=new Scanner(System.in);
	Class.forName("com.mysql.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8", "root",
				"Dattu@123");
		System.out.println("enter  sender id");
		int senderid=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Deducted Amount: ");
        double deductedAmount = sc.nextDouble();
		
		
		System.out.println("enter  reciever id");
		int recieverid=sc.nextInt();
		
		 
		
		

		
		Statement  stmt = con.createStatement();
		con.setAutoCommit(false);
	     int i= stmt.executeUpdate("update user set balance=balance-amount where id="+senderid);
	     int i1= stmt.executeUpdate("update user set balance=balance+amount where id="+recieverid);
	     if(i1==0 || i==0) {
	    	 con.rollback();
System.out.println("transaction failure");
	     }
	     else if (i1!=0 && i!=0) {
	    	 con.commit();
System.out.println("transaction success");
	     }
con.close();
}
}
