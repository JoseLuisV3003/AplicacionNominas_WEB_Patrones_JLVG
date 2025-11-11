package com.aprendec.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.aprendec.dao.EmpleadoDAO;
import com.aprendec.model.Empleado;

/**
 * Servlet implementation class EmpleadoController
 */
@WebServlet(description = "Administra peticiones de la lista de empleados si el recurso elegido en index.jsp es empleados", urlPatterns = { "/empleados" })
public class EmpleadoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public EmpleadoController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");

        if (opcion == null) {
            opcion = "listar"; 
        }

        EmpleadoDAO empleadoDAO = new EmpleadoDAO();

        try {
            switch (opcion) {

          //Esta es la opcion para listar todos los empleados (La primera opcion en la pagina)
                case "listar": 
                    List<Empleado> listaEmpleados = empleadoDAO.obtenerEmpleados();
                    request.setAttribute("lista", listaEmpleados);
                    RequestDispatcher listarView = request.getRequestDispatcher("/mostrar.jsp");
                    listarView.forward(request, response);
                    break;
                    
                

                
                    
                 
                    
           //Esta es la tercera opción en la pagina para modificarDatoss (la tercera opcion en la pagina)  
                case "buscar":
                	
                    // Obtener los datos proporcionados para la busqueda
                    String dni = request.getParameter("dni");
                    String nombre = request.getParameter("nombre");
                    String sexo = request.getParameter("sexo");
                    String categoriaStr = request.getParameter("categoria");
                    String anyosStr = request.getParameter("anyosTrabajados");

                    // Convertimos los parametros numericos si no están vacios
                    Integer categoria = null;
                    Integer anyosTrabajados = null;

                    try {
                        if (categoriaStr != null && !categoriaStr.isEmpty()) {
                            categoria = Integer.parseInt(categoriaStr);
                        }
                        if (anyosStr != null && !anyosStr.isEmpty()) {
                            anyosTrabajados = Integer.parseInt(anyosStr);
                        }
                    } catch (NumberFormatException e) {
                        
                    }

                    // Llamamos a empleadoDAO para la busqueda
                    List<Empleado> resultadosBusqueda = empleadoDAO.buscarEmpleados(dni, nombre, sexo, categoria, anyosTrabajados);

                    // Ponemos los resultados que nos han dado en request
                    request.setAttribute("resultados", resultadosBusqueda);

                    // Enviamos los resultados al jsp correspondiente
                    RequestDispatcher rd = request.getRequestDispatcher("modificarDatos.jsp");
                    rd.forward(request, response);
                    break;

                    
                    
                 

                default:
                    // Listamos los empleados por defectos
                    List<Empleado> listaDefault = empleadoDAO.obtenerEmpleados();
                    request.setAttribute("lista", listaDefault);
                    RequestDispatcher defaultView = request.getRequestDispatcher("/views/empleado/mostrar.jsp");
                    defaultView.forward(request, response);
                    break;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Mensaje de error
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error en la base de datos");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");
        EmpleadoDAO empleadoDAO = new EmpleadoDAO();

        try {
            if ("guardar".equals(opcion)) {
                Empleado empleado = new Empleado();

                empleado.setDni(request.getParameter("dni"));
                empleado.setNombre(request.getParameter("nombre"));
                empleado.setSexo(request.getParameter("sexo"));
                empleado.setCategoria(Integer.parseInt(request.getParameter("categoria")));
                empleado.setAnyosTrabajados(Integer.parseInt(request.getParameter("anyosTrabajados")));

                empleadoDAO.guardar(empleado);
                response.sendRedirect("empleados?opcion=listar");

            } else if ("editar".equals(opcion)) {
                Empleado empleado = new Empleado();

                empleado.setDni(request.getParameter("dni"));
                empleado.setNombre(request.getParameter("nombre"));
                empleado.setSexo(request.getParameter("sexo"));
                empleado.setCategoria(Integer.parseInt(request.getParameter("categoria")));
                empleado.setAnyosTrabajados(Integer.parseInt(request.getParameter("anyosTrabajados")));

                empleadoDAO.editar(empleado);
                response.sendRedirect("empleados?opcion=listar");
            } else {
                response.sendRedirect("empleados?opcion=listar");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error en la base de datos");
        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato de número inválido");
        }
    }
}
