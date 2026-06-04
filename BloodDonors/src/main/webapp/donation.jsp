<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*"%>
<%@ page import="com.db.DBConnection"%>
<%
if(session.getAttribute("userId")==null){
response.sendRedirect("login.jsp");
return;
}
%>

<!DOCTYPE html>
<html>

<head>

<title>Record Donation</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

</head>

<%
int donorId = 0;

try {

	Connection con = DBConnection.getConnection();

	int userId = (int) session.getAttribute("userId");

	String sql = "SELECT donor_id FROM donors WHERE user_id=?";

	PreparedStatement ps = con.prepareStatement(sql);

	ps.setInt(1, userId);

	ResultSet rs = ps.executeQuery();

	if (rs.next()) {

		donorId = rs.getInt("donor_id");

	}

} catch (Exception e) {
	e.printStackTrace();
}

String requestId = request.getParameter("requestId");
%>

<body class="container">

	<h2 class="mt-4 text-danger">Record Blood Donation</h2>

	<%
	String msg = request.getParameter("success");

	if ("requestSent".equals(msg)) {
	%>

	<div class="alert alert-success">Blood Request Sent Successfully!
		Click below to confirm donation.</div>

	<%
	}
	%>

	<form action="DonationServlet" method="post">

		<!-- Hidden Fields -->

		<input type="hidden" name="donorId" value="<%=donorId%>"> <input
			type="hidden" name="requestId" value="<%=requestId%>">

		<div class="card p-4 shadow mt-3">

			<p>
				<b>Donor ID :</b>
				<%=donorId%></p>

			<p>
				<b>Request ID :</b>
				<%=requestId%></p>

			<button class="btn btn-danger">Donate Blood</button>

		</div>

	</form>

</body>
</html>