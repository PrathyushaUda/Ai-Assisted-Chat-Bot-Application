<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html> <html> 
<head>

<title>Search Blood Donor</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>

body{
background: linear-gradient(135deg,#ff4b2b,#ff416c);
height:100vh;
display:flex;
justify-content:center;
align-items:center;
}

.card{
width:450px;
border-radius:10px;
}

</style>

</head>

<body>

<div class="card shadow-lg">

<div class="card-header text-center bg-danger text-white">

<h3>Search Blood Donor</h3>

</div>

<div class="card-body">

<form action="searchDonor" method="post">

<div class="mb-3">

<label class="form-label">Blood Group</label>

<select name="bloodGroupId" class="form-select">

<option value="1">A+</option>
<option value="2">A-</option>
<option value="3">B+</option>
<option value="4">B-</option>
<option value="5">O+</option>
<option value="6">O-</option>
<option value="7">AB+</option>
<option value="8">AB-</option>

</select>

</div>

<div class="mb-3">

<label class="form-label">City</label>

<input type="text" name="city" class="form-control" placeholder="Enter city name" required>

</div>

<div class="d-grid">

<button class="btn btn-danger">Search Donor</button>

</div>

</form>

</div>

<div class="card-footer text-center">

<a href="dashboard.jsp" class="btn btn-secondary btn-sm">Back to Dashboard</a>

</div>

</div>

</body>
</html>