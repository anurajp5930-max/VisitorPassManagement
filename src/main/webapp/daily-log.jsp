
<%@ page language="java" contentType="text/html;charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Daily Visitor Log</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Daily Visitor Log</h2>

<form action="DailyLogServlet" method="get">

    <label>Select Date:</label>
    <input type="date" name="date" required>

    <button type="submit">View Log</button>

</form>

</body>
</html>
