package day13_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insertionop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String insert="insert into testdb.student"
				+"(Student_Name,Student_Mobileno,Student_Loc)"+"values('Abhas',9912345678,'kphb');";
		String insert1="insert into testdb.student"
				+"(Student_Name,Student_Mobileno,Student_Loc)"+"values('kiran',9912345678,'kphbone');";
		String insert2="insert into testdb.student"
				+"(Student_Name,Student_Mobileno,Student_Loc)"+"values('saikumar',9912345678,'kphbtwo');";
		String insert3="insert into testdb.student"
				+"(Student_Name,Student_Mobileno,Student_Loc)"+"values('sairam',9912345678,'kphbthree');";
		String insert4="insert into testdb.student"
				+"(Student_Name,Student_Mobileno,Student_Loc)"+"values('saisai',9912345678,'kphbfour');";
		
		try {
			Connection connection=
			DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=12345");
			System.out.println("connection established");
			Statement statement=connection.createStatement();
			int result=statement.executeUpdate(insert);
			int result1=statement.executeUpdate(insert1);
			int result2=statement.executeUpdate(insert2);
			int result3=statement.executeUpdate(insert3);
			int result4=statement.executeUpdate(insert4);
			System.out.println(result);
			System.out.println(result1);
			System.out.println(result2);
			System.out.println(result3);
			System.out.println(result4);
		
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}

}
