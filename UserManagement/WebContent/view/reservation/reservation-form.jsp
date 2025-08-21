<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <!-- 
        Title: Add New Reservation
        Purpose: JSP page for adding a new reservation, capturing user input for reservation details 
        including type, participants, and court details. 
        Dependencies: JSTL tag library, Bootstrap for styling, and JSP header inclusion.
    -->
    <title>Add New Reservation</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
        <!-- 
            Navigation: Provides navigation links for managing reservations and returning to the admin panel.
        -->
        <div>
            <a class="navbar-brand">Reservation Management</a>
        </div>
        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/view/user/user-panel.jsp" class="nav-link">Back to User Panel</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <!-- 
                Form: Reservation Details
                Purpose: Collect user inputs for creating a new reservation. Includes fields such as User ID, 
                reservation type, participant details, and optional voucher/session inputs.
            -->
            <h2>Add New Reservation</h2>
            <form action="<%=request.getContextPath()%>/reservations?action=insert" class="nav-link" method="post">
                <fieldset class="form-group">
                    <!-- Field for User ID -->
                    <label>User ID</label>
                    <input type="text" name="userId" class="form-control" required value="${reservation.userId}">
                </fieldset>
                <fieldset class="form-group">
                    <!-- Dropdown for Reservation Type -->
                    <label>Reservation Type</label>
                    <select name="reservationType" class="form-control">
                        <option value="ADULT" <c:if test="${reservation != null && reservation.reservationType == 'ADULT'}">selected</c:if>>Adult</option>
                        <option value="CHILDREN" <c:if test="${reservation != null && reservation.reservationType == 'CHILDREN'}">selected</c:if>>Children</option>
                        <option value="FAMILY" <c:if test="${reservation != null && reservation.reservationType == 'FAMILY'}">selected</c:if>>Family</option>
                    </select>
                </fieldset>
                <fieldset class="form-group">
                    <!-- Field for Number of Adults -->
                    <label>Number of Adults</label>
                    <input type="number" name="numberOfAdults" class="form-control" required value="${reservation.numberOfAdults}">
                </fieldset>
                <fieldset class="form-group">
                    <!-- Field for Number of Children -->
                    <label>Number of Children</label>
                    <input type="number" name="numberOfChildren" class="form-control" required value="${reservation.numberOfChildren}">
                </fieldset>
                <fieldset class="form-group">
                    <!-- Field for Court Name -->
                    <label>Court Name</label>
                    <input type="text" name="courtName" class="form-control" required value="${reservation.courtName}">
                </fieldset>
                <fieldset class="form-group">
                    <!-- Field for Duration -->
                    <label>Duration (in minutes)</label>
                    <input type="number" name="duration" class="form-control" required value="${reservation.duration}">
                </fieldset>
                <fieldset class="form-group">
                    <!-- Field for Reservation Date -->
                    <label>Reservation Date</label>
                    <input type="date" name="reservationDate" class="form-control" required value="${reservation.reservationDate}">
                </fieldset>
                <fieldset class="form-group">
                    <!-- Field for Voucher ID (Optional) -->
                    <label>Voucher ID (Optional)</label>
                    <input type="number" name="voucherId" class="form-control" value="${reservation.voucherId}">
                </fieldset>
                <fieldset class="form-group">
                    <!-- Field for Session (Optional) -->
                    <label>Session (Optional, Max 5)</label>
                    <input type="number" name="session" class="form-control" max="5" value="${reservation.session}">
                </fieldset>
                <button type="submit" class="btn btn-success">Add Reservation</button>
                <a href="<%=request.getContextPath()%>/reservations?action=list" class="btn btn-secondary">Cancel</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
