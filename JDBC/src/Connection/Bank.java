package Connection;
import java.sql.*;
import java.util.Scanner;

public class Bank {
     
    public static void main(String[] args) throws Exception {
        try {
	         Class.forName("com.mysql.cj.jdbc.Driver");

	         Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123" );
            initializeDatabase(connection);
            displayMenu();

            try (Scanner scanner = new Scanner(System.in)) {
                int choice = scanner.nextInt();

                while (choice != 5) {
                    switch (choice) {
                        case 1:
                            createAccount(connection, scanner);
                            break;
                        case 2:
                            deposit(connection, scanner);
                            break;
                        case 3:
                            withdraw(connection, scanner);
                            break;
                        case 4:
                            transiction(connection, scanner);
                            break;
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }

                    displayMenu();
                    choice = scanner.nextInt();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
	

	private static void initializeDatabase(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            // Create the 'accounts' table if it doesn't exist
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS accounts (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    " cus_name VARCHAR(255) NOT NULL," +
                    "balance DOUBLE NOT NULL)");
        }
    }

    private static void displayMenu() {
        System.out.println("Banking System Menu");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. transiction");

        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void createAccount(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Enter Account Holder Name: ");
        String accountHolder = scanner.next();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = scanner.nextDouble();

        String insertQuery = "INSERT INTO bank (cus_name, balance) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS)) {
         	pstmt.setString(1, accountHolder);
            pstmt.setDouble(2, initialBalance);
            pstmt.executeUpdate();

            ResultSet generatedKeys = pstmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int id = generatedKeys.getInt(1);
                System.out.println("Account created successfully. Account ID: " + id);
            } else {
                System.out.println("Failed to create account.");
            }
        }
    }

    private static void deposit(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Enter Account ID for Deposit: ");
        int accountId = scanner.nextInt();

        System.out.print("Enter Deposit Amount: ");
        double depositAmount = scanner.nextDouble();

        String updateQuery = "UPDATE bank SET balance = balance + ? WHERE account_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(updateQuery)) {
            pstmt.setDouble(1, depositAmount);
            pstmt.setInt(2, accountId);
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Deposit successful.");
            } else {
                System.out.println("Failed to deposit. Account ID not found.");
            }
        }
    }

    private static void withdraw(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Enter Account ID for Withdrawal: ");
        int accountId = scanner.nextInt();

        System.out.print("Enter Withdrawal Amount: ");
        double withdrawalAmount = scanner.nextDouble();

        String updateQuery = "UPDATE bank SET balance = balance - ? WHERE account_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(updateQuery)) {
            pstmt.setDouble(1, withdrawalAmount);
            pstmt.setInt(2, accountId);
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Failed to withdraw. Account ID not found or insufficient balance.");
            }
        }
    }
    private static void transiction(Connection connection, Scanner scanner) throws Exception {
		// TODO Auto-generated method stub
		
		 //Class.forName("com.mysql.cj.jdbc.Driver");
    	Connection con =
		  DriverManager.getConnection(
		  "jdbc:mysql://localhost:3306/dattu?characterEncoding=utf8","root","Dattu@123"
		  );
		  
		     	con.setAutoCommit(false);
    	Scanner scan=new Scanner(System.in);
    	System.out.println("enter the sender id");
    	int senderid=scan.nextInt();
    	System.out.println("enter the receiver id");
    	int receiverid=scan.nextInt();
    	System.out.println("enter the debit amount");
    	int debitamount=scan.nextInt();
    	System.out.println("enter the credit amount");
    	int creditamount=scan.nextInt();
    	String sql="update bank set balance=balance-? where id=?";
    	String sql1="update bank set balance=balance+? where id=?";
    	PreparedStatement stmt = con.prepareStatement(sql);
    	PreparedStatement stmt2 = con.prepareStatement(sql1);
    	stmt.setInt(1, debitamount);stmt.setInt(2, senderid);
    	stmt2.setInt(1, creditamount);stmt2.setInt(2, receiverid);
    	int i = stmt.executeUpdate();
    	int i1 = stmt2.executeUpdate();
    	 if(i1==0||i==0) {
    		    con.rollback();
    		    System.out.println("transaction unsucess");
    		    }else if(i1!=0&&i!=0) {
    		    	con.commit();
    		    	scan.close();
    		    	System.out.println(i1+" transaction sucess");
    		    }
    	
    	
    }
    }


 
	 