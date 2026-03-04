package com.gayu;

import java.sql.*;

public class AtmOperationImpl implements AtmOperations {

    private String currentAtmNumber;

    public AtmOperationImpl(String atmNumber) {
        this.currentAtmNumber = atmNumber;
    }
    //dml-updatequery
    //dql-selectqery

    @Override
    public void viewbalanceAmount() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT balance FROM users WHERE atm_number = ?";
            //executes a precompiled sql statement
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, currentAtmNumber);
            ResultSet rs = ps.executeQuery();
            //executeQuery()  run SELECT statements only.
            if (rs.next())
            //does two two jobs
           // 1.moves the pointer
           //2.checks
            	{
                System.out.println("Available Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("ATM number not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void depositAmount(double depositAmount) {
        try (Connection conn = DBConnection.getConnection())
        {
        	//dml
        	//syntax
        	//UPDATE <table_name>
        	//SET <column1> = <new_value1>, <column2> = <new_value2>, ...
        	//		WHERE <condition>;

            String updateQuery = "UPDATE users SET balance = balance + ? WHERE atm_number = ?";
            PreparedStatement ps = conn.prepareStatement(updateQuery);
            ps.setDouble(1, depositAmount);
            ps.setString(2, currentAtmNumber);
            int rows = ps.executeUpdate();
            //based on the query (insert ,update, delete....) 
            //rows object is the number of rows affected while executing a query
            if (rows > 0) {
                System.out.println(" " + depositAmount + " deposited successfully.");
            } else {
                System.out.println("Deposit failed. ATM Number not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
 


    @Override
    public void withdrawAmount(double withdrawAmount) {
        try (Connection conn = DBConnection.getConnection()) 
        {
        	//dql
        	//retrieving the balance from the user
            String selectQuery = "SELECT balance FROM users WHERE atm_number = ?";
            PreparedStatement ps = conn.prepareStatement(selectQuery);
            ps.setString(1, currentAtmNumber);
            ResultSet rs = ps.executeQuery();
         //rs.next()-> This checks if your query returned at least one row.
            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");
                if (withdrawAmount <= currentBalance) {
                    double newBalance = currentBalance - withdrawAmount;
                    //updating the new balance after withdrawing
                    String updateQuery = "UPDATE users SET balance = ? WHERE atm_number = ?";
                    PreparedStatement updatePs = conn.prepareStatement(updateQuery);
                    updatePs.setDouble(1, newBalance);
                    updatePs.setString(2, currentAtmNumber);
                    updatePs.executeUpdate();

                    System.out.println("₹" + withdrawAmount + " withdrawn successfully.");
                } else {
                    System.out.println("Insufficient balance.");
                }
            } else {
                System.out.println("ATM Number not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}