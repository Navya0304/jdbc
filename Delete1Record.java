package jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete1Record {
	static final String jdbc_Url = "jdbc:mysql://localhost:3306/jfs30_32";
    static final String username = "root";
    static final String password = "root";
	public static void main(String[] args) {
		try(
		    Connection connection = DriverManager.getConnection(jdbc_Url,username,password);
			Statement statement = connection.createStatement()){
			String Delete = "delete from employee where eno=333";
			int rowsAffected = statement.executeUpdate(Delete);
			if(rowsAffected==1) {
				System.out.println("record deleted successfully");
			}else {
				System.out.println("Delete operation failed");
			}
		}catch(SQLException e) {
			e.printStackTrace();
			
		}
        
	

	}

}
