
<%@ page language="java" contentType="text/html;charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.officevisitor.model.Visit" %>
<%@ page import="java.sql.Date" %>

<!DOCTYPE html>
<html>
<head>
<title>Daily Visitor Log</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Daily Visitor Log</h2>

<p>
Selected Date: <%= request.getAttribute("selectedDate") %>
</p>

<%
List<Visit> visits = (List<Visit>) request.getAttribute("visits");

if (visits != null && !visits.isEmpty()) {
%>

<table border="1" cellpadding="8">
<tr>
    <th>Visit ID</th>
    <th>Visitor ID</th>
    <th>Employee ID</th>
    <th>Purpose</th>
    <th>Visit Date</th>
    <th>Expected Time</th>
    <th>Check-in</th>
    <th>Check-out</th>
    <th>Pass Number</th>
    <th>Status</th>
</tr>

<%
for (Visit v : visits) {
%>

<tr>
    <td><%= v.getVisitId() %></td>
    <td><%= v.getVisitorId() %></td>
    <td><%= v.getEmployeeId() %></td>
    <td><%= v.getPurpose() %></td>
    <td><%= v.getVisitDate() %></td>
    <td><%= v.getExpectedTime() %></td>
    <td><%= v.getCheckinTime() %></td>
    <td><%= v.getCheckoutTime() %></td>
    <td><%= v.getPassNumber() %></td>
    <td><%= v.getStatus() %></td>
</tr>

<%
}
%>

</table>

<%
} else {
%>

<p>No visitors found for this date.</p>

<%
}
%>

<br>
<a href="daily-log.jsp">Select Another Date</a>
<br>
<a href="home.jsp">Home</a>

</body>
</html>
