<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>
        <!-- Dynamic title based on whether the material is being updated or added -->
        <c:if test="${material != null}">Update</c:if>
        <c:if test="${material == null}">Add</c:if> Material to Court
    </title>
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
                <!-- Navigation link to Material Management -->
                <a href="<%=request.getContextPath()%>/materials?action=list" class="navbar-brand">Material Management</a>
            </div>
            <ul class="navbar-nav">
                <!-- Navigation link to the materials list -->
                <li><a href="<%=request.getContextPath()%>/materials?action=list" class="nav-link">Materials</a></li>
            </ul>
        </nav>
    </header>
    <br>

    <!-- Main Container for Material Form -->
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <h2>Update Material</h2>

                <!-- Material Form -->
                <form action="<%=request.getContextPath()%>/materials?action=update" class="nav-link" method="post">

                    <!-- Hidden input for Material ID in case of update -->
                    <c:if test="${material != null}">
                        <input type="hidden" name="materialId" value="${material.materialId}" />
                    </c:if>

                    <!-- Material ID Field -->
                    <fieldset class="form-group">
                        <label>Material ID</label>
                        <input type="text" class="form-control" name="materialId" required="required"
                               <c:if test="${material != null}">value="${material.materialId}"</c:if>>
                    </fieldset>

                    <!-- Material Status Dropdown -->
                    <fieldset class="form-group">
                        <label>Material Status</label>
                        <select class="form-control" name="materialStatus">
                            <option value="AVAILABLE" <c:if test="${material != null && material.materialStatus == 'AVAILABLE'}">selected</c:if>>Available</option>
                            <option value="RESERVED" <c:if test="${material != null && material.materialStatus == 'RESERVED'}">selected</c:if>>Reserved</option>
                            <option value="BAD_CONDITION" <c:if test="${material != null && material.materialStatus == 'BAD_CONDITION'}">selected</c:if>>Bad Condition</option>
                        </select>
                    </fieldset>

                    <!-- Associated Court Field -->
                    <fieldset class="form-group">
                        <label>Associated Court (Optional)</label>
                        <input type="text" class="form-control" name="associatedCourt"
                               <c:if test="${material != null}">value="${material.associatedCourt}"</c:if>>
                    </fieldset>

                    <!-- Submit Button -->
                    <button type="submit" class="btn btn-success">Save</button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
