package com.Servlet;

import java.io.IOException;
import java.util.List;

import com.dao.SearchDonorDAO;
import com.model.Donor;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/searchDonor")
public class SearchDonorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int bloodGroupId = Integer.parseInt(request.getParameter("bloodGroupId"));
		String city = request.getParameter("city");

		SearchDonorDAO dao = new SearchDonorDAO();

		List<Donor> donors = dao.searchDonors(bloodGroupId, city);

		request.setAttribute("donorList", donors);

		RequestDispatcher rd = request.getRequestDispatcher("donorResults.jsp");

		rd.forward(request,response);
	}

}
