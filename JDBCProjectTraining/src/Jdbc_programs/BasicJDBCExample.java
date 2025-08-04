package Jdbc_programs;

import java.sql.*;

public class BasicJDBCExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb"; 
        String user = "root";                               
        String password = "Deadcooper@1";                 

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully");

            
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database");

            
            Statement stmt = con.createStatement();

            
            String createTableSQL = "CREATE TABLE IF NOT EXISTS students ("+ "id INT PRIMARY KEY, " + "name VARCHAR(100), " + "age INT)";
            stmt.executeUpdate(createTableSQL);
            System.out.println("Table 'students' created");

           
            String insertSQL = "INSERT INTO students VALUES (2, 'Abhas Mittal', 24)";
            stmt.executeUpdate(insertSQL);
            System.out.println("Data inserted");

            
            con.close();
            System.out.println("Connection closed");

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found");
            e.printStackTrace();
        } catch (SQLException e) {
        	System.err.println("Sql Error..");
            e.printStackTrace();
        }
    }
}
