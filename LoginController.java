package com.tuproyecto.controller;

import java.io.IOException;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Esta línea enlaza el "action" del formulario HTML con este archivo Java
@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Capturar los datos enviados desde el formulario (los atributos 'name' del HTML)
        String usuarioRecibido = request.getParameter("usuario");
        String passwordRecibida = request.getParameter("password");
        
        // 2. Lógica de validación
        if ("admin".equals(usuarioRecibido) && "admin".equals(passwordRecibida)) {
            // Si las credenciales son exactas, lo enviamos a la página de bienvenida
            response.sendRedirect("bienvenido.jsp");
        } else {
            // Si se equivoca, lo regresamos a la página de login
            response.sendRedirect("index.html");
        }
    }
}