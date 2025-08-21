<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management Application</title>
    <link rel="stylesheet" 
          href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css" 
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" 
          crossorigin="anonymous">
</head>
<body>
    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue;">
            <div>
                <a class="navbar-brand">User Management Application</a>
            </div>
            <ul class="navbar-nav">
                <li>
                    <a href="<%=request.getContextPath()%>/users?action=list" class="nav-link">Users</a>
                </li>
            </ul>
        </nav>
    </header>
    <br>
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <!-- Conditional Form: Edit or Insert -->
                <form action="../../users?action=<c:if test='${user != null}'>update</c:if><c:if test='${user == null}'>insert</c:if>" method="post">

                    <h2>
                        <c:if test="${user != null}">
                            Edit User
                        </c:if>
                        <c:if test="${user == null}">
                            Add New User
                        </c:if>
                    </h2>

                    <!-- Hidden Field for Edit -->
                    <c:if test="${user != null}">
                        <input type="hidden" name="email" value="<c:out value='${user.email}' />" />
                    </c:if>
                    
                     <!-- User Email -->
                    <fieldset class="form-group">
                        <label>User Email</label>
                        <input type="email" class="form-control" name="email" required="required" 
                               value="<c:out value='${user != null ? user.email : ""}' />"
                               <c:if test='${user != null}'>readonly</c:if> >
                    </fieldset>

                    <!-- User Name -->
                    <fieldset class="form-group">
                        <label>User Name</label>
                        <input type="text" class="form-control" name="name" required="required" 
                               value="<c:out value='${user != null ? user.name : ""}' />">
                    </fieldset>

                    <!-- User Birthday -->
                    <fieldset class="form-group">
                        <label>User Birthday (yyyy-MM-dd)</label>
                        <input type="date" class="form-control" name="birthdate" required="required"
                               value="<c:out value='${user != null ? user.birthdate : ""}' />">
                    </fieldset>
                    
                    <fieldset class="form-group">
            <label for="password">Password</label>
            <input type="password" name="password" id="password" class="form-control" required>
        </fieldset>

                    <!-- Submit Button -->
                    <button type="submit" class="btn btn-success">Save</button>
                    <a href="<%=request.getContextPath()%>/users?action=list" class="btn btn-secondary">Cancel</a>
                </form>
            </div>
        </div>
    </div>
</body>
</html>

