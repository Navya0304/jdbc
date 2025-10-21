package jdbcprograms;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteRecEndUser {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "root";

	public static void main(String[] args) {
		try(
			Connection connection = DriverManager.getConnection(jdbc_url,username,password);
			Statement statement = connection.createStatement()){
			Scanner scan = new Scanner(System.in);
			int eno = scan.nextInt();
			String Delete = "delete from employee where eno="+eno+" ";
			int rowsAffected = statement.executeUpdate(Delete);
			if(rowsAffected==1) {
				System.out.println("deleted record successfully");
			}else {
				System.out.println("Deletion operation failed");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	

	}

}
