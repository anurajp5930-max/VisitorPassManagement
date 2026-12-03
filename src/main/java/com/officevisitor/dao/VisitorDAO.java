package com.officevisitor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.officevisitor.model.Visitor;
import com.officevisitor.util.DBConnection;

public class VisitorDAO {
  public int insertVisitor(Visitor visitor) throws SQLException {
	  String sql = "INSERT INTO visitors (visitor_name, phone, organisation) VALUES (?, ?, ?)";
	  try(Connection conn =DBConnection.getConnection();
		  PreparedStatement pstmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);){
		  pstmt.setString(1, visitor.getVisitorName());
		  pstmt.setString(2, visitor.getPhone());
		  pstmt.setString(3, visitor.getOrganisation());
		  
		  pstmt.executeUpdate();
		  ResultSet rs = pstmt.getGeneratedKeys();
		  if(rs.next()) {
			  return rs.getInt(1);
		  }
	  }
	  return -1;
  }
}
