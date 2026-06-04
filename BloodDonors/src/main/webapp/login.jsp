<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html> <html> 
<head>

<title>Login - LifeStream</title>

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
width:400px;
border-radius:10px;
}

</style>

</head>

<body>

<div class="card shadow-lg">

<div class="card-header text-center bg-danger text-white">

<h3>LifeStream Login</h3>

</div>

<div class="card-body">

<form action="login" method="post">

<div class="mb-3">

<label class="form-label">Email Address</label>

<input type="email" name="email" class="form-control" placeholder="Enter your email" required>

</div>

<div class="mb-3">

<label class="form-label">Password</label>

<input type="password" name="password" class="form-control" placeholder="Enter your password" required>

</div>

<div class="d-grid">

<button type="submit" class="btn btn-danger">Login</button>

</div>

</form>

</div>

<div class="card-footer text-center">

Don't have an account?  
<a href="register.jsp">Register Here</a>

</div>

</div>

</body>
 </html>