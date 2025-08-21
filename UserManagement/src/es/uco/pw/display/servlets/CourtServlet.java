package es.uco.pw.display.servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import es.uco.pw.business.dto.CourtDTO;
import es.uco.pw.business.service.CourtService;

/**
 * Servlet implementation for managing court-related operations.
 */
@WebServlet("/courts")
public class CourtServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CourtService courtService;

    /**
     * Initializes the CourtService.
     */
    @Override
    public void init() {
        try {
            courtService = new CourtService();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Delegates POST requests to the GET handler.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * Handles GET requests for various court actions.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertCourt(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateCourtStatus(request, response);
                    break;
                case "list":
                    listCourts(request, response);
                    break;
                case "search":
                    searchCourts(request, response);
                    break;
                default:
                    listCourts(request, response);
                    break;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            request.setAttribute("javax.servlet.error.exception", ex);
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }

    /**
     * Displays the form for adding a new court.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/view/court/court-form.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Inserts a new court into the system.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void insertCourt(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            String courtName = request.getParameter("courtName");
            boolean courtStatus = Boolean.parseBoolean(request.getParameter("courtStatus"));
            boolean courtType = Boolean.parseBoolean(request.getParameter("courtType"));
            String courtSize = request.getParameter("courtSize").toUpperCase();
            int maxPlayers = Integer.parseInt(request.getParameter("maxPlayers"));

            if (courtName == null || courtName.isEmpty() || courtSize == null || courtSize.isEmpty()) {
                throw new IllegalArgumentException("Court name and size cannot be null or empty");
            }

            CourtDTO newCourt = new CourtDTO(courtName, courtStatus, courtType, courtSize, maxPlayers);
            if (courtService.registerCourt(newCourt)) {
                response.sendRedirect(request.getContextPath() + "/courts?action=list&message=success");
            } else {
                response.sendRedirect(request.getContextPath() + "/courts?action=list&message=error");
            }
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", "Invalid input: " + e.getMessage());
            request.getRequestDispatcher("Error.jsp").forward(request, response);
        }
    }

    /**
     * Displays the form for editing a court's status.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/view/court/edit-court.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Updates the status of a court.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws SQLException if a database error occurs
     * @throws IOException  if an I/O error occurs
     */
    private void updateCourtStatus(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        try {
            String courtName = request.getParameter("courtName");
            boolean courtStatus = Boolean.parseBoolean(request.getParameter("courtStatus"));

            System.out.println("Received request to update court: " + courtName + " to status: " + courtStatus);

            boolean isUpdated = courtService.updateCourt(courtName, courtStatus);
            if (isUpdated) {
                System.out.println("Court status updated successfully.");
                response.sendRedirect(request.getContextPath() + "/courts?action=list&message=success");
            } else {
                System.out.println("Failed to update court status.");
                response.sendRedirect(request.getContextPath() + "/courts?action=list&message=error");
            }
        } catch (Exception e) {
            System.err.println("Exception occurred while updating court status: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/courts?action=list&message=error");
        }
    }

    /**
     * Retrieves and displays the list of courts.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws SQLException      if a database error occurs
     * @throws ServletException  if a servlet-specific error occurs
     * @throws IOException       if an I/O error occurs
     */
    private void listCourts(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<CourtDTO> listCourts = courtService.listAllCourts();
        request.setAttribute("listCourts", listCourts);
        RequestDispatcher dispatcher = request.getRequestDispatcher("view/court/court-list.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Searches for courts based on their type.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void searchCourts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean courtType = Boolean.parseBoolean(request.getParameter("courtType"));
        List<CourtDTO> listCourts = courtService.listCourts(courtType);
        request.setAttribute("listCourts", listCourts);
        RequestDispatcher dispatcher = request.getRequestDispatcher("view/court/court-list-user.jsp");
        dispatcher.forward(request, response);
    }
}
