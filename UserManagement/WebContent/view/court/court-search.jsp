<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>
        <!-- Dynamic title based on the context -->
        <c:if test="${court != null}">Update</c:if>
        <c:if test="${court == null}">Register</c:if> a Court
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
                <!-- Navigation link to Court Management -->
                <a href="<%=request.getContextPath()%>/courts?action=list" class="navbar-brand">Court Management</a>
            </div>
            <ul class="navbar-nav">
                <!-- Navigation link to Admin Panel -->
                <li><a href="<%=request.getContextPath()%>/view/user/user-panel.jsp" class="nav-link">Back to User Panel</a></li>
            </ul>
        </nav>
    </header>
    <br>

    <!-- Main Container for Court Search Form -->
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <h2>Search Court</h2>
                <!-- Search Court Form -->
                <form action="<%=request.getContextPath()%>/courts?action=search" class="nav-link" method="post">
                    <!-- Court Type Selection Dropdown -->
                    <fieldset class="form-group">
                        <label>Court Type</label>
                        <select class="form-control" name="courtType">
                            <option value="true" <c:if test="${court != null && court.courtType}">selected</c:if>>Indoor</option>
                            <option value="false" <c:if test="${court != null && !court.courtType}">selected</c:if>>Outdoor</option>
                        </select>
                    </fieldset>

                    <!-- Submit Button -->
                    <button type="submit" class="btn btn-success">Search</button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
