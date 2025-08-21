<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Delete Reservation</title>
    <!-- Include Bootstrap for styling and responsiveness -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
    <!-- Header Section -->
    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
            <div>
                <!-- Title for the navigation bar -->
                <a class="navbar-brand">Reservation Management</a>
            </div>
            <ul class="navbar-nav">
                <!-- Navigation link to add a new reservation -->
                <li><a href="<%=request.getContextPath()%>/view/admin/admin-panel.jsp" class="nav-link">Back to Admin Panel</a></li>
            </ul>
        </nav>
    </header>
    <br>

    <!-- Main Content Section -->
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <h2>Delete Reservation</h2>

                <!-- Form for deleting a reservation -->
                <form action="<%=request.getContextPath()%>/reservations?action=remove" class="nav-link" method="post">
                    <!-- Input field for Reservation ID -->
                    <fieldset class="form-group">
                        <label>Reservation ID</label>
                        <input type="text" name="reservationId" class="form-control" required>
                    </fieldset>

                    <!-- Action buttons -->
                    <button type="submit" class="btn btn-success">Delete</button>
                    <a href="<%=request.getContextPath()%>/reservations?action=list" class="btn btn-secondary">Cancel</a>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
