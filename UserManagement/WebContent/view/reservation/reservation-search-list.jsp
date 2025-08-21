<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reservations List</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
        <div>
            <a class="navbar-brand">Reservation Management</a>
        </div>
        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/view/user/user-panel.jsp" class="nav-link">Back to Admin Panel</a></li>
        </ul>
    </nav>
</header>
    <div class="container mt-5">
        <h2>Reservations List</h2>
        <hr>

        <!-- Error Message -->
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">
                ${errorMessage}
            </div>
        </c:if>

        <!-- Upcoming Reservations -->
        <h3>Upcoming Reservations</h3>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Reservation Date</th>
                    <th>Type</th>
                    <th>Court Name</th>
                    <th>Duration (Minutes)</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="reservation" items="${upcomingReservations}">
                    <tr>
                        <td>${reservation.reservationDate}</td>
                        <td>${reservation.reservationType}</td>
                        <td>${reservation.courtName}</td>
                        <td>${reservation.duration}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <!-- Past Reservations -->
        <h3>Past Reservations</h3>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Reservation Date</th>
                    <th>Type</th>
                    <th>Court Name</th>
                    <th>Duration (Minutes)</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="reservation" items="${pastReservations}">
                    <tr>
                        <td>${reservation.reservationDate}</td>
                        <td>${reservation.reservationType}</td>
                        <td>${reservation.courtName}</td>
                        <td>${reservation.duration}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>
