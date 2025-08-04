package day13_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Selectionop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String select= "Select * from Users";
		
		try {
			Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb? user=root & password=Deadcooper@1");
			Statement st= conn.createStatement();
			ResultSet rs=st.executeQuery(select);
			
			while(rs.next()) {
				System.out.println("UserName : "+rs.getString("User_name"));
				
				System.out.println("user Mobile Number:"+rs.getLong("user_Mobile_Number"));
				
				System.out.println("User Date Of Birth:"+rs.getDate("User_Date_Of_Birth"));

				
			}
			
		}catch(SQLException e) {
			System.out.println("SQL error..");
			e.printStackTrace();
			
		}

	}

}
