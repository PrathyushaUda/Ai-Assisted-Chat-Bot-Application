package com.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/registerDonor")
public class DonorRegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

			HttpSession session = request.getSession(false);

			if(session == null || session.getAttribute("userId") == null){
				response.sendRedirect("login.jsp");
				return;
			}

			int userId = (int) session.getAttribute("userId");

			int bloodGroupId = Integer.parseInt(request.getParameter("bloodGroupId"));

			String status = request.getParameter("status");

			Connection con = DBConnection.getConnection();

			if(con == null){
				response.getWriter().println("Database connection failed");
				return;
			}

			String sql = "INSERT INTO donors(user_id,blood_group_id,availability_status,donation_count,badge_level) VALUES(?,?,?,?,?)";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, userId);
			ps.setInt(2, bloodGroupId);
			ps.setString(3, status);
			ps.setInt(4, 0);
			ps.setString(5, "No Badge");

			int result = ps.executeUpdate();

			if(result > 0){
				response.sendRedirect("dashboard.jsp?success=donorRegistered");
			}else{
				response.getWriter().println("Donor registration failed");
			}

		}catch(Exception e){
			e.printStackTrace();
			response.getWriter().println("Error: " + e.getMessage());
		}

	}
}