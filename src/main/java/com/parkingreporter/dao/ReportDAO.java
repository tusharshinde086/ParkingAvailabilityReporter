package com.parkingreporter.dao;

import com.parkingreporter.model.Report;
import com.parkingreporter.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {

    private static final String INSERT = 
        "INSERT INTO reports(place_name, status, reporter_name) VALUES(?, ?, ?)";
    private static final String SELECT_ALL = 
        "SELECT * FROM reports ORDER BY time_reported DESC";
    private static final String SELECT_BY_ID = 
        "SELECT * FROM reports WHERE id = ?";
    private static final String UPDATE = 
        "UPDATE reports SET place_name=?, status=?, reporter_name=? WHERE id=?";
    private static final String DELETE = 
        "DELETE FROM reports WHERE id=?";

    public void addReport(Report report) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setString(1, report.getPlaceName());
            ps.setString(2, report.getStatus());
            ps.setString(3, report.getReporterName());
            ps.executeUpdate();
        }
    }

    public List<Report> getAllReports() throws SQLException {
        List<Report> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Report r = new Report();
                r.setId(rs.getInt("id"));
                r.setPlaceName(rs.getString("place_name"));
                r.setStatus(rs.getString("status"));
                r.setTimeReported(rs.getTimestamp("time_reported"));
                r.setReporterName(rs.getString("reporter_name"));
                list.add(r);
            }
        }
        return list;
    }

    public Report getReportById(int id) throws SQLException {
        Report r = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    r = new Report();
                    r.setId(rs.getInt("id"));
                    r.setPlaceName(rs.getString("place_name"));
                    r.setStatus(rs.getString("status"));
                    r.setTimeReported(rs.getTimestamp("time_reported"));
                    r.setReporterName(rs.getString("reporter_name"));
                }
            }
        }
        return r;
    }

    public void updateReport(Report report) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {

            ps.setString(1, report.getPlaceName());
            ps.setString(2, report.getStatus());
            ps.setString(3, report.getReporterName());
            ps.setInt(4, report.getId());
            ps.executeUpdate();
        }
    }

    public void deleteReport(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
