package com.parkingreporter.controller;

import com.parkingreporter.dao.ReportDAO;
import com.parkingreporter.model.Report;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ViewReportsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Report> list = new ReportDAO().getAllReports();
            request.setAttribute("reports", list);
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        RequestDispatcher rd = request.getRequestDispatcher("view-reports.jsp");
        rd.forward(request, response);
    }
}
