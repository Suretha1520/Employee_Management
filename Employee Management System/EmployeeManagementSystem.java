package com.task.java;
import java.sql.*;
import java.util.Scanner;

public class EmployeeManagementSystem{
	 static final String URL = "jdbc:mysql://localhost:3306/employee_db";
	    static final String USER = "root";
	    static final String PASSWORD = "Suretha@2002";

	    static Connection conn;
	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {
	        try {
	            // Load JDBC Driver
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            conn = DriverManager.getConnection(URL, USER, PASSWORD);

	            while (true) {
	                System.out.println("\n=== Employee Management System ===");
	                System.out.println("1. Add Employee");
	                System.out.println("2. View Employees");
	                System.out.println("3. Update Employee");
	                System.out.println("4. Delete Employee");
	                System.out.println("5. Exit");
	                System.out.print("Enter choice: ");
	                int choice = sc.nextInt();
	                sc.nextLine(); 

	                switch (choice) {
	                    case 1 -> addEmployee();
	                    case 2 -> viewEmployees();
	                    case 3 -> updateEmployee();
	                    case 4 -> deleteEmployee();
	                    case 5 -> {
	                        conn.close();
	                        System.exit(0);
	                    }
	                    default -> System.out.println("Invalid choice! Try again.");
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // CREATE
	    static void addEmployee() {
	        try {
	            System.out.print("Enter name: ");
	            String name = sc.nextLine();
	            System.out.print("Enter department: ");
	            String dept = sc.nextLine();
	            System.out.print("Enter salary: ");
	            double salary = sc.nextDouble();

	            String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            stmt.setString(1, name);
	            stmt.setString(2, dept);
	            stmt.setDouble(3, salary);
	            stmt.executeUpdate();

	            System.out.println("Employee added successfully.");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // READ
	    static void viewEmployees() {
	        try {
	            String sql = "SELECT * FROM employees";
	            Statement stmt = conn.createStatement();
	            ResultSet rs = stmt.executeQuery(sql);

	            System.out.println("\n--- Employee List ---");
	            while (rs.next()) {
	                System.out.printf("ID: %d | Name: %s | Dept: %s | Salary: %.2f\n",
	                        rs.getInt("id"),
	                        rs.getString("name"),
	                        rs.getString("department"),
	                        rs.getDouble("salary"));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // UPDATE
	    static void updateEmployee() {
	        try {
	            System.out.print("Enter Employee ID to update: ");
	            int id = sc.nextInt();
	            sc.nextLine(); 

	            System.out.print("Enter new name: ");
	            String name = sc.nextLine();
	            System.out.print("Enter new department: ");
	            String dept = sc.nextLine();
	            System.out.print("Enter new salary: ");
	            double salary = sc.nextDouble();

	            String sql = "UPDATE employees SET name=?, department=?, salary=? WHERE id=?";
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            stmt.setString(1, name);
	            stmt.setString(2, dept);
	            stmt.setDouble(3, salary);
	            stmt.setInt(4, id);

	            int rows = stmt.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Employee updated successfully.");
	            } else {
	                System.out.println("Employee not found.");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // DELETE
	    static void deleteEmployee() {
	        try {
	            System.out.print("Enter Employee ID to delete: ");
	            int id = sc.nextInt();

	            String sql = "DELETE FROM employees WHERE id=?";
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            stmt.setInt(1, id);

	            int rows = stmt.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Employee deleted successfully.");
	            } else {
	                System.out.println("Employee not found.");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
