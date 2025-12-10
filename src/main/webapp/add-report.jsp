<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Report</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h2>Add Parking Availability Report</h2>

    <form action="addReport" method="post" class="form-card">

        <label>Place Name</label>
        <input type="text" name="placeName" required>

        <label>Status</label>
        <select name="status" required>
            <option value="">Select</option>
            <option value="Empty">Empty</option>
            <option value="Few Spots">Few Spots</option>
            <option value="Full">Full</option>
        </select>

        <label>Reporter Name</label>
        <input type="text" name="reporterName" required>

        <button type="submit" class="btn">Submit</button>
        <a href="index.jsp" class="btn secondary">Cancel</a>
    </form>
</div>

</body>
</html>
