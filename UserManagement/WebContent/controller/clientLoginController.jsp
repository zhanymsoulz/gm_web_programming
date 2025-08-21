<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, javax.servlet.http.*" %>
<%@ page import="es.uco.pw.data.common.DatabaseConnection" %>
<%@ page import="es.uco.pw.data.dao.UserDAO" %>
<%@ page import="es.uco.pw.data.entities.UserEntity" %>

<% 
    /**
     * User Login Processing Script
     *
     * This JSP file processes login requests for users by validating their credentials against the database.
     *
     * Input:
     * - email: User's email address, passed as a form parameter.
     * - password: User's password, passed as a form parameter.
     *
     * Output:
     * - On success: Sets a session attribute for the logged-in user and redirects to the user panel.
     * - On failure: Redirects back to the login page with an error message.
     *
     * Exceptions:
     * - Handles database-related and unexpected exceptions, redirecting back to the login page.
     */
    
    // Retrieve user input from the login form
    String email = request.getParameter("email");
    String password = request.getParameter("password");

    try {
        // Initialize UserDAO to validate credentials
        UserDAO userDAO = new UserDAO();
        UserEntity user = userDAO.getClientByCredentials(email, password);

        if (user != null) {
            // Successful login: Set session attribute and redirect to the user panel
            session.setAttribute("userEmail", email);
            response.sendRedirect("../view/user/user-panel.jsp");
        } else {
            // Failed login: Redirect back to the login page with an error message
            request.setAttribute("error", "Invalid email or password.");
            request.getRequestDispatcher("../user-login.jsp").forward(request, response);
        }
    } catch (Exception e) {
        // Handle unexpected errors
        e.printStackTrace();
        response.sendRedirect("../user-login.jsp");
    }
%>
