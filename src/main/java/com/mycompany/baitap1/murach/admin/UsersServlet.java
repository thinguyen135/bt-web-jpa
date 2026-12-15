package com.mycompany.baitap1.murach.admin;

import java.io.IOException;
import java.util.List;

import com.mycompany.baitap1.murach.business.User;
import com.mycompany.baitap1.murach.dao.UserDB;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UsersServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        String url = "/users.jsp";

        String action = request.getParameter("action");
        if (action == null) {
            action = "display_users";
        }

        if (action.equals("display_users")) {
            List<User> users = UserDB.selectUsers();
            request.setAttribute("users", users);
            url = "/users.jsp";
        } else if (action.equals("display_user")) {
            String email = request.getParameter("email");
            User user = (email != null) ? UserDB.selectUser(email.trim()) : null;
            if (user != null) {
                session.setAttribute("user", user);
                request.setAttribute("user", user);
                url = "/user.jsp";
            } else {
                request.setAttribute("message", "User not found.");
                request.setAttribute("users", UserDB.selectUsers());
                url = "/users.jsp";
            }
        } else if (action.equals("update_user")) {
            String email = request.getParameter("email");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");

            email = (email != null) ? email.trim() : "";
            firstName = (firstName != null) ? firstName.trim() : "";
            lastName = (lastName != null) ? lastName.trim() : "";

            User user = UserDB.selectUser(email);
            if (user == null) {
                user = (User) session.getAttribute("user");
            }

            if (user == null) {
                request.setAttribute("message", "User not found.");
                request.setAttribute("users", UserDB.selectUsers());
                url = "/users.jsp";
            } else if (firstName.isEmpty() || lastName.isEmpty()) {
                user.setFirstName(firstName);
                user.setLastName(lastName);
                request.setAttribute("user", user);
                request.setAttribute("message", "First Name and Last Name cannot be empty.");
                url = "/user.jsp";
            } else {
                user.setFirstName(firstName);
                user.setLastName(lastName);
                UserDB.update(user);
                session.removeAttribute("user");

                List<User> users = UserDB.selectUsers();
                request.setAttribute("users", users);
                url = "/users.jsp";
            }
        } else if (action.equals("delete_user")) {
            String email = request.getParameter("email");
            if (email != null && !email.trim().isEmpty()) {
                User user = UserDB.selectUser(email.trim());
                if (user != null) {
                    UserDB.delete(user);
                }
            }
            List<User> users = UserDB.selectUsers();
            request.setAttribute("users", users);
            url = "/users.jsp";
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
