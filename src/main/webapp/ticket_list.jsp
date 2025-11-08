<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 07/11/2025
  Time: 17:52
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="dto.TicketDto" %>
<html>
<head>
    <title>Listado de Tipos de Ticket</title>
</head>
<body>
<h2>Lista de Tipos de Ticket</h2>
<a href="TicketServlet?action=nuevo">Crear Tipo de Ticket</a> |
<a href="index.jsp">Volver al Inicio</a>
<hr>

<table border="1" cellpadding="5">
    <tr>
        <th>Evento</th>
        <th>Descripcion</th>
        <th>Fecha</th>
        <th>Lugar</th>
        <th>Ticket</th>
        <th>Precio</th>
        <th>Cupo Disponible</th>
        <th>Acciones</th>
    </tr>

    <%
        ArrayList<TicketDto> lista = (ArrayList<TicketDto>) request.getAttribute("listaTickets");
        if (lista != null) {
            for (TicketDto t : lista) {
    %>
    <tr>
        <td><%= t.getTituloEvento() %></td>
        <td><%= t.getDescripcionEvento() %></td>
        <td><%= t.getFechaEvento() %></td>
        <td><%= t.getLugarEvento() %></td>
        <td><%= t.getNombreTicket() %></td>
        <td><%= t.getPrecio() %></td>
        <td><%= t.getCupoDisponible() %></td>
        <td>
            <a href="#" onclick="alert('Para eliminar necesitas el ID del ticket')">Eliminar</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>