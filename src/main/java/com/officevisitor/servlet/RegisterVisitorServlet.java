package com.officevisitor.servlet;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Timestamp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.officevisitor.dao.VisitDAO;
import com.officevisitor.dao.VisitorDAO;
import com.officevisitor.model.Visit;
import com.officevisitor.model.Visitor;
@WebServlet("/RegisterVisitorServlet")
public class RegisterVisitorServlet extends HttpServlet {


	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String visitorName = request.getParameter("visitorName");
        String phone = request.getParameter("phone");
        String organisation = request.getParameter("organisation");

        int employeeId = Integer.parseInt(request.getParameter("employeeId"));
        String purpose = request.getParameter("purpose");

        Date visitDate = Date.valueOf(request.getParameter("visitDate"));

        String time = request.getParameter("expectedTime");
        Timestamp expectedTime = Timestamp.valueOf(time.replace("T", " ") + ":00");

        Visitor visitor = new Visitor(0, visitorName, phone, organisation);

        VisitorDAO visitorDAO = new VisitorDAO();
        VisitDAO visitDAO = new VisitDAO();

        try {

            int visitorId = visitorDAO.insertVisitor(visitor);

            if (visitorId != -1) {

                Visit visit = new Visit(
                        0,
                        visitorId,
                        employeeId,
                        purpose,
                        visitDate,
                        expectedTime,
                        null,
                        null,
                        null,
                        "Scheduled"
                );

                int visitId = visitDAO.insertVisit(visit);

                if (visitId != -1) {
                    response.sendRedirect("visitor-pass.jsp?visitId=" + visitId);
                } else {
                    response.getWriter().println("Visit registration failed.");
                }

            } else {
                response.getWriter().println("Visitor registration failed.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println(e.getMessage());
        }
    }
}