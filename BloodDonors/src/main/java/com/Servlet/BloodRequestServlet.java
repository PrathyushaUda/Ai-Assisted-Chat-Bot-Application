package com.Servlet;

import java.io.IOException;

import com.dao.BloodRequestDAO;
import com.model.BloodRequest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/bloodRequest")
public class BloodRequestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BloodRequest br = new BloodRequest();

		br.setUserId(Integer.parseInt(request.getParameter("userId")));
		br.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroupId")));
		br.setCity(request.getParameter("city"));
		br.setUnitsRequired(Integer.parseInt(request.getParameter("unitsRequired")));
		br.setStatus("Pending");

		BloodRequestDAO dao = new BloodRequestDAO();

		int requestId=dao.createRequest(br);

		response.sendRedirect("donation.jsp?success=requestSent&requestId=" + requestId);

	}

}
