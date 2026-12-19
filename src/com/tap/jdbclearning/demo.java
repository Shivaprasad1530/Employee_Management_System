package com.tap.jdbclearning;

import java.sql.*;
import java.util.Scanner;

public class demo {
	static String url = "jdbc:mysql://localhost:3306/shiva";
	static String user = "root";
	static String pass = "Shiva07";
	static Connection connect;
	static Statement stmt;
	static PreparedStatement pstmt;
	static ResultSet res;
	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			Class.forName("com.mysql.cj.jdbc.Driver");
			connect = DriverManager.getConnection(url,user,pass);
			stmt = connect.createStatement();
//			String query = "select * from employee";
//			res = stmt.executeQuery(query);
//			while(res.next() == true) {
//				int id = res.getInt("id");
//				String name = res.getString("name");
//				String email = res.getString("email");
//				String gender = res.getString("gender");
//				String dept = res.getString("dept");
//				int salary = res.getInt("salary");
//				int age = res.getInt("age");
//				System.out.println(id +", " +name+", " +email +", " +gender+", " +dept+", " +salary+", " + age);			
//			}
			
			
//			pstmt = connect.prepareStatement("insert into employee(name,email,gender,dept,salary,age) values (?,?,?,?,?,?)");
//			System.out.println("Enter employee details as follows name,email,gender,dept,salary,age");
//			pstmt.setString(1,sc.next());
//			pstmt.setString(2,sc.next());
//			pstmt.setString(3,sc.next());
//			pstmt.setString(4,sc.next());
//			pstmt.setInt(5,sc.nextInt());
//			pstmt.setInt(6,sc.nextInt());
//			
//			if(pstmt.executeUpdate() ==1) {
//				System.out.println("Employee added sucessfully");
//			}else {
//				System.err.println("Could'nt add employee! try again");
//			}
			
//			pstmt = connect.prepareStatement("update employee set salary = ? where id = ?");
//			System.out.println("Enter salary and id");
//			pstmt.setInt(1,sc.nextInt());
//			pstmt.setInt(2,sc.nextInt());
//			if(pstmt.executeUpdate() ==1) {
//				System.out.println("Salary updated succesfully");
//			}else {
//				System.out.println("Could'nt update salary");
//			}
			
//			pstmt = connect.prepareStatement("delete from employee where id = ?");
//			System.out.println("Enter id of employee to be deleted");
//			pstmt.setInt(1, sc.nextInt());
//			if(pstmt.executeUpdate() ==1) {
//				System.out.println("Employee fired");
//			}else {
//				System.out.println("Unable to fire employee");
//			}
			
			
		}catch(ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException a) {
			System.out.println(a);
		}
	}
}

















