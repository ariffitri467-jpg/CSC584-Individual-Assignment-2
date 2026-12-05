package com.csc584.profile;

import com.csc584.profile.dao.ProfileDAO;
import com.csc584.profile.model.ProfileBean;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller (MVC).
 *
 * POST  action=add     -> validate, create ProfileBean, INSERT, redirect to profile page
 * POST  action=update  -> validate, UPDATE, redirect to profile page
 * POST  action=delete  -> DELETE, redirect to list
 * GET   action=list    -> viewProfiles.jsp (with optional search / filter)   [default]
 * GET   action=view    -> profile.jsp   (one saved profile)
 * GET   action=edit    -> editProfile.jsp (pre-filled form)
 */
@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    // ---------------------------------------------------------------- POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = param(request, "action");
        if (action.isEmpty()) {
            action = "add";
        }

        try {
            switch (action) {
                case "add":
                    addProfile(request, response);
                    break;
                case "update":
                    updateProfile(request, response);
                    break;
                case "delete":
                    deleteProfile(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/ProfileServlet");
            }
        } catch (SQLException e) {
            showError(request, response, e);
        }
    }

    // ----------------------------------------------------------------- GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = param(request, "action");

        try {
            switch (action) {
                case "view":
                    viewProfile(request, response);
                    break;
                case "edit":
                    editForm(request, response);
                    break;
                default:
                    listProfiles(request, response);
            }
        } catch (SQLException e) {
            showError(request, response, e);
        }
    }

    // ------------------------------------------------------ POST handlers
    private void addProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean bean = readBean(request);
        String error = validate(bean);

        if (error == null && dao.exists(bean.getStudentID())) {
            error = "Student ID " + bean.getStudentID() + " is already registered.";
        }
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("profile", bean);       // keep what the user typed
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        dao.insert(bean);
        flash(request, "success", "Profile saved successfully.");
        // Post/Redirect/Get: refreshing the page will not insert a duplicate
        response.sendRedirect(request.getContextPath()
                + "/ProfileServlet?action=view&id=" + enc(bean.getStudentID()));
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean bean = readBean(request);
        String error = validate(bean);

        if (error == null && !dao.exists(bean.getStudentID())) {
            error = "Profile not found.";
        }
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("profile", bean);
            request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
            return;
        }

        dao.update(bean);
        flash(request, "success", "Profile updated successfully.");
        response.sendRedirect(request.getContextPath()
                + "/ProfileServlet?action=view&id=" + enc(bean.getStudentID()));
    }

    private void deleteProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        String id = param(request, "studentID");
        if (dao.delete(id)) {
            flash(request, "success", "Profile " + id + " was deleted.");
        } else {
            flash(request, "error", "Profile " + id + " could not be found.");
        }
        response.sendRedirect(request.getContextPath() + "/ProfileServlet");
    }

    // ------------------------------------------------------- GET handlers
    private void listProfiles(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        String q = param(request, "q");
        String programme = param(request, "programme");
        String hobby = param(request, "hobby");

        List<ProfileBean> profiles = dao.search(q, programme, hobby);

        request.setAttribute("profiles", profiles);
        request.setAttribute("programmes", dao.findProgrammes());
        request.setAttribute("q", q);
        request.setAttribute("selectedProgramme", programme);
        request.setAttribute("hobby", hobby);
        request.setAttribute("filtering", !q.isEmpty() || !programme.isEmpty() || !hobby.isEmpty());
        request.getRequestDispatcher("/viewProfiles.jsp").forward(request, response);
    }

    private void viewProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean bean = dao.findById(param(request, "id"));
        if (bean == null) {
            flash(request, "error", "Profile not found.");
            response.sendRedirect(request.getContextPath() + "/ProfileServlet");
            return;
        }
        request.setAttribute("profile", bean);
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean bean = dao.findById(param(request, "id"));
        if (bean == null) {
            flash(request, "error", "Profile not found.");
            response.sendRedirect(request.getContextPath() + "/ProfileServlet");
            return;
        }
        request.setAttribute("profile", bean);
        request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
    }

    // ------------------------------------------------------------ helpers
    /** Build a ProfileBean from the submitted form fields. */
    private ProfileBean readBean(HttpServletRequest request) {
        ProfileBean bean = new ProfileBean();
        bean.setStudentID(param(request, "studentID"));
        bean.setName(param(request, "name"));
        bean.setProgramme(param(request, "programme"));
        bean.setEmail(param(request, "email"));
        bean.setHobbies(param(request, "hobbies"));
        bean.setIntroduction(param(request, "introduction"));
        return bean;
    }

    /** Server-side validation; returns an error message or null when valid. */
    private String validate(ProfileBean b) {
        if (b.getStudentID().isEmpty() || b.getName().isEmpty()
                || b.getProgramme().isEmpty() || b.getEmail().isEmpty()) {
            return "Student ID, Name, Programme and Email are required.";
        }
        if (b.getStudentID().length() > 20) {
            return "Student ID must be at most 20 characters.";
        }
        if (b.getName().length() > 100 || b.getProgramme().length() > 100
                || b.getEmail().length() > 100) {
            return "Name, Programme and Email must be at most 100 characters.";
        }
        if (!b.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            return "Please enter a valid email address.";
        }
        if (b.getHobbies().length() > 255) {
            return "Hobbies must be at most 255 characters.";
        }
        if (b.getIntroduction().length() > 500) {
            return "Introduction must be at most 500 characters.";
        }
        return null;
    }

    /** Trimmed parameter value, never null. */
    private String param(HttpServletRequest request, String name) {
        String v = request.getParameter(name);
        return v == null ? "" : v.trim();
    }

    /** One-time message shown on the next page (see header.jspf). */
    private void flash(HttpServletRequest request, String type, String message) {
        request.getSession().setAttribute("flashType", type);
        request.getSession().setAttribute("flashMessage", message);
    }

    private String enc(String s) {
        try {
            return URLEncoder.encode(s, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            return s;
        }
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, SQLException e)
            throws ServletException, IOException {
        log("Database error", e);
        request.setAttribute("errorMessage", e.getMessage());
        request.getRequestDispatcher("/error.jsp").forward(request, response);
    }
}
