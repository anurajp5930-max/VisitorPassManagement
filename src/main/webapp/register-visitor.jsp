<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<body>

<h2>Visitor Registration</h2>

<form action="RegisterVisitorServlet" method="post">

    <label>Visitor Name:</label>
    <input type="text" name="visitorName" required>
    <br><br>

    <label>Phone:</label>
    <input type="text" name="phone" required>
    <br><br>

    <label>Organisation:</label>
    <input type="text" name="organisation">
    <br><br>

   <label>Employee:</label>
   <select name="employeeId" required>
    <option value="">Select Employee</option>
    <option value="1">John - IT (ID: 1)</option>
    <option value="2">John - IT (ID: 2)</option>
    </select>
    <br><br>
    
    <label>Purpose:</label>
    <input type="text" name="purpose" required>
    <br><br>

    <label>Visit Date:</label>
    <input type="date" name="visitDate" required>
    <br><br>

    <label>Expected Arrival:</label>
    <input type="datetime-local" name="expectedTime" required>
    <br><br>

    <button type="submit">Register Visitor</button>

</form>

</body>
</body>
</html>