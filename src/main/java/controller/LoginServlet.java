package controller;

import model.*;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LoginServlet extends HttpServlet {

    // ===== Capability 1: Serve Dynamic Web Content =====
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            User user = UserDAO.login(username, password);

            if (user != null) {
                // ===== Capability 4: Include Session Management =====
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                response.sendRedirect("dashboard.jsp");
            } else {
                response.sendRedirect("error.jsp");
            }

        } catch (Exception e) {
            // ===== Capability 6: Facilitate Error Handling =====
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}

