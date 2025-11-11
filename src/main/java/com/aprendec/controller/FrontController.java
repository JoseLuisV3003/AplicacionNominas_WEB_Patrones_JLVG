package com.aprendec.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(description = "Front Controller", urlPatterns = { "/app" })
public class FrontController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public FrontController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        dispatchRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        dispatchRequest(request, response);
    }

    private void dispatchRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        String recurso = request.getParameter("recurso");

        if (recurso == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Ese recurso no existe");
            return;
        }

        
        switch (recurso) {
            case "empleados":
                RequestDispatcher rdEmpleado = request.getRequestDispatcher("/empleados");
                rdEmpleado.forward(request, response);
                break;

            case "nominas":
                RequestDispatcher rdNomina = request.getRequestDispatcher("/nominas");
                rdNomina.forward(request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "El recurso en el index.jsp debe ser empleados o nominas");
                break;
        }
    }
}
