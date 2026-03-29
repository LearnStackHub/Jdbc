package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.mysql.jdbc.ResultSet;
import com.mysql.jdbc.Statement;

public class Student1 {

	public static void main(String[] args) throws SQLException {
		Connection conn = null;
		Scanner sc = new Scanner(System.in);

		int choice;

		do {
			System.out.println("choose your choice");
			System.out.println("1. Create");
			System.out.println("2. Read");
			System.out.println("3. Update");
			System.out.println("4. Delete");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");

			choice = sc.nextInt();
			sc.nextLine(); // Consume the newline character

			switch (choice) {
			case 1:
			Create.createData(conn, sc);
				break;
			case 2:
				Read.ReadData(conn, sc);
				break;
			case 3:
				Update.updateData(conn, sc);
				break;
			case 4:
				Delete.deleteData(conn, sc);
				break;
			case 5:
				System.out.println("Exiting the program.");
				break;
			default:
				System.out.println("Invalid choice. Please enter a number between 1 and 5.");
				break;
			}

		} while (choice != 5);
	}

	 
}
