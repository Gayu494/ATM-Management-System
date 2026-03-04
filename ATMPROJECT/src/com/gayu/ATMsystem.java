package com.gayu;

import java.sql.*;
import java.util.Scanner;

public class ATMsystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter ATM Number: ");
        String atmNumber = sc.nextLine();

        System.out.print("Enter PIN: ");
       // if(sc.hasNextInt())
        
        int pin = sc.nextInt();

        boolean validUser = false;
        //Reason we use try-catch here:
      // 1) Database operations can fail — like:

        //	Database not reachable

        	//SQL syntax error

        	//Connection failure

        	//Table not found

        //	Null pointers

        //2)	If any of those happen, Java will throw an exception (like SQLException).

       // 3)	Without try-catch, your program will crash immediately.

        //	4)With try-catch, you can handle the exception gracefully — for example:

        //	Show an error message

        //	Log the error
        	//Continue or retry the operation

        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM users WHERE atm_number = ? AND pin = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, atmNumber);
            ps.setInt(2, pin);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                validUser = true;
                System.out.println("Login successful !");
            } else {
                System.out.println("Invalid ATM number or PIN");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (validUser) {
            AtmOperations op = new AtmOperationImpl(atmNumber);
//why while used here
            //To show ATM menu again and again until user chooses to exit
            while (true) {
                System.out.println(" ATM MENU ");
                System.out.println("1. View Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        op.viewbalanceAmount();
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double deposit = sc.nextDouble();
                        op.depositAmount(deposit);
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        double withdraw = sc.nextDouble();
                        op.withdrawAmount(withdraw);
                        break;
                    case 4:
                        System.out.println("Thank you! Exiting...");
                        System.exit(0);//the loop terminates here
                        // This stops the entire program, including the loop. So, even though while(true) runs infinitely, this line breaks the loop and ends the app.
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            }
        }

        sc.close();
    }
}
