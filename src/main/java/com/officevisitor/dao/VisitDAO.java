package com.officevisitor.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.officevisitor.model.Visit;
import com.officevisitor.util.DBConnection;

public class VisitDAO {
    public int insertVisit(Visit visit)throws SQLException {
    	String sql = "INSERT INTO visits (visitor_id, employee_id, purpose, visit_date, expected_time, pass_number, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
    	String passNumber = "VP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    	try(Connection conn = DBConnection.getConnection();
    		PreparedStatement pstmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);){
    		pstmt.setInt(1, visit.getVisitorId());
    		pstmt.setInt(2, visit.getEmployeeId());
    		pstmt.setString(3, visit.getPurpose());
    		pstmt.setDate(4, visit.getVisitDate());
    		pstmt.setTimestamp(5, visit.getExpectedTime());
    		pstmt.setString(6, passNumber);
    		pstmt.setString(7, visit.getStatus());
    		
    		pstmt.executeUpdate();
    		ResultSet rs = pstmt.getGeneratedKeys();
    		if(rs.next()) {
    			return rs.getInt(1);
    		}
    		
    	}
    	return -1;
    }
    
    
    public int checkIn(int visitId) throws SQLException {

        String sql = "UPDATE visits SET checkin_time = NOW(), status = 'Checked In' WHERE visit_id = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, visitId);

            return pstmt.executeUpdate();
        }
    }
    
    public int checkOut(int visitId) throws SQLException {

        String sql = "UPDATE visits SET checkout_time = NOW(), status = 'Checked Out' WHERE visit_id = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, visitId);

            return pstmt.executeUpdate();
        }
    }
    
    
    public List<Visit> searchVisitor(String name) throws SQLException {

        List<Visit> visits = new ArrayList<>();

        String sql = "SELECT * FROM visits WHERE visitor_id IN (SELECT visitor_id FROM visitors WHERE visitor_name LIKE ?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
            	int visitId = rs.getInt("visit_id");
            	int visitorId = rs.getInt("visitor_id");
            	int employeeId = rs.getInt("employee_id");
            	String purpose = rs.getString("purpose");
            	Date visitDate = rs.getDate("visit_date");
            	Timestamp expectedTime = rs.getTimestamp("expected_time");
            	Timestamp checkinTime = rs.getTimestamp("checkin_time");
            	Timestamp checkoutTime = rs.getTimestamp("checkout_time");
            	String passNumber = rs.getString("pass_number");
            	String status = rs.getString("status");

            	Visit visit = new Visit(visitId, visitorId, employeeId, purpose, visitDate, expectedTime, checkinTime, checkoutTime, passNumber, status);

            	visits.add(visit);
            }
        }

        return visits;
    }
    
    public Visit getVisitByPassNumber(String passNumber) throws SQLException {

        String sql = "SELECT * FROM visits WHERE pass_number = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

        	pstmt.setString(1, passNumber.trim());

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {
            	int visitId = rs.getInt("visit_id");
            	int visitorId = rs.getInt("visitor_id");
            	int employeeId = rs.getInt("employee_id");
            	String purpose = rs.getString("purpose");
            	Date visitDate = rs.getDate("visit_date");
            	Timestamp expectedTime = rs.getTimestamp("expected_time");
            	Timestamp checkinTime = rs.getTimestamp("checkin_time");
            	Timestamp checkoutTime = rs.getTimestamp("checkout_time");
            	String passNumbers = rs.getString("pass_number");
            	String status = rs.getString("status");

            	Visit visit = new Visit(visitId, visitorId, employeeId, purpose, visitDate, expectedTime, checkinTime, checkoutTime, passNumbers, status);

            	return visit;  
            }
        }

        return null;
    }
    
    public List<Visit> getDailyLog(Date date) throws SQLException {

        List<Visit> visits = new ArrayList<>();

        String sql = "SELECT * FROM visits WHERE visit_date = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, date);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    int visitId = rs.getInt("visit_id");
                    int visitorId = rs.getInt("visitor_id");
                    int employeeId = rs.getInt("employee_id");
                    String purpose = rs.getString("purpose");
                    Date visitDate = rs.getDate("visit_date");
                    Timestamp expectedTime = rs.getTimestamp("expected_time");
                    Timestamp checkinTime = rs.getTimestamp("checkin_time");
                    Timestamp checkoutTime = rs.getTimestamp("checkout_time");
                    String passNumber = rs.getString("pass_number");
                    String status = rs.getString("status");

                    Visit visit = new Visit(visitId, visitorId, employeeId,
                            purpose, visitDate, expectedTime, checkinTime,
                            checkoutTime, passNumber, status);

                    visits.add(visit);
                }
            }
        }

        return visits;
    }
    
    
}
