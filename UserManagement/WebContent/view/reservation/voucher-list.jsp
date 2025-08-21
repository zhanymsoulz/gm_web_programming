<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Voucher List</title>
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
<div class="container mt-5">
    <h2 class="text-center">Stored Vouchers</h2>

    <c:if test="${empty listVouchers}">
        <div class="alert alert-warning text-center">
            No vouchers found for the given user.
        </div>
    </c:if>

    <c:if test="${!empty listVouchers}">
        <table class="table table-bordered table-striped">
            <thead class="thead-dark">
                <tr>
                    <th>Voucher ID</th>
                    <th>User</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="voucher" items="${listVouchers}">
                    <tr>
                        <td>${voucher.voucherId}</td>
                        <td>${voucher.userId}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <!-- Go Back Button -->
    <div class="text-center mt-4">
        <a href="<%= request.getContextPath() %>/view/user/user-panel.jsp" class="btn btn-secondary">Back to User Panel</a>
    </div>
</div>
</body>
</html>
