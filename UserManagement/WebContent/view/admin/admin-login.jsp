<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../../include/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <!-- Bootstrap CSS for styling -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
          crossorigin="anonymous">
</head>
<body>
<div class="container col-md-4 mt-5">
    <div class="card">
        <div class="card-body">
            <h2 class="text-center">Admin Login</h2>
            <!-- Login form for admin -->
            <form action="<%=request.getContextPath()%>/controller/adminLoginController.jsp" method="post">
                <!-- Username input field -->
                <div class="form-group">
                    <label for="username">Username:</label>
                    <input type="text" id="username" name="username" class="form-control" required>
                </div>
                <!-- Password input field -->
                <div class="form-group">
                    <label for="password">Password:</label>
                    <input type="password" id="password" name="password" class="form-control" required>
                </div>
                <!-- Submit button -->
                <div class="text-center">
                    <input type="submit" value="Login" class="btn btn-primary">
                </div>
            </form>

            <!-- Display error message if authentication fails -->
            <% 
                String error = (String) request.getAttribute("error");
                if (error != null) {
            %>
                <p style="color:red;" class="text-center mt-3"><%= error %></p>
            <% } %>
        </div>
    </div>
</div>
</body>
</html>

