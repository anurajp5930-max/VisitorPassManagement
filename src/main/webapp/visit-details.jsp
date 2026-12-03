
<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.sql.*" %>
<%@ page import="com.officevisitor.util.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
<title>Visit Management</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Visitor Check-in / Check-out</h2>

<form action="VisitActionServlet" method="post">

    <label>Pass Number:</label>
    <input type="text" name="passNumber" required>
    <br><br>

    <button type="submit" name="action" value="checkin">Check In</button>
    <button type="submit" name="action" value="checkout">Check Out</button>

</form>

</body>
</html>
