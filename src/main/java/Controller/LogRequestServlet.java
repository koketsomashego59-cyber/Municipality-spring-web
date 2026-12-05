package Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import Model.Data; // model
import View.Service; // data access

/**
 * @author koket
 */
@WebServlet("/LogRequestServlet")
public class LogRequestServlet extends HttpServlet {

    private static final List<String> REQUEST_TYPES =
    Arrays.asList("Property Rates", "Infrastructure", "Other");

    private final Service view = new Service();
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        if ("delete".equals(request.getParameter("action"))) {
            handleDelete(request, response);
            return;
        }

        String error = validate(request);
        if (error != null) {
            request.setAttribute("error", error);
            forward(request, response, "/logRequest.jsp");
            return;
        }

        try {
            Data m = new Data(
                    null,
                    request.getParameter("citizenFirstName").trim(),
                    request.getParameter("citizenLastName").trim(),
                    request.getParameter("requestType").trim(),
                    request.getParameter("description").trim(),
                    request.getParameter("status") != null ? request.getParameter("status").trim() : "Pending");
                    view.addResident(m);

            response.sendRedirect(request.getContextPath() + "/LogRequestServlet?saved=1");
        } catch (SQLException e) {
            request.setAttribute("error", "Database error: " + e.getMessage());
            forward(request, response, "/logRequest.jsp");
        }
    }
    
     @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if ("new".equals(request.getParameter("action"))) {
            forward(request, response, "/logRequest.jsp");
            return;
        }

        try {
            List<Data> residents = view.getAllResident();
            request.setAttribute("residents", residents);
            if ("1".equals(request.getParameter("saved"))) {
                request.setAttribute("message", "Log request saved successfully.");
            } else if ("1".equals(request.getParameter("deleted"))) {
                request.setAttribute("message", "Log request deleted successfully.");
            } else if ("0".equals(request.getParameter("deleted"))) {
                request.setAttribute("message", "That log request could not be found.");
            }
            forward(request, response, "/viewRequest.jsp");
        } catch (SQLException e) {
            throw new ServletException("Could not load log requests", e);
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            int id = Integer.parseInt(request.getParameter("id").trim());
            int rows = view.deleteResident(id);

            String result = rows > 0 ? "1" : "0";
            response.sendRedirect(request.getContextPath() + "/LogRequestServlet?deleted=" + result);
        } catch (NumberFormatException | NullPointerException e) {
            response.sendRedirect(request.getContextPath() + "/LogRequestServlet?deleted=0");
        } catch (SQLException e) {
            throw new ServletException("Could not delete log request", e);
        }
    }

    /** Returns an error message, or null if the form input is valid. */
    private String validate(HttpServletRequest request) {
        String citizenFirstName = request.getParameter("citizenFirstName");
        String citizenLastName = request.getParameter("citizenLastName");
        String requestType = request.getParameter("requestType");
        String description = request.getParameter("description");

        if (isBlank(citizenFirstName) || isBlank(citizenLastName)
                || isBlank(requestType) || isBlank(description)) {
            return "All fields are required.";
        }

        
        if (!citizenFirstName.trim().matches("^[\\p{L}][\\p{L} '\\-]*$") || citizenFirstName.trim().length() > 100) {
            return "First name may only contain letters.";
        }
        if (!citizenLastName.trim().matches("^[\\p{L}][\\p{L} '\\-]*$") || citizenLastName.trim().length() > 100) {
            return "Last name may only contain letters.";
        }
        
        if (!REQUEST_TYPES.contains(requestType.trim())) {
            return "Please choose a request type.";
        }
        if (description.trim().length() > 750) {
            return "Description must be 750 characters or fewer.";
        }
        return null;
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private void forward(HttpServletRequest request, HttpServletResponse response, String path)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher(path);
        rd.forward(request, response);
    }
}
