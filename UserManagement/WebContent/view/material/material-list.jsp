<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Materials List</title>
    <!-- Include Bootstrap for responsive design -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
    <!-- Header Section -->
    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
            <div>
                <!-- Navigation link to Material Management -->
                <a href="<%=request.getContextPath()%>/materials?action=list" class="navbar-brand">Material Management</a>
            </div>
            <ul class="navbar-nav">
                <!-- Navigation links -->
                <li><a href="<%=request.getContextPath()%>/materials?action=list" class="nav-link">Material List</a></li>
                <li><a href="<%=request.getContextPath()%>/materials?action=new" class="nav-link">Add New Material</a></li>
                <li><a href="<%=request.getContextPath()%>/materials?action=edit" class="nav-link">Material Update</a></li>
                <li><a href="<%=request.getContextPath()%>/view/admin/admin-panel.jsp" class="nav-link">Back to Admin Panel</a></li>
            </ul>
        </nav>
    </header>
    <br>

    <!-- Main Container -->
    <div class="container">
        <h2>Materials List</h2>

        <!-- Display success or error message -->
        <%
            // Determine message type and text based on URL parameter
            String message = request.getParameter("message");
            String messageClass = "";
            String messageText = "";

            if ("success".equals(message)) {
                messageClass = "alert-success";
                messageText = "Success!";
            } else if ("error".equals(message)) {
                messageClass = "alert-danger";
                messageText = "Failed to manage material. Please try again.";
            } else if ("notfound".equals(message)) {
                messageClass = "alert-warning";
                messageText = "Material not found. Please enter a valid material.";
            }
        %>
        <% if (messageText != null && !messageText.isEmpty()) { %>
        <div class="alert <%= messageClass %> text-center" role="alert">
            <%= messageText %>
        </div>
        <% } %>

        <!-- Materials List Table -->
        <c:if test="${empty listMaterials}">
            <!-- Message displayed if no materials are found -->
            <div class="alert alert-warning">No materials found. Please add new materials.</div>
        </c:if>
        <c:if test="${!empty listMaterials}">
            <table class="table table-bordered">
                <thead>
                    <tr>
                        <th>Material ID</th>
                        <th>Material Type</th>
                        <th>Material Usage</th>
                        <th>Material Status</th>
                        <th>Associated Court</th>
                    </tr>
                </thead>
                <tbody>
                    <!-- Iterate through materials and display each material's details -->
                    <c:forEach var="material" items="${listMaterials}">
                        <tr>
                            <td>${material.materialId}</td>
                            <td>
                                <!-- Display material type -->
                                <c:choose>
                                    <c:when test="${material.materialType == 'BALL'}">Ball</c:when>
                                    <c:when test="${material.materialType == 'BASKET'}">Basket</c:when>
                                    <c:when test="${material.materialType == 'CONE'}">Cone</c:when>
                                    <c:otherwise>Unknown</c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <!-- Display material usage -->
                                <c:choose>
                                    <c:when test="${material.materialUsage == false}">Indoor</c:when>
                                    <c:otherwise>Outdoor</c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <!-- Display material status -->
                                <c:choose>
                                    <c:when test="${material.materialStatus == 'AVAILABLE'}">Available</c:when>
                                    <c:when test="${material.materialStatus == 'RESERVED'}">Reserved</c:when>
                                    <c:when test="${material.materialStatus == 'BAD_CONDITION'}">Bad Condition</c:when>
                                    <c:otherwise>Unknown</c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <!-- Display associated court or 'None' if not assigned -->
                                <c:choose>
                                    <c:when test="${material.courtName != null && material.courtName != ''}">
                                        ${material.courtName}
                                    </c:when>
                                    <c:otherwise>None</c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
    </div>
</body>
</html>


