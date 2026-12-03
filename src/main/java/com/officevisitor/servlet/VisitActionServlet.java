
package com.officevisitor.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.officevisitor.dao.VisitDAO;
import com.officevisitor.model.Visit;

@WebServlet("/VisitActionServlet")
public class VisitActionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String passNumber = request.getParameter("passNumber");
        String action = request.getParameter("action");

        VisitDAO visitDAO = new VisitDAO();

        try {

            if (passNumber == null || passNumber.trim().isEmpty()) {
                response.getWriter().println("Please enter a pass number.");
                return;
            }

            passNumber = passNumber.trim();

            Visit visit = visitDAO.getVisitByPassNumber(passNumber);

            if (visit == null) {
                response.getWriter().println("Pass number not found.");
                return;
            }

            int visitId = visit.getVisitId();

            if ("checkin".equals(action)) {
                visitDAO.checkIn(visitId);
                response.getWriter().println("Visitor Checked In Successfully!");
            }
            else if ("checkout".equals(action)) {
                visitDAO.checkOut(visitId);
                response.getWriter().println("Visitor Checked Out Successfully!");
            }
            else {
                response.getWriter().println("Invalid action.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}