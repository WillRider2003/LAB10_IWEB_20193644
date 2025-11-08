<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 07/11/2025
  Time: 17:53
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="bean.Evento" %>

<html>
<head>
    <title>Nuevo Tipo de Ticket</title>
</head>
<body>
<h2>Crear Nuevo Tipo de Ticket</h2>
<a href="TicketServlet?action=listar">Volver al Listado</a>
<hr>

<form action="TicketServlet" method="post">
    <table>
        <tr>
            <td>Evento:</td>
            <td>
                <select name="idEvento" required>
                    <option value="">Seleccione...</option>
                    <%
                        ArrayList<Evento> eventos = (ArrayList<Evento>) request.getAttribute("listaEventos");
                        if (eventos != null) {
                            for (Evento e : eventos) {
                    %>
                    <option value="<%= e.getIdEvento() %>"><%= e.getTitulo() %></option>
                    <%
                            }
                        }
                    %>
                </select>
            </td>
        </tr>
        <tr>
            <td>Nombre del Ticket:</td>
            <td><input type="text" name="nombre" required></td>
        </tr>
        <tr>
            <td>Precio:</td>
            <td><input type="number" step="0.01" name="precio" min="0" required></td>
        </tr>
        <tr>
            <td>Cupo Total:</td>
            <td><input type="number" name="cupoTotal" min="0" required></td>
        </tr>
        <tr>
            <td>Cupo Disponible:</td>
            <td><input type="number" name="cupoDisponible" min="0" required></td>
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
