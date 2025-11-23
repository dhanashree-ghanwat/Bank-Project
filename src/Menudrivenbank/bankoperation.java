package Menudrivenbank;

import java.sql.*;


import java.util.Scanner;

public class bankoperation {

    @SuppressWarnings("resource")
	void insertData() throws ClassNotFoundException, SQLException {
    	Class.forName("com.mysql.cj.jdbc.Driver"); // correct MySQL driver name

    	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/BankManagement", "root", "root");

        String insertquery = "insert into customer1 values(?, ?, ?,?,?)";
        PreparedStatement ps = con.prepareStatement(insertquery);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account No: ");
        int acc_no = sc.nextInt();
        System.out.print("Enter Customer Name: ");
        String name = sc.next();
        System.out.print("Enter Customer Email: ");
        String email = sc.next();
        System.out.print("Enter Customer Phone Number: ");
        int phone = sc.nextInt();
        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        ps.setInt(1, acc_no);
        ps.setString(2, name);
        ps.setString(3, email);
        ps.setLong(4, phone);
        ps.setDouble(5, balance);
        

        ps.executeUpdate(); // use executeUpdate for insert/update/delete
        System.out.println("Data inserted successfully!");

        con.close();
    }

    void selectData() throws ClassNotFoundException, SQLException {

	    Class.forName("com.mysql.cj.jdbc.Driver");

	    Connection con = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/BankManagement", "root", "root");

	    @SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
	    System.out.print("Enter Account No to search: ");
	    int acc_no = sc.nextInt();

	    String query = "SELECT * FROM customer WHERE cust_accountno = ?";
	    PreparedStatement ps = con.prepareStatement(query);
	    ps.setInt(1, acc_no);

	    ResultSet rs = ps.executeQuery();

	    if (rs.next()) {

	        System.out.println("\n------ Customer Details ------");
	        System.out.println("Account No : " + rs.getInt(1));
	        System.out.println("Name       : " + rs.getString(2));
	        System.out.println("Email      : " + rs.getString(3));
	        System.out.println("Phone      : " + rs.getLong(4));
	        System.out.println("Balance    : " + rs.getDouble(5));
	        System.out.println("--------------------------------");
	    } 
	    else {
	        System.out.println("No customer found with account number: " + acc_no);
	    }

	    con.close();
	}
    
    void updateData() throws ClassNotFoundException, SQLException {

	    Class.forName("com.mysql.cj.jdbc.Driver");

	    Connection con = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/BankManagement", "root", "root");

	    @SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);

	    System.out.print("Enter Account No to update: ");
	    int acc_no = sc.nextInt();

	    // First check if the record exists
	    String checkQuery = "SELECT * FROM customer WHERE cust_accountno = ?";
	    PreparedStatement checkPs = con.prepareStatement(checkQuery);
	    checkPs.setInt(1, acc_no);

	    ResultSet rs = checkPs.executeQuery();

	    if (!rs.next()) {
	        System.out.println("No customer found with account number: " + acc_no);
	        con.close();
	        return;
	    }

	    System.out.println("Existing Customer Details:");
	    System.out.println("Name    : " + rs.getString(2));
	    System.out.println("Email   : " + rs.getString(3));
	    System.out.println("Phone   : " + rs.getLong(4));
	    System.out.println("Balance : " + rs.getDouble(5));

	    // Get new values
	    System.out.print("Enter New Name: ");
	    String newName = sc.next();

	    System.out.print("Enter New Email: ");
	    String newEmail = sc.next();

	    System.out.print("Enter New Phone Number: ");
	    long newPhone = sc.nextLong();

	    System.out.print("Enter New Balance: ");
	    double newBalance = sc.nextDouble();

	    // Update query
	    String updateQuery = "UPDATE customer SET cust_name=?, cust_email=?, cust_phone=?, cust_balance=? WHERE cust_accountno=?";
	    PreparedStatement ps = con.prepareStatement(updateQuery);

	    ps.setString(1, newName);
	    ps.setString(2, newEmail);
	    ps.setLong(3, newPhone);
	    ps.setDouble(4, newBalance);
	    ps.setInt(5, acc_no);

	    int rowsAffected = ps.executeUpdate();

	    if (rowsAffected > 0) {
	        System.out.println("\nCustomer data updated successfully!");
	    } else {
	        System.out.println("Failed to update data.");
	    }

	    con.close();
	}
    @SuppressWarnings("resource")
	void deleteData() throws ClassNotFoundException, SQLException {

	    Class.forName("com.mysql.cj.jdbc.Driver");

	    Connection con = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/BankManagement", "root", "root");

	    Scanner sc = new Scanner(System.in);

	    System.out.print("Enter Account No to delete: ");
	    int acc_no = sc.nextInt();

	    // First check if record exists
	    String checkQuery = "SELECT * FROM customer WHERE cust_accountno = ?";
	    PreparedStatement checkPs = con.prepareStatement(checkQuery);
	    checkPs.setInt(1, acc_no);

	    ResultSet rs = checkPs.executeQuery();

	    if (!rs.next()) {
	        System.out.println("No customer found with account number: " + acc_no);
	        con.close();
	        return;
	    }

	    System.out.println("\nCustomer Found:");
	    System.out.println("Name    : " + rs.getString(2));
	    System.out.println("Email   : " + rs.getString(3));
	    System.out.println("Phone   : " + rs.getLong(4));
	    System.out.println("Balance : " + rs.getDouble(5));

	    // Confirm delete
	    System.out.print("\nAre you sure you want to delete this record? (yes/no): ");
	    String confirm = sc.next();

	    if (!confirm.equalsIgnoreCase("yes")) {
	        System.out.println("Delete operation cancelled.");
	        con.close();
	        return;
	    }

	    // Delete query
	    String deleteQuery = "DELETE FROM customer WHERE cust_accountno = ?";
	    PreparedStatement ps = con.prepareStatement(deleteQuery);
	    ps.setInt(1, acc_no);

	    int rowsAffected = ps.executeUpdate();

	    if (rowsAffected > 0) {
	        System.out.println("\nCustomer record deleted successfully!");
	    } else {
	        System.out.println("Failed to delete customer.");
	    }

	    con.close();
	}    
   }
