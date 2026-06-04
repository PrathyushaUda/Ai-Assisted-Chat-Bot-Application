package com.model;

public class Donation {
	 private int donationId;
	    private int donorId;
	    private int requestId;
	    private String donationDate;

	    public int getDonationId() {
			return donationId;
		}

		public void setDonationId(int donationId) {
			this.donationId = donationId;
		}

		public int getDonorId() {
			return donorId;
		}

		public void setDonorId(int donorId) {
			this.donorId = donorId;
		}

		public int getRequestId() {
			return requestId;
		}

		public void setRequestId(int requestId) {
			this.requestId = requestId;
		}

		public String getDonationDate() {
			return donationDate;
		}

		public void setDonationDate(String donationDate) {
			this.donationDate = donationDate;
		}

		public Donation() {
	    	
	    }
	    
}
