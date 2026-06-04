package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.Service.BadgeService;
import com.db.DBConnection;
import com.model.Donation;

public class DonationDAO {
	public boolean addDonation(Donation d) {

	    Connection con = null;

	    try {

	        con = DBConnection.getConnection();

	        if (con == null) {
	            System.out.println("Database connection failed");
	            return false;
	        }

	        

	        /* CHECK COOLING PERIOD */

	        String checkSql = "SELECT donation_date FROM donations WHERE donor_id=? ORDER BY donation_date DESC LIMIT 1";

	        PreparedStatement checkPs = con.prepareStatement(checkSql);
	        checkPs.setInt(1, d.getDonorId());

	        ResultSet rs = checkPs.executeQuery();

	        if (rs.next()) {

	            Date lastDonation = rs.getDate("donation_date");

	            long diff = new java.util.Date().getTime() - lastDonation.getTime();

	            long days = diff / (1000 * 60 * 60 * 24);

	            

	            if (days < 90) {

	               
	                return false;

	            }

	        }

	        /* INSERT DONATION */

	        String insertSql = "INSERT INTO donations(donor_id, request_id) VALUES(?,?)";

	        PreparedStatement ps = con.prepareStatement(insertSql);

	        ps.setInt(1, d.getDonorId());
	        ps.setInt(2, d.getRequestId());

	        int result = ps.executeUpdate();

	        

	        if (result > 0) {

	            /* UPDATE DONATION COUNT */

	            String updateSql = "UPDATE donors SET donation_count = donation_count + 1 WHERE donor_id=?";

	            PreparedStatement ups = con.prepareStatement(updateSql);

	            ups.setInt(1, d.getDonorId());

	            ups.executeUpdate();

	            /* GET DONATION COUNT */

	            String countSql = "SELECT donation_count FROM donors WHERE donor_id=?";

	            PreparedStatement cps = con.prepareStatement(countSql);

	            cps.setInt(1, d.getDonorId());

	            ResultSet crs = cps.executeQuery();

	            if (crs.next()) {

	                int count = crs.getInt("donation_count");

	                String badge = BadgeService.getBadge(count);

	                /* UPDATE BADGE */

	                String badgeSql = "UPDATE donors SET badge_level=? WHERE donor_id=?";

	                PreparedStatement bps = con.prepareStatement(badgeSql);

	                bps.setString(1, badge);
	                bps.setInt(2, d.getDonorId());

	                bps.executeUpdate();

	            }

	            return true;
	        }

	    } catch (Exception e) {

	        System.out.println("Error in DonationDAO");

	        e.printStackTrace();

	    }

	    return false;
	}
}