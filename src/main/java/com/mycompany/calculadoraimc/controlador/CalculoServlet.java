package com.mycompany.calculadoraimc.controlador;

import com.mycompany.calculadoraimc.dao.MedicionDAO;
import com.mycompany.calculadoraimc.modelo.MedicionIMC;
import com.mycompany.calculadoraimc.modelo.Usuario;
import java.io.IOException;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "CalculoServlet", urlPatterns = {"/CalculoServlet"})
public class CalculoServlet extends HttpServlet {

    private Usuario obtenerUsuario(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return (session == null) ? null : (Usuario) session.getAttribute("usuario");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Sin sesión no se puede calcular
        if (obtenerUsuario(request) == null) {
            response.sendRedirect(request.getContextPath() + "/LoginServlet");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/imc.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Usuario usuario = obtenerUsuario(request);
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/LoginServlet");
            return;
        }

        double peso;
        try {
            peso = Double.parseDouble(request.getParameter("peso"));
        } catch (NumberFormatException | NullPointerException e) {
            mostrarError(request, response, "Escribe una masa corporal válida.");
            return;
        }

        // No se aceptan 0 ni negativos
        if (peso <= 0) {
            mostrarError(request, response, "La masa corporal debe ser mayor que 0.");
            return;
        }

        MedicionIMC medicion = new MedicionIMC(0, usuario.getIdUsuario(),
                usuario.getEstatura(), peso, 0, new Date());

        boolean ok = new MedicionDAO().guardar(medicion);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/CalculoServlet");
        } else {
            mostrarError(request, response, "No se pudo guardar la medición.");
        }
    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response, String mensaje)
            throws ServletException, IOException {
        request.setAttribute("error", mensaje);
        request.getRequestDispatcher("/WEB-INF/imc.jsp").forward(request, response);
    }
}