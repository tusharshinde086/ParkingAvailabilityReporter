<%@ page import="java.util.*, com.parkingreporter.model.Report" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Reports</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h2>All Parking Reports</h2>

    <a href="add-report.jsp" class="btn">Add Report</a>
    <a href="index.jsp" class="btn secondary">Home</a>

    <br><br>

    <%
        List<Report> reports = (List<Report>) request.getAttribute("reports");

        if (reports == null || reports.isEmpty()) {
    %>
        <p>No Reports Found.</p>
    <%
        } else {
    %>

    <table class="data-table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Place</th>
            <th>Status</th>
            <th>Time</th>
            <th>Reporter</th>
            <th>Action</th>
        </tr>
        </thead>

        <tbody>
        <%
            for (Report r : reports) {
        %>
        <tr>
            <td><%= r.getId() %></td>
            <td><%= r.getPlaceName() %></td>
            <td><%= r.getStatus() %></td>
            <td><%= r.getTimeReported() %></td>
            <td><%= r.getReporterName() %></td>

            <td>
                <a href="editReport?id=<%= r.getId() %>" class="btn small">Edit</a>
                <a href="deleteReport?id=<%= r.getId() %>" class="btn small danger"
                   onclick="return confirm('Are you sure?')">Delete</a>
            </td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>

    <%
        }
    %>

</div>

</body>
</html>
