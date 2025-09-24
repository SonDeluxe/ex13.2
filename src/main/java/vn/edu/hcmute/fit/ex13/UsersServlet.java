package vn.edu.hcmute.fit.ex13;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/UsersServlet")
public class UsersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null || action.equals("displayUsers")) {
            List<User> users = UserDB.selectAllUsers();
            request.setAttribute("users", users);
            request.getRequestDispatcher("/index.jsp").forward(request, response);

        } else if (action.equals("display_user")) {
            String email = request.getParameter("email");
            User user = UserDB.selectUser(email);
            request.setAttribute("user", user);
            request.getRequestDispatcher("/user.jsp").forward(request, response);

        } else if (action.equals("delete_user")) {
            String email = request.getParameter("email");
            UserDB.delete(email);
            response.sendRedirect("UsersServlet?action=displayUsers");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("update_user".equals(action)) {
            String email = request.getParameter("email");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");

            User user = new User();
            user.setEmail(email);
            user.setFirstName(firstName);
            user.setLastName(lastName);

            UserDB.update(user);
            response.sendRedirect("UsersServlet?action=displayUsers");

        } else if ("add_user".equals(action)) {
            String email = request.getParameter("email");
            String firstName = request.getParameter("firstname");
            String lastName = request.getParameter("lastname");

            if (!UserDB.emailExists(email)) {
                User user = new User();
                user.setEmail(email);
                user.setFirstName(firstName);
                user.setLastName(lastName);
                UserDB.insert(user);
            }
            System.out.println("firstName = " + firstName);
            System.out.println("lastName = " + lastName);

            response.sendRedirect("UsersServlet?action=displayUsers");
        }
    }
}