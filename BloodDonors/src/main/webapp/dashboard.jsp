<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%
if(session.getAttribute("userId")==null){
response.sendRedirect("login.jsp");
return;
}
%>

<%@ page import="java.sql.*"%>
<%@ page import="com.db.DBConnection"%>

<%

/* DASHBOARD STATISTICS */

int totalDonors = 0;
int totalRequests = 0;
int totalDonations = 0;

String donorName="";
String bloodGroup="";
String badgeLevel="";
String status="";
int remainingDays=0;

try{

Connection con = DBConnection.getConnection();

Statement st = con.createStatement();

/* TOTAL DONORS */
ResultSet rs1 = st.executeQuery("SELECT COUNT(*) FROM donors");
if(rs1.next()){
totalDonors = rs1.getInt(1);
}

/* TOTAL REQUESTS */
ResultSet rs2 = st.executeQuery("SELECT COUNT(*) FROM blood_requests");
if(rs2.next()){
totalRequests = rs2.getInt(1);
}

/* TOTAL DONATIONS */
ResultSet rs3 = st.executeQuery("SELECT COUNT(*) FROM donations");
if(rs3.next()){
totalDonations = rs3.getInt(1);
}


/* DONOR ELIGIBILITY */

int userId=(int)session.getAttribute("userId");

String sql="SELECT d.donor_id,u.name,b.blood_group_name,d.badge_level FROM donors d JOIN users u ON d.user_id=u.user_id JOIN blood_groups b ON d.blood_group_id=b.blood_group_id WHERE d.user_id=?";

PreparedStatement ps=con.prepareStatement(sql);

ps.setInt(1,userId);

ResultSet rs=ps.executeQuery();

int donorId=0;

if(rs.next()){

donorId=rs.getInt("donor_id");
donorName=rs.getString("name");
bloodGroup=rs.getString("blood_group_name");
badgeLevel = rs.getString("badge_level");

}

/* CHECK LAST DONATION */

String checkSql="SELECT donation_date FROM donations WHERE donor_id=? ORDER BY donation_date DESC LIMIT 1";

PreparedStatement cps=con.prepareStatement(checkSql);

cps.setInt(1,donorId);

ResultSet crs=cps.executeQuery();

if(crs.next()){

Date lastDonation=crs.getDate("donation_date");

long diff=new java.util.Date().getTime()-lastDonation.getTime();

long days=diff/(1000*60*60*24);

if(days>=90){

status="eligible";

}else{

status="cooling";
remainingDays=(int)(90-days);

}

}else{

status="eligible";

}

}catch(Exception e){
e.printStackTrace();
}
%>


<!DOCTYPE html>
<html>

<head>

<title>LifeStream Dashboard</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>

body{
background-color:#f5f7fa;
}

.hero{
background:linear-gradient(rgba(0,0,0,0.6),rgba(0,0,0,0.6)),
url("https://images.unsplash.com/photo-1615461066841-6116e61058f4");
background-size:cover;
background-position:center;
color:white;
padding:80px 20px;
text-align:center;
}

.dashboard-card{
transition:0.3s;
}

.dashboard-card:hover{
transform:scale(1.05);
}

.stat-card{
border-left:5px solid #dc3545;
}

</style>

</head>

<body>

<!-- Navbar -->

<nav class="navbar navbar-expand-lg navbar-dark bg-danger">

<div class="container">

<a class="navbar-brand" href="#">🩸 LifeStream</a>

<div class="ms-auto">

<a href="dashboard.jsp" class="nav-link text-white d-inline">Dashboard</a>

<a href="searchDonor.jsp" class="nav-link text-white d-inline">Search Donor</a>

<a href="requestBlood.jsp" class="nav-link text-white d-inline">Request Blood</a>

<a href="logout" class="btn btn-light btn-sm ms-2">Logout</a>

</div>

</div>

</nav>


<!-- SUCCESS MESSAGE -->

<div class="container mt-3">

<%
String success = request.getParameter("success");

if("donorRegistered".equals(success)){
%>

<div class="alert alert-success alert-dismissible fade show" role="alert">
<strong>Success!</strong> Donor Registered Successfully.
<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
</div>

<%
}

if("requestSent".equals(success)){
%>

<div class="alert alert-success alert-dismissible fade show" role="alert">
<strong>Success!</strong> Blood Request Submitted Successfully.
<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
</div>

<%
}
%>

</div>


<!-- Hero Section -->

<div class="hero">

<h1>Blood Donor Coordination Platform</h1>

<p>Connecting donors and patients to save lives</p>

<a href="searchDonor.jsp" class="btn btn-danger btn-lg mt-3">
Find Blood Donor
</a>

</div>


<!-- Statistics Section -->

<div class="container mt-5">

<div class="row g-4">

<div class="col-md-4">

<div class="card shadow stat-card text-center">

<div class="card-body">

<h3><%= totalDonors %></h3>

<p>Total Donors</p>

</div>

</div>

</div>


<div class="col-md-4">

<div class="card shadow stat-card text-center">

<div class="card-body">

<h3><%= totalRequests %></h3>

<p>Blood Requests</p>

</div>

</div>

</div>


<div class="col-md-4">

<div class="card shadow stat-card text-center">

<div class="card-body">

<h3><%= totalDonations %></h3>

<p>Successful Donations</p>

</div>

</div>

</div>

</div>

</div>


<!-- Donor Eligibility Card -->

<div class="container mt-5">

<div class="card shadow p-4">

<h4 class="text-danger">Donor Eligibility</h4>

<p><b>Donor Name :</b> <%= donorName %></p>

<p><b>Blood Group :</b> <%= bloodGroup %></p>
<p><b>Donor Badge :</b> 
<span class="badge bg-warning text-dark">
🥇 <%= badgeLevel %>
</span>
</p>

<p><b>Status :</b>

<%
if("eligible".equals(status)){
%>

<span style="color:green;font-weight:bold;">
✔ Eligible to Donate
</span>

<%
}else{
%>

<span style="color:red;font-weight:bold;">
❌Not Eligible to Donate Yet 
(Next Donation in <%= remainingDays %> days)
</span>

<%
}
%>

</p>

</div>

</div>


<!-- Action Section -->

<div class="container mt-5">

<h3 class="text-center mb-4">Quick Actions</h3>

<div class="row g-4">

<div class="col-md-4">

<div class="card shadow dashboard-card text-center">

<img src="https://cdn-icons-png.flaticon.com/512/2966/2966484.png" width="100" class="mx-auto mt-3">

<div class="card-body">

<h5>Search Blood Donor</h5>

<p>Find donors by blood group and city.</p>

<a href="searchDonor.jsp" class="btn btn-primary">Search</a>

</div>

</div>

</div>


<div class="col-md-4">

<div class="card shadow dashboard-card text-center">

<img src="https://cdn-icons-png.flaticon.com/512/4320/4320371.png" width="100" class="mx-auto mt-3">

<div class="card-body">

<h5>Request Blood</h5>

<p>Submit blood request for emergency patients.</p>

<a href="requestBlood.jsp" class="btn btn-warning">Request</a>

</div>

</div>

</div>


<div class="col-md-4">

<div class="card shadow dashboard-card text-center">

<img src="https://cdn-icons-png.flaticon.com/512/3774/3774299.png" width="100" class="mx-auto mt-3">

<div class="card-body">

<h5>Register as Donor</h5>

<p>Join the donor network and save lives.</p>

<a href="donorRegister.jsp" class="btn btn-danger">Register</a>

</div>

</div>

</div>

</div>

</div>


<!-- Footer -->

<footer class="bg-dark text-white text-center p-3 mt-5">

<p>© 2026 LifeStream Blood Donor Coordination System</p>

</footer>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>