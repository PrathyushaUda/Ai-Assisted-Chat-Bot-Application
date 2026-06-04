<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html> <html> <head>

<title>User Registration</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>

body{
background-color:#f5f5f5;
}

.card{
margin-top:60px;
}

</style>

</head>

<body>

<div class="container">

<div class="row justify-content-center">

<div class="col-md-6">

<div class="card shadow">

<div class="card-header text-center bg-danger text-white">

<h3>User Registration</h3>

</div>

<div class="card-body">

<form action="register" method="post">

<div class="mb-3">
<label class="form-label">Full Name</label>
<input type="text" name="name" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Email</label>
<input type="email" name="email" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Password</label>
<input type="password" name="password" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Phone</label>
<input type="text" name="phone" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">City</label>
<input type="text" name="city" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Role</label>
<select name="role" class="form-control">
<option value="user">User</option>
<option value="donor">Donor</option>
</select>
</div>

<div class="d-grid">
<button type="submit" class="btn btn-danger">Register</button>
</div>

</form>

</div>

<div class="card-footer text-center">

Already have an account?
<a href="login.jsp">Login Here</a>

</div>

</div>

</div>

</div>

</div>

</body>
</html>