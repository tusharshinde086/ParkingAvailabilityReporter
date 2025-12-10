package com.parkingreporter.controller;

import com.parkingreporter.dao.ReportDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class DeleteReportServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            new ReportDAO().deleteReport(id);
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        response.sendRedirect("viewReports");
    }
}
