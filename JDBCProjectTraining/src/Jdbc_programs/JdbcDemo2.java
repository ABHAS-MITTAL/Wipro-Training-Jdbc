package Jdbc_programs;
import java.sql.*;

public class JdbcDemo2 {
    public static void main(String args[]) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String pwd = "Deadcooper@1";

        // load the register(mysql jdbc driver)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // jvm is trying to load the jdbc class during the run time
            // if jar file is not found it will be getting error
        } catch (ClassNotFoundException e) {
            // TODO: handle exception
            System.err.println("my sql driver not found");
            e.printStackTrace();
            return;
        }

        try (Connection con = DriverManager.getConnection(url, userName, pwd)) {
            Statement st = con.createStatement();
            
            // ❌ This line has syntax issues
            String user = " create table users(id int Auto_increment primary key, name varchar(100), number varchar(10))";
            st.executeUpdate(user);
            System.out.println("table users is created in mysql");
            String val="Insert into users(id,name,number) values(?,?,?)";
            //To add multiple parameters
            try(PreparedStatement ps= con.prepareStatement(val)){
            	//prepared statement is a inbuilt statement in a interface class
            	ps.setString(1,"Abhas");
            	ps.setInt(2, 7671);
            	ps.addBatch();
            	int[] arr= ps.executeBatch();
            	//All the rows inserted into the database at a single batch
            	System.out.printf("inserted rows",(int)java.util.stream.IntStream.of(arr).filter(c-> c>0).count());
            }
            //Select Data
            String query="Select * from users";
            try(ResultSet rs = st.executeQuery(query)){
            	while(rs.next()) {
        //    		int ids=rs.getInt(1);
            		String name=rs.getString(2);
            		int number= rs.getInt(3);
            		
            		System.out.println("Name is = "+name +"number= "+number);
            	}
            }
        }catch(SQLException e) {
        	System.out.println("System operation failed");
        	e.printStackTrace();
        }
    }
}
