<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Court</title>
    <!-- Include Bootstrap for styling -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
    <!-- Header Section -->
    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
            <div>
                <!-- Navigation link to Court Management -->
                <a href="<%=request.getContextPath()%>/courts?action=list" class="navbar-brand">Court Management</a>
            </div>
            <ul class="navbar-nav">
                <!-- Navigation links -->
                <li><a href="<%=request.getContextPath()%>/courts?action=list" class="nav-link">Courts</a></li>
                <li><a href="<%=request.getContextPath()%>/courts?action=new" class="nav-link">Add New Court</a></li>
                <li><a href="<%=request.getContextPath()%>/courts?action=edit" class="nav-link">Edit Court</a></li>
                <li><a href="<%=request.getContextPath()%>/view/admin/admin-panel.jsp" class="nav-link">Back to Admin Panel</a></li>
            </ul>
        </nav>
    </header>

    <!-- Main Content -->
    <div class="container col-md-5 mt-5">
        <div class="card">
            <div class="card-body">
                <h2>Edit Court Status</h2>
                <!-- Edit Court Status Form -->
                <form action="<%=request.getContextPath()%>/courts?action=update" class="nav-link" method="post">
                    <!-- Court Name Input -->
                    <fieldset class="form-group">
                        <label>Court Name</label>
                        <input type="text" class="form-control" name="courtName" placeholder="Enter Court Name" required>
                    </fieldset>

                    <!-- Court Status Dropdown -->
                    <fieldset class="form-group">
                        <label>Court Status</label>
                        <select class="form-control" name="courtStatus">
                            <option value="true">Available</option>
                            <option value="false">Unavailable</option>
                        </select>
                    </fieldset>
                    
                    <!-- Submit Button -->
                    <button type="submit" class="btn btn-success">Update Status</button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>