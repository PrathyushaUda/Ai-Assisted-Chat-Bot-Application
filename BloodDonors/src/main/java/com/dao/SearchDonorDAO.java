package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.db.DBConnection;
import com.model.Donor;

public class SearchDonorDAO {
	public List<Donor> searchDonors(int bloodGroupId, String city){

		List<Donor> donors = new ArrayList<>();

		try{

		Connection con = DBConnection.getConnection();

		String sql = "SELECT d.* FROM donors d JOIN users u ON d.user_id=u.user_id WHERE d.blood_group_id=? AND u.city=? AND d.availability_status='Available'";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, bloodGroupId);
		ps.setString(2, city);

		ResultSet rs = ps.executeQuery();

		while(rs.next()){

		Donor d = new Donor();

		d.setDonorId(rs.getInt("donor_id"));
		d.setUserId(rs.getInt("user_id"));
		d.setBloodGroupId(rs.getInt("blood_group_id"));
		d.setAvailabilityStatus(rs.getString("availability_status"));
		d.setDonationCount(rs.getInt("donation_count"));
		d.setBadgeLevel(rs.getString("badge_level"));

		donors.add(d);

		}

		}catch(Exception e){
		e.printStackTrace();
		}

		return donors;

		}
}
