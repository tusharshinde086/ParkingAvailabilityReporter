package com.parkingreporter.controller;

import com.parkingreporter.dao.ReportDAO;
import com.parkingreporter.model.Report;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class EditReportServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            Report r = new ReportDAO().getReportById(id);
            request.setAttribute("report", r);
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        RequestDispatcher rd = request.getRequestDispatcher("edit-report.jsp");
        rd.forward(request, response);
    }
}
