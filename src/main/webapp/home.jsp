
<%@ page language="java" contentType="text/html;charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Office Visitor Pass Management</title>
<link rel="stylesheet" href="style.css">
<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f2f4f7;
    text-align: center;
    margin: 0;
}
header {
    background-color: #1f3c88;
    color: white;
    padding: 25px;
}
.container {
    margin: 40px auto;
    width: 80%;
}
.card {
    background: white;
    padding: 20px;
    margin: 15px;
    border-radius: 10px;
    display: inline-block;
    width: 220px;
    box-shadow: 0 2px 8px #ccc;
}
a {
    text-decoration: none;
    color: white;
    background-color: #1f3c88;
    padding: 10px 18px;
    border-radius: 5px;
    display: inline-block;
}
a:hover {
    background-color: #14285c;
}
</style>
</head>

<body>

<header>
    <h1>Office Visitor Pass Management System</h1>
    <p>Visitor Registration and Management Portal</p>
</header>

<div class="container">

    <div class="card">
        <h3>Register Visitor</h3>
        <p>Register new visitors and generate passes.</p>
        <a href="register-visitor.jsp">Register</a>
    </div>

    <div class="card">
        <h3>Visitor Pass</h3>
        <p>Manage visitor check-in and check-out.</p>
        <a href="visit-details.jsp">Manage Visit</a>
    </div>

    <div class="card">
        <h3>Search Visitor</h3>
        <p>Search visitor records by name.</p>
        <a href="visitor-search.jsp">Search</a>
    </div>

    <div class="card">
        <h3>Daily Visitor Log</h3>
        <p>View visitor records by date.</p>
        <a href="daily-log.jsp">View Log</a>
    </div>

</div>

</body>
</html>
