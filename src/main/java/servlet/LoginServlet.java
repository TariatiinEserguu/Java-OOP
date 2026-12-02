package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        String password = request.getParameter("password");

        User user;
        try {
            user = userDAO.findByNameAndPassword(name, password);
        } catch (SQLException e) {
            throw new ServletException("Failed to find the user.", e);
        }

        if (user != null && "admin".equals(user.getRole())) {
            response.sendRedirect("adminMenu");
            return;
        }

        request.setAttribute("errors", List.of("The name or password is wrong."));
        request.setAttribute("name", name);
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }
}
