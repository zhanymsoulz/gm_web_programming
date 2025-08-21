<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.*" %>
<%@ page import="es.uco.pw.data.common.DatabaseConnection" %>
<%@ page import="es.uco.pw.data.dao.AdminDAO" %>
<%@ page import="es.uco.pw.data.entities.AdminEntity" %>

<% 
    /**
     * Admin Login Processing Script
     * 
     * This JSP processes login requests for admin users by validating credentials against the database.
     * 
     * Input:
     * - username: Admin's username, passed as a form parameter.
     * - password: Admin's password, passed as a form parameter.
     * 
     * Output:
     * - On success: Redirects to the admin panel.
     * - On failure: Redirects back to the login page with an error message.
     * 
     * Exceptions:
     * - Handles database-related and unexpected exceptions, showing an appropriate error message.
     */

    // Retrieve username and password from the login form
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    try {
        // Initialize AdminDAO and validate credentials
        AdminDAO adminDAO = new AdminDAO();
        AdminEntity admin = adminDAO.getAdminByCredentials(username, password);

        if (admin != null) {
            // Redirect to the admin panel if credentials are valid
            response.sendRedirect("../view/admin/admin-panel.jsp");
        } else {
            // Redirect back to the login form with an error message if credentials are invalid
            request.setAttribute("error", "Invalid username or password");
            request.getRequestDispatcher("../view/admin/admin-login.jsp").forward(request, response);
        }

    } catch (Exception e) {
        // Log the exception and forward to the login page with a generic error message
        e.printStackTrace();
        request.setAttribute("error", "An error occurred while processing the request.");
        request.getRequestDispatcher("../view/admin/admin-login.jsp").forward(request, response);
    }
%>
