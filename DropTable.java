package jdbcprograms;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTable {
	
    static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
    static final String username = "root";
    static final String password = "root";
	public static void main(String[] args) {
		 try(
		    Connection connection = DriverManager.getConnection(jdbc_Url, username, password);
		    Statement statement = connection.createStatement()) {
			 String sql = "DROP TABLE IF EXISTS EMPLOYEE";
			 statement.executeUpdate(sql);
			 System.out.println("table deleted successfully");
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }

	}

}
