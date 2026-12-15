package com.mycompany.baitap1.murach.email;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.mycompany.baitap1.murach.business.User;
import com.mycompany.baitap1.murach.dao.UserDB;

public class EmailListServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String url = "/index.jsp";
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        if (action.equals("join")) {
            url = "/index.jsp";
        } else if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            firstName = (firstName != null) ? firstName.trim() : "";
            lastName = (lastName != null) ? lastName.trim() : "";
            email = (email != null) ? email.trim() : "";

            User user = new User(firstName, lastName, email);
            String message;

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
                message = "Please fill out all three text boxes.";
                url = "/index.jsp";
            } else if (UserDB.emailExists(email)) {
                message = "This email address already exists. Please enter another email address.";
                url = "/index.jsp";
            } else if (UserDB.insert(user)) {
                message = "";
                url = "/thanks.jsp";
            } else {
                message = "Could not save your information to the database. Please try again.";
                url = "/index.jsp";
            }

            request.setAttribute("user", user);
            request.setAttribute("message", message);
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
