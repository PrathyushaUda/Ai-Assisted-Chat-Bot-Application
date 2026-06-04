package com.model;

public class Donor {
	private int donorId;
	private int userId;
	private int bloodGroupId;
	private String availabilityStatus;
	private int donationCount;
	private String badgeLevel;
	public Donor() {
		
	}
	public int getDonorId() {
		return donorId;
	}
	public void setDonorId(int donorId) {
		this.donorId = donorId;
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
	public String getAvailabilityStatus() {
		return availabilityStatus;
	}
	public void setAvailabilityStatus(String availabilityStatus) {
		this.availabilityStatus = availabilityStatus;
	}
	public int getDonationCount() {
		return donationCount;
	}
	public void setDonationCount(int donationCount) {
		this.donationCount = donationCount;
	}
	public String getBadgeLevel() {
		return badgeLevel;
	}
	public void setBadgeLevel(String badgeLevel) {
		this.badgeLevel = badgeLevel;
	}
	
}
