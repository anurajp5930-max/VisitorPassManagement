package com.officevisitor.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Visit {
	int visitId;
	int visitorId;
	int employeeId;
	String purpose;
	Date visitDate;
	Timestamp expectedTime;
	Timestamp checkinTime;
	Timestamp checkoutTime;
	String passNumber;
	String status;

	public Visit(int visitId, int visitorId, int employeeId, String purpose, Date visitDate, Timestamp expectedTime,
			Timestamp checkinTime, Timestamp checkoutTime, String passNumber, String status) {
		this.visitId = visitId;
		this.visitorId = visitorId;
		this.employeeId = employeeId;
		this.purpose = purpose;
		this.visitDate = visitDate;
		this.expectedTime = expectedTime;
		this.checkinTime = checkinTime;
		this.checkoutTime = checkoutTime;
		this.passNumber = passNumber;
		this.status = status;
	}

	public int getVisitId() {
		return visitId;
	}

	public void setVisitId(int visitId) {
		this.visitId = visitId;
	}

	public int getVisitorId() {
		return visitorId;
	}

	public void setVisitorId(int visitorId) {
		this.visitorId = visitorId;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public Date getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(Date visitDate) {
		this.visitDate = visitDate;
	}

	public Timestamp getExpectedTime() {
		return expectedTime;
	}

	public void setExpectedTime(Timestamp expectedTime) {
		this.expectedTime = expectedTime;
	}

	public Timestamp getCheckinTime() {
		return checkinTime;
	}

	public void setCheckinTime(Timestamp checkinTime) {
		this.checkinTime = checkinTime;
	}

	public Timestamp getCheckoutTime() {
		return checkoutTime;
	}

	public void setCheckoutTime(Timestamp checkoutTime) {
		this.checkoutTime = checkoutTime;
	}

	public String getPassNumber() {
		return passNumber;
	}

	public void setPassNumber(String passNumber) {
		this.passNumber = passNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
