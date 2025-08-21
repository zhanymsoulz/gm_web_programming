<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>
        <!-- Dynamic title based on whether the court is being updated or registered -->
        <c:if test="${court != null}">Update</c:if>
        <c:if test="${court == null}">Register</c:if> a Court
    </title>
    <!-- Bootstrap CSS for styling -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
    <!-- Header Navigation -->
    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: blue">
            <div>
                <a href="<%=request.getContextPath()%>/courts?action=list" class="navbar-brand">Court Management</a>
            </div>
            <ul class="navbar-nav">
                <!-- Navigation Links -->
                <li><a href="<%=request.getContextPath()%>/courts?action=list" class="nav-link">Courts</a></li>
                <li><a href="<%=request.getContextPath()%>/courts?action=new" class="nav-link">Add New Court</a></li>
                <li><a href="<%=request.getContextPath()%>/courts?action=edit" class="nav-link">Edit Court</a></li>
                <li><a href="<%=request.getContextPath()%>/view/admin/admin-panel.jsp" class="nav-link">Back to Admin Panel</a></li>
            </ul>
        </nav>
    </header>
    <br>
    <!-- Court Registration or Update Form -->
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <h2>
                    <!-- Heading dynamically changes based on context -->
                    <c:if test="${court != null}">Update</c:if>
                    <c:if test="${court == null}">Register</c:if> a Court
                </h2>
                <form action="<%=request.getContextPath()%>/courts?action=insert" class="nav-link" method="post">
                    <!-- Hidden field for court name in update form -->
                    <c:if test="${court != null}">
                        <input type="hidden" name="courtName" value="${court.courtName}" />
                    </c:if>

                    <!-- Court Name Field -->
                    <fieldset class="form-group">
                        <label>Court Name</label>
                        <input type="text" class="form-control" name="courtName" 
                               required="required"
                               <c:if test="${court != null}">value="${court.courtName}" readonly</c:if> 
                        >
                    </fieldset>

                    <!-- Court Status Dropdown -->
                    <fieldset class="form-group">
                        <label>Court Status</label>
                        <select class="form-control" name="courtStatus">
                            <option value="true" <c:if test="${court != null && court.courtStatus}">selected</c:if>>Available</option>
                            <option value="false" <c:if test="${court != null && !court.courtStatus}">selected</c:if>>Unavailable</option>
                        </select>
                    </fieldset>

                    <!-- Additional Fields for Court Registration -->
                    <c:if test="${court == null}">
                        <!-- Court Type Dropdown -->
                        <fieldset class="form-group">
                            <label>Court Type</label>
                            <select class="form-control" name="courtType">
                                <option value="true" <c:if test="${court != null && court.courtType}">selected</c:if>>Indoor</option>
                                <option value="false" <c:if test="${court != null && !court.courtType}">selected</c:if>>Outdoor</option>
                            </select>
                        </fieldset>

                        <!-- Court Size Dropdown -->
                        <fieldset class="form-group">
                            <label>Court Size</label>
                            <select class="form-control" name="courtSize">
                                <option value="MINIBASKET" <c:if test="${court != null && court.courtSize == 'MINIBASKET'}">selected</c:if>>MiniBasket</option>
                                <option value="ADULTS" <c:if test="${court != null && court.courtSize == 'ADULTS'}">selected</c:if>>Adults</option>
                                <option value="THREE_VS_THREE" <c:if test="${court != null && court.courtSize == 'THREE_VS_THREE'}">selected</c:if>>Three Vs Three</option>
                            </select>
                        </fieldset>

                        <!-- Max Players Field -->
                        <fieldset class="form-group">
                            <label>Max Players</label>
                            <input type="number" class="form-control" name="maxPlayers" required="required"
                                   <c:if test="${court != null}">value="${court.maxPlayers}"</c:if> 
                            >
                        </fieldset>
                    </c:if>

                    <!-- Submit Button -->
                    <button type="submit" class="btn btn-success">
                        <c:if test="${court != null}">Update</c:if>
                        <c:if test="${court == null}">Register</c:if> Court
                    </button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
