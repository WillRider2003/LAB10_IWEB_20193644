<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 07/11/2025
  Time: 17:52
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Nuevo Evento</title>
</head>
<body>
<h2>Registrar Nuevo Evento</h2>
<a href="EventoServlet?action=listar">Volver al Listado</a>
<hr>

<form action="EventoServlet" method="post">
    <table>
        <tr>
            <td>Título:</td>
            <td><input type="text" name="titulo" required></td>
        </tr>
        <tr>
            <td>Descripción:</td>
            <td><textarea name="descripcion" rows="3" cols="30"></textarea></td>
        </tr>
        <tr>
            <td>Fecha:</td>
            <td><input type="date" name="fecha" required></td>
        </tr>
        <tr>
            <td>Lugar:</td>
            <td><input type="text" name="lugar" required></td>
        </tr>
        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="Guardar">
            </td>
        </tr>
    </table>
</form>

</body>
</html>
