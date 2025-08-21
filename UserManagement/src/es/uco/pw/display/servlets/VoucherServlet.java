package es.uco.pw.display.servlets;

import java.io.IOException;
import java.util.List;

import es.uco.pw.data.dao.VoucherDAO;
import es.uco.pw.data.entities.VoucherEntity;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation for managing voucher-related operations.
 */
@WebServlet("/vouchers")
public class VoucherServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private VoucherDAO voucherDAO;

    /**
     * Initializes the VoucherDAO.
     */
    @Override
    public void init() {
        try {
            voucherDAO = new VoucherDAO();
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
     * Handles GET requests for voucher actions such as inserting and listing vouchers.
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

        switch (action) {
            case "insert":
                insertVoucher(request, response);
                break;
            case "list":
                listVouchers(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action: " + action);
                break;
        }
    }

    /**
     * Inserts a new voucher for a given user.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    private void insertVoucher(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String userEmail = request.getParameter("userEmail");

        if (userEmail == null || userEmail.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing or invalid userEmail parameter.");
            return;
        }

        try {
            boolean isInserted = voucherDAO.insertVoucher(userEmail);

            if (isInserted) {
                response.sendRedirect(request.getContextPath() + "/vouchers?action=list&userEmail=" + userEmail);
            } else {
                response.sendRedirect(request.getContextPath() + "/view/user/user-panel.jsp?message=error");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error inserting voucher: " + e.getMessage());
        }
    }

    /**
     * Lists all vouchers associated with a given user.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    private void listVouchers(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String userEmail = request.getParameter("userEmail");

        if (userEmail == null || userEmail.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing or invalid userEmail parameter.");
            return;
        }

        try {
            List<VoucherEntity> listVouchers = voucherDAO.listVouchers(userEmail);

            request.setAttribute("listVouchers", listVouchers);
            RequestDispatcher dispatcher = request.getRequestDispatcher("view/reservation/voucher-list.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error listing vouchers: " + e.getMessage());
        }
    }
}

