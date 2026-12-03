package com.officevisitor.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.officevisitor.dao.VisitDAO;
import com.officevisitor.model.Visit;

@WebServlet("/VisitorSearchServlet")
public class VisitorSearchServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");

        VisitDAO visitDAO = new VisitDAO();

        try {
            List<Visit> visits = visitDAO.searchVisitor(name);

            request.setAttribute("visits", visits);
            request.setAttribute("searchName", name);

            request.getRequestDispatcher("search-results.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database error: " + e.getMessage());
        }
    }
}
