<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>
        <!-- Dynamic Title Based on Reservation Context -->Edit Individual Reservation</title>
    <!-- Include Bootstrap for Styling -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
    <!-- Header Section -->
    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
            <div>
                <!-- Navigation Title -->
                <a class="navbar-brand">Reservation Management</a>
            </div>
            <ul class="navbar-nav">
                <!-- Back to User Panel Link -->
                <li><a href="<%=request.getContextPath()%>/view/user/user-panel.jsp" class="nav-link">Back to User Panel</a></li>
            </ul>
        </nav>
    </header>
    <br>

    <!-- Main Content Section -->
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">Edit Reservation</h2>

                <!-- Reservation Form -->
                <form action="<%=request.getContextPath()%>/reservations?action=updateIndividual" method="post">

                    <!-- Reservation ID -->
                    <fieldset class="form-group">
                        <label>Reservation ID</label>
                        <input type="number" name="reservationId" class="form-control" required 
                               value="${reservation != null ? reservation.reservationId : ''}">
                    </fieldset>

                    <!-- Number of Adults -->
                    <fieldset class="form-group">
                        <label>Number of Adults</label>
                        <input type="number" name="numberOfAdults" class="form-control" required 
                               value="${reservation != null ? reservation.numberOfAdults : ''}">
                    </fieldset>

                    <!-- Number of Children -->
                    <fieldset class="form-group">
                        <label>Number of Children</label>
                        <input type="number" name="numberOfChildren" class="form-control" required 
                               value="${reservation != null ? reservation.numberOfChildren : ''}">
                    </fieldset>

                    <!-- Court Name -->
                    <fieldset class="form-group">
                        <label>Court Name</label>
                        <input type="text" name="courtName" class="form-control" required 
                               value="${reservation != null ? reservation.courtName : ''}">
                    </fieldset>

                    <!-- Duration -->
                    <fieldset class="form-group">
                        <label>Duration (in minutes)</label>
                        <input type="number" name="duration" class="form-control" required 
                               value="${reservation != null ? reservation.duration : ''}">
                    </fieldset>

                    <!-- Reservation Date -->
                    <fieldset class="form-group">
                        <label>Reservation Date</label>
                        <input type="date" name="reservationDate" class="form-control" required 
                               value="${reservation != null ? reservation.reservationDate : ''}">
                    </fieldset>

                    <!-- Action Buttons -->
                    <button type="submit" class="btn btn-success">
                        <c:if test="${reservation != null}">Update Reservation</c:if>
                        <c:if test="${reservation == null}">Add Reservation</c:if>
                    </button>
                    <a href="<%=request.getContextPath()%>/reservations?action=list" class="btn btn-secondary">Cancel</a>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
