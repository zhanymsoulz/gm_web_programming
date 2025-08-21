<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <!-- 
        Title: Reservations List
        Purpose: Displays a list of reservations including details such as reservation ID, type, court name, 
        and other related information. 
        Dependencies: JSTL tag library, Bootstrap for styling, and JSP header inclusion.
    -->
    <title>Reservations List</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
        <!-- 
            Navigation: Provides links to view the reservations list and add new reservations.
        -->
        <div>
            <a class="navbar-brand">Reservation Management</a>
        </div>
        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/reservations?action=list" class="nav-link">Reservations</a></li>
            <li><a href="<%=request.getContextPath()%>/reservations?action=new" class="nav-link">Add New Reservation</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container">
    <h2>Reservations List</h2>
    <!-- 
        Reservations Table
        Purpose: Displays reservation details such as ID, user information, court, duration, and more.
        Data Source: Populated dynamically using JSTL forEach tag to iterate through `listReservations`.
    -->
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Reservation ID</th>
                <th>User ID</th>
                <th>Reservation Type</th>
                <th>Court Name</th>
                <th>Duration (minutes)</th>
                <th>Reservation Date</th>
                <th>Number of People</th>
                <th>Package ID</th>
                <th>Session Number</th>
            </tr>
        </thead>
        <tbody>
            <!-- 
                Iterating through listReservations to populate table rows.
                Each row represents a single reservation's details.
            -->
            <c:forEach var="reservation" items="${listReservations}">
                <tr>
                    <td>${reservation.reservationId}</td>
                    <td>${reservation.userId}</td>
                    <td>${reservation.reservationType}</td>
                    <td>${reservation.courtName}</td>
                    <td>${reservation.duration}</td>
                    <td>${reservation.reservationDate}</td>
                    <td>${reservation.numberOfPeople}</td>
                    <td>${reservation.packageId}</td>
                    <td>${reservation.sessionNumber}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
