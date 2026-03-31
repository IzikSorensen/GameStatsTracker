package controller;

import model.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class GameServlet extends HttpServlet {

    // ===== Capability 1: Serve Dynamic Web Content =====
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // ===== Capability 4: Include Session Management =====
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("user");

            Game g = new Game();

            g.setUserId(user.getId());
            g.setGameName(request.getParameter("gameName"));
            g.setCharacterUsed(request.getParameter("character"));
            g.setLevelCompleted(Integer.parseInt(request.getParameter("level")));
            g.setScore(Integer.parseInt(request.getParameter("score")));
            g.setChoices(request.getParameter("choices"));

            GameDAO.addGame(g);

            response.sendRedirect("dashboard.jsp");

        } catch (Exception e) {
            // ===== Capability 6: Facilitate Error Handling =====
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}
