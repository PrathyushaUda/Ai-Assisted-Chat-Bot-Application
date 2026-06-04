package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.db.DBConnection;
import com.model.BloodRequest;

public class BloodRequestDAO {
	public int createRequest(BloodRequest br){

        int requestId = 0;

        try{

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO blood_requests(user_id,blood_group_id,city,units_required,status) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            ps.setInt(1, br.getUserId());
            ps.setInt(2, br.getBloodGroupId());
            ps.setString(3, br.getCity());
            ps.setInt(4, br.getUnitsRequired());
            ps.setString(5, br.getStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()){
                requestId = rs.getInt(1);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return requestId;
    }
}