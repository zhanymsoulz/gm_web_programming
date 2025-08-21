package es.uco.pw.display.servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import es.uco.pw.business.dto.UserDTO;
import es.uco.pw.business.service.UserService;
import es.uco.pw.data.dao.UserDAO;
import es.uco.pw.data.entities.UserEntity;

/**
 * Servlet implementation for managing user-related operations.
 */
@WebServlet("/users")
public class UserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService;

    /**
     * Initializes the UserService.
     */
    @Override
    public void init() {
        try {
            userService = new UserService();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Delegates POST requests to the GET handler for processing.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            action = "insert"; // Default to insert on POST
        }

        doGet(request, response); // Forward to doGet for processing
    }

    /**
     * Handles GET requests for various user actions.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action"); // Read action from query parameter

        try {
            if (action == null) {
                action = "list"; // Default action
            }

            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertUser(request, response);
                    break;
                default:
                    break;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            request.setAttribute("javax.servlet.error.exception", ex);
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }

    /**
     * Displays the form for creating a new user.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("user-form.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Inserts a new user into the system.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws SQLException if a database error occurs
     * @throws IOException  if an I/O error occurs
     */
    private void insertUser(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        try {
            // Read parameters from the request
            String email = request.getParameter("email");
            String name = request.getParameter("name");
            LocalDate birthdate = LocalDate.parse(request.getParameter("birthdate"));
            String password = request.getParameter("password");

            // Create DTO and register user
            UserDTO newUser = new UserDTO(email, name, birthdate);
            if(!userService.registerUser(newUser)) {
            	response.sendRedirect("view/user/user-form.jsp");
            	return;
            };

            // Create UserEntity and save to database
            UserEntity newClient = new UserEntity(email, password);
            UserDAO userDAO = new UserDAO();
            userDAO.insertClient(newClient);

            // Redirect to login page after successful registration
            response.sendRedirect("view/user/user-login.jsp");
        } catch (Exception e) {
            System.err.println("Error in the display layer: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

