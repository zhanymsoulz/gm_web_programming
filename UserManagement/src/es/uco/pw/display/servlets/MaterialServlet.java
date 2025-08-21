package es.uco.pw.display.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import es.uco.pw.business.dto.MaterialDTO;
import es.uco.pw.business.service.MaterialService;
import es.uco.pw.data.entities.MaterialEntity;

/**
 * Servlet implementation for managing material-related operations.
 */
@WebServlet("/materials")
public class MaterialServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private MaterialService materialService;

    /**
     * Initializes the MaterialService.
     */
    @Override
    public void init() {
        try {
            materialService = new MaterialService();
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * Handles GET requests for various material actions.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertMaterial(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateMaterial(request, response);
                    break;
                case "list":
                    listMaterials(request, response);
                    break;
                default:
                    listMaterials(request, response);
                    break;
            }
        } catch (IOException ex) {
            ex.printStackTrace();
            request.setAttribute("javax.servlet.error.exception", ex);
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }

    /**
     * Displays the form for adding a new material.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/view/material/material-form.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Inserts a new material into the system.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    private void insertMaterial(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String materialId = request.getParameter("materialId");
            String materialType = request.getParameter("materialType");
            boolean materialUsage = Boolean.parseBoolean(request.getParameter("materialUsage"));
            String materialStatus = request.getParameter("materialStatus");
            String associatedCourt = request.getParameter("associatedCourt");

            if (materialId == null || materialId.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Material ID is required.");
                return;
            }

            MaterialDTO materialDTO = new MaterialDTO(materialId, materialType, materialUsage, materialStatus, associatedCourt);
            if (materialService.registerMaterial(materialDTO)) {
                response.sendRedirect("materials?action=list&message=success");
            } else {
                response.sendRedirect("materials?action=list&message=error");
            }
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error inserting material: " + e.getMessage());
        }
    }

    /**
     * Displays the form for editing a material.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/view/material/material-edit.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Updates a material in the system.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    private void updateMaterial(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String materialId = request.getParameter("materialId");
            MaterialEntity.MaterialStatus materialStatus =
                    MaterialEntity.MaterialStatus.valueOf(request.getParameter("materialStatus"));
            String associatedCourt = request.getParameter("associatedCourt");

            if (materialId == null || materialId.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Material ID is required.");
                return;
            }

            MaterialEntity material = materialService.getMaterialById(materialId);
            if (material != null) {
                if (materialService.updateMaterial(material, materialStatus, associatedCourt)) {
                    response.sendRedirect("materials?action=list&message=success");
                } else {
                    response.sendRedirect("materials?action=list&message=error");
                }
            } else {
                response.sendRedirect("materials?action=list&message=error");
            }
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error updating material: " + e.getMessage());
        }
    }

    /**
     * Retrieves and displays the list of materials.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    private void listMaterials(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<MaterialDTO> listMaterials = materialService.listAllMaterials();
            request.setAttribute("listMaterials", listMaterials);
            RequestDispatcher dispatcher = request.getRequestDispatcher("view/material/material-list.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            request.setAttribute("javax.servlet.error.exception", e);
            request.setAttribute("errorMessage", "Error fetching materials: " + e.getMessage());
            request.getRequestDispatcher("Error.jsp").forward(request, response);
        }
    }
}

