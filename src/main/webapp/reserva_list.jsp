<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 07/11/2025
  Time: 17:52
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="dto.ReservaDto" %>
<html>
<head>
    <title>Listado de Reservas</title>
</head>
<body>
<h2>Lista de Reservas</h2>
<a href="ReservaServlet?action=nuevo">Anadir Reserva</a> |
<a href="index.jsp">Volver al Inicio</a>
<hr>

<table border="1" cellpadding="5">
    <tr>
        <th>Evento</th>
        <th>Fecha</th>
        <th>Usuario</th>
        <th>Email</th>
        <th>Ticket</th>
        <th>Cantidad</th>
        <th>Acciones</th>
    </tr>

    <%
        ArrayList<ReservaDto> lista = (ArrayList<ReservaDto>) request.getAttribute("listaReservas");
        if (lista != null) {
            for (ReservaDto r : lista) {
    %>
    <tr>
        <td><%= r.getTituloEvento() %></td>
        <td><%= r.getFechaEvento() %></td>
        <td><%= r.getNombresUsuario() %> <%= r.getApellidosUsuario() %></td>
        <td><%= r.getEmailUsuario() %></td>
        <td><%= r.getNombreTicket() %></td>
        <td><%= r.getCantidad() %></td>
        <td>
            <a href="#" onclick="alert('Para eliminar necesitas el ID de la reserva')">Eliminar</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>