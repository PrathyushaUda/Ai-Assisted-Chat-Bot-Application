package com.model;

public class BloodRequest {
	private int requestId;
    private int userId;
    private int bloodGroupId;
    private String city;
    private int unitsRequired;
    private String status;
    private String requestDate;
    public BloodRequest() {
    	
    }
	public int getRequestId() {
		return requestId;
	}
	public void setRequestId(int requestId) {
		this.requestId = requestId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getBloodGroupId() {
		return bloodGroupId;
	}
	public void setBloodGroupId(int bloodGroupId) {
		this.bloodGroupId = bloodGroupId;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getUnitsRequired() {
		return unitsRequired;
	}
	public void setUnitsRequired(int unitsRequired) {
		this.unitsRequired = unitsRequired;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
    
}
