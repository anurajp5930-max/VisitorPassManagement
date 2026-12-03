
<%@ page language="java" contentType="text/html;charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Visitor Search</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Search Visitor</h2>

<form action="VisitorSearchServlet" method="get">

    <label>Visitor Name:</label>
    <input type="text" name="name" required>

    <button type="submit">Search</button>

</form>

</body>
</html>
