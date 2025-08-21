<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>
        <!-- Dynamic title based on whether adding or updating material -->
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
                <!-- Navigation link to Materials list -->
                <li><a href="<%=request.getContextPath()%>/materials?action=list" class="nav-link">Materials</a></li>
            </ul>
        </nav>
    </header>
    <br>

    <!-- Main Container for Form -->
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <h2>Add Material</h2>

                <!-- Material Form -->
                <form action="<%=request.getContextPath()%>/materials?action=insert" class="nav-link" method="post">
                    <!-- Hidden Input for Material ID if updating -->
                    <c:if test="${material != null}">
                        <input type="hidden" name="materialId" value="${material.materialId}" />
                    </c:if>

                    <!-- Material ID Field -->
                    <fieldset class="form-group">
                        <label>Material ID</label>
                        <input type="text" class="form-control" name="materialId" required="required"
                               <c:if test="${material != null}">value="${material.materialId}"</c:if>>
                    </fieldset>

                    <!-- Material Type Dropdown -->
                    <fieldset class="form-group">
                        <label>Material Type</label>
                        <select class="form-control" name="materialType">
                            <option value="BALL" <c:if test="${material != null && material.materialType == 'BALL'}">selected</c:if>>Ball</option>
                            <option value="BASKET" <c:if test="${material != null && material.materialType == 'BASKET'}">selected</c:if>>Basket</option>
                            <option value="CONE" <c:if test="${material != null && material.materialType == 'CONE'}">selected</c:if>>Cone</option>
                        </select>
                    </fieldset>

                    <!-- Material Usage Dropdown -->
                    <fieldset class="form-group">
                        <label>Material Usage</label>
                        <select class="form-control" name="materialUsage">
                            <option value="INDOOR" <c:if test="${material != null && material.materialUsage == 'INDOOR'}">selected</c:if>>Indoor</option>
                            <option value="OUTDOOR" <c:if test="${material != null && material.materialUsage == 'OUTDOOR'}">selected</c:if>>Outdoor</option>
                        </select>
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
                    <button type="submit" class="btn btn-success">
                        <c:if test="${material != null}">Update Material</c:if>
                        <c:if test="${material == null}">Add Material</c:if>
                    </button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>


