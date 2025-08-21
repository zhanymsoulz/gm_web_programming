<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
</head>
<body>
    <center>
        <h1>Error Occurred</h1>
        <%
            Throwable exception = (Throwable) request.getAttribute("javax.servlet.error.exception");
            String errorMessage = exception != null ? exception.getMessage() : "No details available";
            String errorCause = exception != null && exception.getCause() != null ? exception.getCause().getMessage() : "Unknown";
        %>
        <h2><%= errorMessage %></h2>
        <h3>Possible Cause: <%= errorCause %></h3>
        <h4>Stack Trace:</h4>
        <pre>
            <%= exception != null ? exception.toString() : "No stack trace available" %>
        </pre>
    </center>
</body>
</html>
