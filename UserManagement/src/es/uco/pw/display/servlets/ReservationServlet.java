package es.uco.pw.display.servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import es.uco.pw.business.dto.ReservationDTO;
import es.uco.pw.business.service.ReservationService;

/**
 * Servlet implementation for managing reservation-related operations.
 */
@WebServlet("/reservations")
public class ReservationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private ReservationService reservationService;

    /**
     * Initializes the ReservationService.
     */
    @Override
    public void init() {
        try {
            reservationService = new ReservationService();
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
     * Handles GET requests for various reservation actions.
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
                    insertReservation(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "getByDateRange":
                	getReservationsByDateRange(request, response);
                    break;
                case "updateIndividual":
                    updateIndividualReservation(request, response);
                    break;
                case "updatePackage":
                    updatePackageReservation(request, response);
                    break;
                case "remove":
                    deleteReservationAdmin(request, response);
                    break;
                case "delete":
                    deleteReservationUser(request, response);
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
     * Displays the form for creating a new reservation.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/view/reservation/reservation-form.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Inserts a new reservation into the system.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException      if an I/O error occurs
     * @throws ServletException if a servlet-specific error occurs
     */
    private void insertReservation(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String userId = request.getParameter("userId");
        String reservationType = request.getParameter("reservationType");
        int numberOfAdults = Integer.parseInt(request.getParameter("numberOfAdults"));
        int numberOfChildren = Integer.parseInt(request.getParameter("numberOfChildren"));
        String courtName = request.getParameter("courtName");
        int duration = Integer.parseInt(request.getParameter("duration"));
        LocalDate reservationDate = LocalDate.parse(request.getParameter("reservationDate"));
        boolean isSuccess = false;

        try {
            if (request.getParameter("voucherId").isEmpty() || request.getParameter("session").isEmpty()) {
                ReservationDTO newReservation = new ReservationDTO(userId, reservationType, numberOfAdults, numberOfChildren, courtName, duration, reservationDate);
                isSuccess = reservationService.makeIndividualReservation(newReservation);
            } else {
                int voucher = Integer.parseInt(request.getParameter("voucherId"));
                int session = Integer.parseInt(request.getParameter("session"));
                ReservationDTO newReservation = new ReservationDTO(userId, reservationType, numberOfAdults, numberOfChildren, courtName, duration, reservationDate, voucher, session);
                isSuccess = reservationService.makePackageReservation(newReservation);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (isSuccess) {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=success");
        } else {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=error");
        }
    }

    /**
     * Displays the form for editing an existing reservation.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws SQLException     if a database error occurs
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int reservationId = Integer.parseInt(request.getParameter("id"));
        ReservationDTO existingReservation = reservationService.getReservationById(reservationId);
        RequestDispatcher dispatcher = request.getRequestDispatcher("reservation-form.jsp");
        request.setAttribute("reservation", existingReservation);
        dispatcher.forward(request, response);
    }

    /**
     * Updates an individual reservation in the system.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws SQLException if a database error occurs
     * @throws IOException  if an I/O error occurs
     */
    private void updateIndividualReservation(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int reservationId = Integer.parseInt(request.getParameter("reservationId"));
        int numberOfAdults = Integer.parseInt(request.getParameter("numberOfAdults"));
        int numberOfChildren = Integer.parseInt(request.getParameter("numberOfChildren"));
        String courtName = request.getParameter("courtName");
        int duration = Integer.parseInt(request.getParameter("duration"));
        LocalDate reservationDate = LocalDate.parse(request.getParameter("reservationDate"));

        boolean isUpdated = reservationService.modifyIndividualReservation(reservationId, numberOfAdults, numberOfChildren, courtName, duration, reservationDate);

        if (isUpdated) {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=success");
        } else {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=error");
        }
    }

    /**
     * Updates a package reservation in the system.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws SQLException if a database error occurs
     * @throws IOException  if an I/O error occurs
     */
    private void updatePackageReservation(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int reservationId = Integer.parseInt(request.getParameter("reservationId"));
        int numberOfAdults = Integer.parseInt(request.getParameter("numberOfAdults"));
        int numberOfChildren = Integer.parseInt(request.getParameter("numberOfChildren"));
        int duration = Integer.parseInt(request.getParameter("duration"));
        LocalDate reservationDate = LocalDate.parse(request.getParameter("reservationDate"));

        boolean isUpdated = reservationService.modifyPackageReservation(reservationId, numberOfAdults, numberOfChildren, duration, reservationDate);

        if (isUpdated) {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=success");
        } else {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=error");
        }
    }

    /**
     * Deletes a reservation by an admin user.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    private void deleteReservationAdmin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int reservationId = Integer.parseInt(request.getParameter("reservationId"));
        boolean isDeleted = reservationService.deleteReservationUser(reservationId);

        if (isDeleted) {
            response.sendRedirect(request.getContextPath() + "/view/admin/admin-panel.jsp?message=success");
        } else {
            response.sendRedirect(request.getContextPath() + "/view/admin/admin-panel.jsp?message=error");
        }
    }

    /**
     * Deletes a reservation by a regular user.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    private void deleteReservationUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int reservationId = Integer.parseInt(request.getParameter("reservationId"));
        boolean isDeleted = reservationService.deleteReservationUser(reservationId);

        if (isDeleted) {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=success");
        } else {
            response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=error");
        }
    }
    /**
     * Gets reservation from start and to end date user.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    protected void getReservationsByDateRange(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");

        if (startDateStr == null || endDateStr == null || startDateStr.isEmpty() || endDateStr.isEmpty()) {
            request.setAttribute("errorMessage", "Start date and end date are required.");
            request.getRequestDispatcher("view/reservation/reservation-list.jsp").forward(request, response);
            return;
        }

        try {
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);

            // Call the ReservationService method
            List<ReservationDTO> reservations = reservationService.getReservationsByDateRange(startDate, endDate);

            // Split reservations into past and upcoming
            List<ReservationDTO> pastReservations = new ArrayList<>();
            List<ReservationDTO> upcomingReservations = new ArrayList<>();

            LocalDate today = LocalDate.now();

            for (ReservationDTO reservation : reservations) {
                if (reservation.getReservationDate().isBefore(today)) {
                    pastReservations.add(reservation);
                } else {
                    upcomingReservations.add(reservation);
                }
            }

            // Set attributes for JSP
            request.setAttribute("pastReservations", pastReservations);
            request.setAttribute("upcomingReservations", upcomingReservations);

            // Forward to JSP page
            request.getRequestDispatcher("view/reservation/reservation-search-list.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error fetching reservations: " + e.getMessage());
            request.getRequestDispatcher("view/reservation/reservation-search-list.jsp").forward(request, response);
        }
    }

}

