package com.mycompany.calculadoraimc.controlador;

import com.mycompany.calculadoraimc.dao.UsuarioDAO;
import com.mycompany.calculadoraimc.modelo.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "RegistroServlet", urlPatterns = {"/RegistroServlet"})
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String usuario = request.getParameter("usuario");
        String sexo = request.getParameter("sexo");

        // Acepta "password" o "contraseña", según cómo se llame en registro.jsp
        String clave = request.getParameter("password");
        if (clave == null) {
            clave = request.getParameter("contraseña");
        }

        int edad;
        double estatura;
        try {
            edad = Integer.parseInt(request.getParameter("edad"));
            estatura = Double.parseDouble(request.getParameter("estatura"));
        } catch (NumberFormatException | NullPointerException e) {
            mostrarError(request, response, "Edad y estatura deben ser números válidos.");
            return;
        }

        if (nombre == null || nombre.trim().isEmpty()
                || usuario == null || usuario.trim().isEmpty()
                || clave == null || clave.trim().isEmpty()
                || sexo == null || sexo.trim().isEmpty()) {
            mostrarError(request, response, "Completa todos los campos.");
            return;
        }
        if (edad < 15) {
            mostrarError(request, response, "La edad mínima es 15 años.");
            return;
        }
        if (estatura < 1 || estatura > 2.5) {
            mostrarError(request, response, "La estatura debe estar entre 1 m y 2.5 m.");
            return;
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(nombre.trim());
        nuevoUsuario.setUsuario(usuario.trim());
        nuevoUsuario.setContraseña(clave);
        nuevoUsuario.setEdad(edad);
        nuevoUsuario.setSexo(sexo);
        nuevoUsuario.setEstatura(estatura);

        UsuarioDAO dao = new UsuarioDAO();

        if (dao.registrar(nuevoUsuario)) {
            response.sendRedirect(request.getContextPath() + "/LoginServlet?registro=exitoso");
        } else {
            mostrarError(request, response, "No se pudo registrar. Puede que el usuario ya exista.");
        }
    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response, String mensaje)
            throws ServletException, IOException {
        request.setAttribute("error", mensaje);
        request.getRequestDispatcher("/WEB-INF/registro.jsp").forward(request, response);
    }
}