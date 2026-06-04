package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.db.DBConnection;
import com.model.User;

public class UserDAO {
	public boolean registerUser(User user){

		try{

		Connection con = DBConnection.getConnection();

		String sql="INSERT INTO users(name,email,password,phone,city,role) VALUES(?,?,?,?,?,?)";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1,user.getName());
		ps.setString(2,user.getEmail());
		ps.setString(3,user.getPassword());
		ps.setString(4,user.getPhone());
		ps.setString(5,user.getCity());
		ps.setString(6,user.getRole());

		ps.executeUpdate();

		return true;

		}catch(Exception e){
		e.printStackTrace();
		}

		return false;
		}
}
