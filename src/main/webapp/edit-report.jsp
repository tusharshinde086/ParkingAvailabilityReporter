<%@ page import="com.parkingreporter.model.Report" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Report</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<%
    Report r = (Report) request.getAttribute("report");
%>

<div class="container">
    <h2>Edit Report</h2>

    <form action="updateReport" method="post" class="form-card">

        <input type="hidden" name="id" value="<%= r.getId() %>">

        <label>Place Name</label>
        <input type="text" name="placeName" value="<%= r.getPlaceName() %>" required>

        <label>Status</label>
        <select name="status" required>
            <option value="Empty" <%= r.getStatus().equals("Empty") ? "selected" : "" %>>Empty</option>
            <option value="Few Spots" <%= r.getStatus().equals("Few Spots") ? "selected" : "" %>>Few Spots</option>
            <option value="Full" <%= r.getStatus().equals("Full") ? "selected" : "" %>>Full</option>
        </select>

        <label>Reporter</label>
        <input type="text" name="reporterName" value="<%= r.getReporterName() %>" required>

        <button type="submit" class="btn">Update</button>
        <a href="viewReports" class="btn secondary">Cancel</a>
    </form>
</div>

</body>
</html>
