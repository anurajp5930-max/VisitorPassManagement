
<%@ page import="java.sql.*" %>
<%@ page import="com.officevisitor.util.DBConnection" %>

<%
int visitId = Integer.parseInt(request.getParameter("visitId"));

String sql = "SELECT v.visitor_name, v.phone, v.organisation, " +
             "e.employee_name, e.department, " +
             "vi.purpose, vi.visit_date, vi.expected_time, " +
             "vi.pass_number, vi.status " +
             "FROM visits vi " +
             "JOIN visitors v ON vi.visitor_id = v.visitor_id " +
             "JOIN employees e ON vi.employee_id = e.employee_id " +
             "WHERE vi.visit_id = ?";

try (Connection con = DBConnection.getConnection();
     PreparedStatement ps = con.prepareStatement(sql)) {

    ps.setInt(1, visitId);

    try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
%>

<!DOCTYPE html>
<html>
<head>
<title>Visitor Pass</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<div class="pass-box">

    <h2>VISITOR PASS</h2>

   

</div>
<hr>

<p><b>Pass Number:</b> <%= rs.getString("pass_number") %></p>
<p><b>Visitor Name:</b> <%= rs.getString("visitor_name") %></p>
<p><b>Phone:</b> <%= rs.getString("phone") %></p>
<p><b>Organisation:</b> <%= rs.getString("organisation") %></p>
<p><b>Employee to Meet:</b> <%= rs.getString("employee_name") %></p>
<p><b>Department:</b> <%= rs.getString("department") %></p>
<p><b>Purpose:</b> <%= rs.getString("purpose") %></p>
<p><b>Visit Date:</b> <%= rs.getString("visit_date") %></p>
<p><b>Expected Arrival:</b> <%= rs.getString("expected_time") %></p>
<p><b>Status:</b> <%= rs.getString("status") %></p>

<hr>

<button onclick="window.print()">Print Pass</button>
<br><br>
<a href="home.jsp">Home</a>

</body>
</html>

<%
        } else {
            out.println("Visitor pass not found.");
        }
    }
} catch (Exception e) {
    out.println("Error: " + e.getMessage());
}
%>
