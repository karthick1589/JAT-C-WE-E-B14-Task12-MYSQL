package sele1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Task12_Q2 {

	public static void main(String[] args) throws SQLException {
		
		//int empcode=1,empage=1,esalary=1;
	
		String db = "jdbc:mysql://localhost:3306/mysql_test";
		
		String sql_query = "insert into employee_info (empcode,empname,empage,esalary) values(?,?,?,?)";
		
		Connection con = DriverManager.getConnection(db,"root","zxasqw12!@");
		
		PreparedStatement stmt = con.prepareStatement(sql_query);
		stmt.setDouble(1, 101);
		stmt.setString(2, "Jenny");
		stmt.setDouble(3, 25);
		stmt.setDouble(4, 10000);
		stmt.addBatch();
		
		stmt.setDouble(1, 102);
		stmt.setString(2, "Jacky");
		stmt.setDouble(3, 30);
		stmt.setDouble(4, 20000);
		stmt.addBatch();
		
		stmt.setDouble(1, 103);
		stmt.setString(2, "Joe");
		stmt.setDouble(3, 20);
		stmt.setDouble(4, 40000);
		stmt.addBatch();
		
		stmt.setDouble(1, 104);
		stmt.setString(2, "John");
		stmt.setDouble(3, 40);
		stmt.setDouble(4, 80000);
		stmt.addBatch();
		
		stmt.setDouble(1, 105);
		stmt.setString(2, "Shameer");
		stmt.setDouble(3, 25);
		stmt.setDouble(4, 90000);
		stmt.addBatch();
		
		int[] rows = stmt.executeBatch();
		System.out.println(rows.length + " rows inserted!");

	}

}
