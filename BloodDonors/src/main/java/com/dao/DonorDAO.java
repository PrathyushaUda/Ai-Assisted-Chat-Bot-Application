package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.db.DBConnection;
import com.model.Donor;

public class DonorDAO {
	public boolean registerDonor(Donor donor){

		try{

		Connection con = DBConnection.getConnection();

		String sql = "INSERT INTO donors(user_id,blood_group_id,availability_status,donation_count,badge_level) VALUES(?,?,?,?,?)";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, donor.getUserId());
		ps.setInt(2, donor.getBloodGroupId());
		ps.setString(3, donor.getAvailabilityStatus());
		ps.setInt(4, donor.getDonationCount());
		ps.setString(5, donor.getBadgeLevel());

		ps.executeUpdate();

		return true;

		}catch(Exception e){
		e.printStackTrace();
		}

		return false;
		}
}
