
package com.officevisitor.servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.officevisitor.dao.VisitDAO;
import com.officevisitor.model.Visit;

@WebServlet("/DailyLogServlet")
public class DailyLogServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String dateString = request.getParameter("date");
        Date date = Date.valueOf(dateString);

        VisitDAO visitDAO = new VisitDAO();

        try {
            List<Visit> visits = visitDAO.getDailyLog(date);

            request.setAttribute("visits", visits);
            request.setAttribute("selectedDate", date);

            request.getRequestDispatcher("daily-log-results.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database error: " + e.getMessage());
        }
    }
}
