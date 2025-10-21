package jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class MultipleRecDelete {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "root";

	public static void main(String[] args) {
		try(
			Connection connection = DriverManager.getConnection(jdbc_url,username,password);
			Statement statement = connection.createStatement()){
			Scanner scan = new Scanner(System.in);
			System.out.println("Enter no.of records to be deleted:");
			int multipleRecords = scan.nextInt();
			for(int i=0;i<multipleRecords;i++) {
				System.out.println("enter the eno for" +(i+1)+"to be deleted");
				int eno=scan.nextInt();
				String delete = "delete from employee where eno="+eno+" ";
				int rowsAffected = statement.executeUpdate(delete);
				if(rowsAffected==1) {
					System.out.println("Deleted records"+(i+1)+"successfully");
				}else {
					System.out.println("Delete operation failed");
				}
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		

	}

}
