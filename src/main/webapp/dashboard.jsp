<%@ page import="model.User" %>
<%
    // ===== Capability 4: Include Session Management =====
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
    }
%>
<h2>Welcome <%= user.getUsername() %></h2>
<a href="addGame.jsp">Add Game</a>
