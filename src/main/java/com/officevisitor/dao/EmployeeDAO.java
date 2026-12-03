package com.officevisitor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.officevisitor.model.Employee;
import com.officevisitor.util.DBConnection;

public class EmployeeDAO {
  public List<Employee>getAllEmployees()throws SQLException{
	List<Employee> employee = new ArrayList<>();
	String sql ="SELECT * FROM employees";
	try(Connection conn = DBConnection.getConnection();
		PreparedStatement pstmt = conn.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();){
		
		while(rs.next()) {
		  int id =rs.getInt("employee_id");
		  String name = rs.getString("employee_name");
		  String department = rs.getString("department");
		  String email = rs.getString("email");
		  
		  Employee emp = new Employee(id, name, department,email);
		  employee.add(emp);
		}
		
	}
	return employee;  
  }
}
