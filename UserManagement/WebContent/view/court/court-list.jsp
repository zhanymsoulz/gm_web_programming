<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Courts List</title>
    <!-- Include Bootstrap for styling -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
    <!-- Header Section -->
    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
            <div>
                <!-- Navigation link to court management -->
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
    <br>

    <!-- Main Container -->
    <div class="container">
        <h2>Courts List</h2>

        <!-- Success or Error Message -->
        <%
            // Fetch message from request parameters
            String message = request.getParameter("message");
            String messageClass = "";
            String messageText = "";

            if ("success".equals(message)) {
                messageClass = "alert-success";
                messageText = "Success!";
            } else if ("error".equals(message)) {
                messageClass = "alert-danger";
                messageText = "Failed to manage court. Please try again.";
            } else if ("notfound".equals(message)) {
                messageClass = "alert-warning";
                messageText = "Court not found. Please enter a valid court name.";
            }
        %>
        <% if (messageText != null && !messageText.isEmpty()) { %>
        <!-- Displaying the message -->
        <div class="alert <%= messageClass %> text-center" role="alert">
            <%= messageText %>
        </div>
        <% } %>

        <!-- Courts List Table -->
        <%
            // Fetch the list of courts from the request attribute
            Object listCourtsObject = request.getAttribute("listCourts");
            if (listCourtsObject == null) {
        %>
            <!-- No courts available message -->
            <div class="alert alert-warning text-center" role="alert">
                No courts found. Please check the database or add a new court.
            </div>
        <% } else { %>
        <!-- Displaying the courts in a table -->
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Court Name</th>
                    <th>Status</th>
                    <th>Type</th>
                    <th>Size</th>
                    <th>Max Players</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="court" items="${listCourts}">
                    <tr>
                        <td>${court.courtName}</td>
                        <!-- Court Status -->
                        <td>
                            <c:choose>
                                <c:when test="${court.courtStatus}">Available</c:when>
                                <c:otherwise>Unavailable</c:otherwise>
                            </c:choose>
                        </td>
                        <!-- Court Type -->
                        <td>
                            <c:choose>
                                <c:when test="${court.courtType}">Indoor</c:when>
                                <c:otherwise>Outdoor</c:otherwise>
                            </c:choose>
                        </td>
                        <!-- Court Size -->
                        <td>${court.courtSize}</td>
                        <!-- Maximum Players -->
                        <td>${court.maxPlayers}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <% } %>
    </div>
</body>
</html>
