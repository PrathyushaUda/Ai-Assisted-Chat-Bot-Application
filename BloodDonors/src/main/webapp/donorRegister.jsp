<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html> <html> <head> 
<title>Donor Registration</title> <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"> </head>
 <body class="container"> <h2 class="mt-4">Donor Registration</h2>
  <form action="registerDonor" method="post">

<label>Blood Group</label>
<select name="bloodGroupId" class="form-control">

<option value="1">A+</option>
<option value="2">A-</option>
<option value="3">B+</option>
<option value="4">B-</option>
<option value="5">AB+</option>
<option value="6">AB-</option>
<option value="7">O+</option>
<option value="8">O-</option>

</select>

<label>Availability</label>
<select name="status" class="form-control">
<option value="Available">Available</option>
<option value="Unavailable">Unavailable</option>
</select>

<button class="btn btn-danger mt-3">Register Donor</button>

</form>
   </body> </html>