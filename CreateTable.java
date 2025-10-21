package jdbcprograms;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CreateTable {
	static final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";
	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		try {
			//1.load and register the driver
			Class.forName(driver_name);
			//2.establish connection to database
			connection = DriverManager.getConnection(jdbc_Url, userName,password);
			//3.create Statement Object
			statement=connection.createStatement();
			
			String sqlQuery="CREATE TABLE IF NOT EXISTS EMPLOYEE("
			+"ENO INT AUTO_INCREMENT PRIMARY KEY,"
			+"ENAME VARCHAR(100),"
			+"ESAL DECIMAL(10,2),"
			+"EADDR VARCHAR(50)"+")";
			//4.SEND OUR SQL QUERY TO THE DATABASE
			statement.execute(sqlQuery);
			System.out.println("table created successfully");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			if(statement!=null) {
				try {
					connection.close();
					
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(connection!=null) {
				try {
					connection.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
    
	}

}
