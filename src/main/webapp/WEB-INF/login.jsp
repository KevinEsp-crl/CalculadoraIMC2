<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Iniciar sesión</title>
    </head>
    <body>
        <h1>Iniciar sesión</h1>

        <% if ("exitoso".equals(request.getParameter("registro"))) { %>
            <p style="color:green">Registro exitoso. Ya puedes iniciar sesión.</p>
        <% } %>
        <% if (request.getAttribute("error") != null) { %>
            <p style="color:red"><%= request.getAttribute("error") %></p>
        <% } %>

        <form action="${pageContext.request.contextPath}/LoginServlet" method="post">
            <label>Nombre de usuario:</label><br>
            <input type="text" name="usuario" required>
            <br><br>

            <label>Contraseña:</label><br>
            <input type="password" name="password" required>
            <br><br>

            <button type="submit">Iniciar sesión</button>
        </form>

        <br>
        <a href="${pageContext.request.contextPath}/RegistroServlet">Crear una cuenta</a>
    </body>
</html>