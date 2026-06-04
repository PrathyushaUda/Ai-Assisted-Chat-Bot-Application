package com.Service;

public class BadgeService {
	public static String getBadge(int donationCount){

		if(donationCount >= 10){
		return "Gold";
		}
		else if(donationCount >= 5){
		return "Silver";
		}
		else if(donationCount >= 1){
		return "Bronze";
		}
		else{
		return "No Badge";
		}

		}

		}