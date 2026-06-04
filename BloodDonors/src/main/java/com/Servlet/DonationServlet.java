package com.Servlet;

import java.io.IOException;

import com.dao.DonationDAO;
import com.model.Donation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

		@WebServlet("/DonationServlet")
		public class DonationServlet extends HttpServlet {
			private static final long serialVersionUID = 1L;

			
			protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				

				 try {

			            int donorId = Integer.parseInt(request.getParameter("donorId"));
			            int requestId = Integer.parseInt(request.getParameter("requestId"));

			            Donation d = new Donation();   
			            d.setDonorId(donorId);
			            d.setRequestId(requestId);

			            DonationDAO dao = new DonationDAO();

			            boolean success = dao.addDonation(d);

			            if (success) {

			                response.sendRedirect("dashboard.jsp?success=donationDone");

			            } else {

			                response.sendRedirect("dashboard.jsp?error=coolingPeriod");

			            }

			        } catch (Exception e) {

			            e.printStackTrace();
			            response.sendRedirect("dashboard.jsp?error=serverError");

			        }

			    }

			}