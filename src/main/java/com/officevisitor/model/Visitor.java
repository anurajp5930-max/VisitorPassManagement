package com.officevisitor.model;

public class Visitor {
	int visitorId;
	String visitorName;
	String phone;
	String organisation;
	
	public Visitor(int visitorId, String visitorName, String phone, String organisation) {
		
		this.visitorId = visitorId;
		this.visitorName = visitorName;
		this.phone = phone;
		this.organisation = organisation;
	}

	public int getVisitorId() {
		return visitorId;
	}

	public void setVisitorId(int visitorId) {
		this.visitorId = visitorId;
	}

	public String getVisitorName() {
		return visitorName;
	}

	public void setVisitorName(String visitorName) {
		this.visitorName = visitorName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getOrganisation() {
		return organisation;
	}

	public void setOrganisation(String organisation) {
		this.organisation = organisation;
	}
	
	
}
