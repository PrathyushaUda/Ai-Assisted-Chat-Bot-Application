<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
<%@ page import="com.model.Donor" %>
<!DOCTYPE html>
<html>

<head>

<title>Donor Results</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

</head>

<body class="container">

<h2 class="mt-4">Available Donors</h2>

<table class="table table-bordered">

<tr>
<th>Donor ID</th>
<th>User ID</th>
<th>Blood Group ID</th>
<th>Status</th>
</tr>

<%

List<Donor> list = (List<Donor>) request.getAttribute("donorList");

if(list != null){

for(Donor d : list){

%>

<tr>

<td><%=d.getDonorId()%></td>
<td><%=d.getUserId()%></td>
<td><%=d.getBloodGroupId()%></td>
<td><%=d.getAvailabilityStatus()%></td>

</tr>

<%
}
}
%>

</table>

</body>
</html>