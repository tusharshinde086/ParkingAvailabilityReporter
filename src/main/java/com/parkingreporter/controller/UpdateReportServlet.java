package com.parkingreporter.controller;

import com.parkingreporter.dao.ReportDAO;
import com.parkingreporter.model.Report;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class UpdateReportServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String place = request.getParameter("placeName");
        String status = request.getParameter("status");
        String reporter = request.getParameter("reporterName");

        Report report = new Report(id, place, status, reporter);

        try {
            new ReportDAO().updateReport(report);
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        response.sendRedirect("viewReports");
    }
}
