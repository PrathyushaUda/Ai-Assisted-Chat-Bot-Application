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


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String phone = request.getParameter("phone");
		String city = request.getParameter("city");
		String role = request.getParameter("role");

		try{

		Connection con = DBConnection.getConnection();

		String sql = "INSERT INTO users(name,email,password,phone,city,role) VALUES(?,?,?,?,?,?)";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1, name);
		ps.setString(2, email);
		ps.setString(3, password);
		ps.setString(4, phone);
		ps.setString(5, city);
		ps.setString(6, role);

		int i = ps.executeUpdate();

		if(i>0){

		response.sendRedirect("login.jsp");

		}else{

		response.getWriter().println("Registration Failed");

		}

		}catch(Exception e){

		e.printStackTrace();

		}

		}
		}
