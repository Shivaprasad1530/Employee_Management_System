package com.tap.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeManagement {
	static Connection connect;
	static Statement stmt;
	static ResultSet res;
	static PreparedStatement pstmt;
	static String url = "jdbc:mysql://localhost:3306/shiva";
	static String user = "root";
	static String pass = "password";
	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			Class.forName("com.mysql.cj.jdbc.Driver");
			connect = DriverManager.getConnection(url, user, pass);
			boolean exit = false;
			while(exit != true) {
				System.out.println("Welcome to Employee Management System");
				System.out.println("Please enter relevant number for the required operation");
				System.out.println("1. Display all Employees \n2. Add an Employee \n3. Change salary of an Employee \n4. Delete an Employee \n5. Exit");
				int n = sc.nextInt();
				if(n==1) {
					stmt = connect.createStatement();
					String query = "select * from employee";
					res = stmt.executeQuery(query);
					while(res.next() == true) {
						int id = res.getInt(1);
						String name = res.getString(2);
						String email = res.getString(3);
						String gender = res.getString(4);
						String dept = res.getString(5);
						int salary = res.getInt(6);
						int age = res.getInt(7);
						
						System.out.println(id +", "+name+", "+email+", "+gender+", "+dept+", "+salary+", "+age);						
					}
				}else if(n==2) {
					pstmt = connect.prepareStatement("insert into employee (name,email, gender,dept,salary,age) values (?,?,?,?,?,?)" );
					System.out.println("Enter employee details as follows name,email, gender,dept,salary,age");
					pstmt.setString(1, sc.next());
					pstmt.setString(2, sc.next());
					pstmt.setString(3, sc.next());
					pstmt.setString(4, sc.next());
					pstmt.setInt(5,sc.nextInt());
					pstmt.setInt(6, sc.nextInt());
					if(pstmt.executeUpdate() ==1) {
						System.out.println("Employee added successfully");
					}else {
						System.out.println("Could'nt add Employee");
					}			
				}else if(n==3) {
					pstmt = connect.prepareStatement("update employee set salary = ? where id = ?");
					System.out.println("Enter new salary and id");
					pstmt.setInt(1, sc.nextInt());
					pstmt.setInt(2, sc.nextInt());
					if(pstmt.executeUpdate() ==1) {
						System.out.println("Salary updated successfully");
					}else {
						System.out.println("Could'nt update salary");
					}
				}else if(n==4) {
					pstmt = connect.prepareStatement("delete from employee where id = ?");
					System.out.println("Enter employee id to be deleted");
					pstmt.setInt(1, sc.nextInt());
					if(pstmt.executeUpdate() ==1) {
						System.out.println("Employee deleted successfully");
					}else {
						System.out.println("Could'nt delete Employee");
					}
				}else if(n==5) {
					exit = true;
					System.out.println("----Thank you----");
				}else {
					System.out.println("Enter a valid key");
				}
				System.out.println("----------------------------------------------------------------------------------------------------------------");
			}
			
			
			
			
		}catch(ClassNotFoundException e){
			System.out.println(e);
		}catch(SQLException s) {
			System.out.println(s);
		}
	}
}
