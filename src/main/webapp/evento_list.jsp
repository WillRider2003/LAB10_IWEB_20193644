<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 07/11/2025
  Time: 17:52
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="dto.EventoDto" %>
<html>
<head>
    <title>Listado de Eventos</title>
</head>
<body>
<h2>Lista de Eventos</h2>
<a href="EventoServlet?action=nuevo">Anadir Evento</a> |
<a href="index.jsp">Volver al Inicio</a>
<hr>

<table border="1" cellpadding="5">
    <tr>
        <th>Titulo</th>
        <th>Descripcion</th>
        <th>Fecha</th>
        <th>Lugar</th>
        <th>Acciones</th>
    </tr>

    <%
        ArrayList<EventoDto> lista = (ArrayList<EventoDto>) request.getAttribute("listaEventos");
        if (lista != null) {
            for (EventoDto e : lista) {
    %>
    <tr>
        <td><%= e.getTitulo() %></td>
        <td><%= e.getDescripcion() %></td>
        <td><%= e.getFecha() %></td>
        <td><%= e.getLugar() %></td>
        <td>
            <a href="#" onclick="alert('Para eliminar necesitas el ID del evento')">Eliminar</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>