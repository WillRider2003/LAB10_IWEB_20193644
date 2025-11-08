<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 07/11/2025
  Time: 17:53
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="bean.Usuario" %>
<%@ page import="bean.TicketTipo" %>

<html>
<head>
    <title>Nueva Reserva</title>
</head>
<body>
<h2>Registrar Nueva Reserva</h2>
<a href="ReservaServlet?action=listar">Volver al Listado</a>
<hr>

<form action="ReservaServlet" method="post">
    <table>
        <tr>
            <td>Usuario:</td>
            <td>
                <select name="idUsuario" required>
                    <option value="">Seleccione...</option>
                    <%
                        ArrayList<Usuario> usuarios = (ArrayList<Usuario>) request.getAttribute("listaUsuarios");
                        if (usuarios != null) {
                            for (Usuario u : usuarios) {
                    %>
                    <option value="<%= u.getIdUsuario() %>">
                        <%= u.getNombres() %> <%= u.getApellidos() %> (<%= u.getEmail() %>)
                    </option>
                    <%
                            }
                        }
                    %>
                </select>
            </td>
        </tr>

        <tr>
            <td>Tipo de Ticket:</td>
            <td>
                <select name="idTicketTipo" required>
                    <option value="">Seleccione...</option>
                    <%
                        ArrayList<TicketTipo> tickets = (ArrayList<TicketTipo>) request.getAttribute("listaTickets");
                        if (tickets != null) {
                            for (TicketTipo t : tickets) {
                    %>
                    <option value="<%= t.getIdTicketTipo() %>">
                        <%= t.getNombre() %> - Evento <%= t.getIdEvento() %>
                    </option>
                    <%
                            }
                        }
                    %>
                </select>
            </td>
        </tr>

        <tr>
            <td>Cantidad:</td>
            <td><input type="number" name="cantidad" min="1" required></td>
        </tr>

        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="Guardar Reserva">
            </td>
        </tr>
    </table>
</form>

</body>
</html>
