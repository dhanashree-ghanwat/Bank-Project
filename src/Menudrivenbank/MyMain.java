package Menudrivenbank;

import java.sql.SQLException;
import java.util.Scanner;

public class MyMain {
	@SuppressWarnings("resource")
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        bankoperation b = new bankoperation(); 
        int choice;

        do {
            System.out.println("\n0. Exit");
            System.out.println("1. Insert Data");
            System.out.println("2. Select Data");
            System.out.println("3. Update Data");
            System.out.println("4. Delete Data");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 0:
                    System.out.println("Exiting...");
                    break;

                case 1:
                    b.insertData(); // call method through object
                    break;

                case 2:
                    b.selectData();
                    break;

                case 3:
                    b.updateData();
                    break;

                case 4:
                    b.deleteData();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
