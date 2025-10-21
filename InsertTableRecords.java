package jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertTableRecords {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
    static final String username = "root";
    static final String password = "root";
	public static void main(String[] args) {
	try(
		Connection connection = DriverManager.getConnection(jdbc_Url,username,password);
			Statement statement = connection.createStatement()){
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter number of records to insert:");
		int numberOfRecords=scan.nextInt();
		for(int i=0;i<numberOfRecords;i++) {
		System.out.println("Enter details for record:"+(i+1));
		System.out.println("Enter employee no:");
		int eno=scan.nextInt();
		System.out.println("Enter employee name:");
		String ename = scan.next();
		System.out.println("Enter employee salary:");
		double esal = scan.nextDouble();
		System.out.println("Enter employee address:");
		String eaddr = scan.next();
		String insertSql = "insert into employee(eno,ename,esal,eaddr)"
				+"values("+eno+",'" + ename+ "',"
				+ esal+ ",'"+eaddr+"')";
		
//		String insertSql = "insert into employee(eno,ename,esal,eaddr)" 
//				+"values(111,'malli',60000,'hyd')";
		int rowsAffected = statement.executeUpdate(insertSql);
		if(rowsAffected==1) {
			System.out.println("records inserted successfully");
		}else {
			System.out.println("Failed to insert method");
		}
		}
	}catch(SQLException e) {
		e.printStackTrace();
	}
	
	

	}

}

/*delete single record without end user values
 * delete single record input from  end user
 * delete multiple records input from end user
 * 
 * 
 */
