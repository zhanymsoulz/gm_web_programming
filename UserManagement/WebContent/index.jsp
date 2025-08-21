<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="include/header.jsp" %>
<html>
<head>
    <title>Welcome to Court Management System</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
<div class="container text-center mt-5">
    <h1>Welcome to the Court Management System</h1>
    <p>Please select an option below:</p>
    <div class="mt-4">
        <a href="view/admin/admin-login.jsp" class="btn btn-primary">Admin Login</a>
        <a href="view/user/user-login.jsp" class="btn btn-success">User Login</a>
        <a href="view/user/user-form.jsp" class="btn btn-warning">User Sign Up</a>
    </div>
</div>
</body>
</html>
