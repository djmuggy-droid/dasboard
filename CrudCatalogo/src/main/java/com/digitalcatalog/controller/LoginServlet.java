package com.digitalcatalog.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email.equals("admin@gmail.com") && password.equals("1234")) {

            HttpSession session = request.getSession();

            session.setAttribute("user", "Administrador");
            session.setAttribute("rol", "ADMIN");
            session.setAttribute("email", "admin@gmail.com");

            response.sendRedirect("home.jsp");

        } else if (email.equals("estudiante@gmail.com") && password.equals("1234")) {

            HttpSession session = request.getSession();

            session.setAttribute("user", "Estudiante");
            session.setAttribute("rol", "USER");
            session.setAttribute("email", "estudiante@gmail.com");

            response.sendRedirect("home.jsp");

        } else {
            request.setAttribute("error", "Correo o contraseña incorrectos");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}