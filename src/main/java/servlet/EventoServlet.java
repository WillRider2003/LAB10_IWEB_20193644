package servlet;

import bean.Evento;
import dao.EventoDao;
import dto.EventoDto;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class EventoServlet extends HttpServlet {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/lab10_eventos",
                "root",
                "");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        EventoDao dao = new EventoDao();

        try (Connection conn = getConnection()) {
            if (action == null || action.equals("listar")) {
                ArrayList<EventoDto> lista = dao.listarEventosDto(conn);
                request.setAttribute("listaEventos", lista);
                RequestDispatcher rd = request.getRequestDispatcher("evento_list.jsp");
                rd.forward(request, response);
            } else if (action.equals("nuevo")) {
                RequestDispatcher rd = request.getRequestDispatcher("evento_form.jsp");
                rd.forward(request, response);
            } else if (action.equals("eliminar")) {
                int id = Integer.parseInt(request.getParameter("id"));
                dao.eliminarEvento(conn, id);
                response.sendRedirect("EventoServlet?action=listar");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        java.sql.Date fecha = java.sql.Date.valueOf(request.getParameter("fecha"));
        java.sql.Date hoy = new java.sql.Date(System.currentTimeMillis());

        if (fecha.before(hoy)) {
            response.sendRedirect("EventoServlet?action=nuevo&error=fecha_invalida");
            return;
        }

        Evento evento = new Evento();
        evento.setTitulo(request.getParameter("titulo"));
        evento.setDescripcion(request.getParameter("descripcion"));
        evento.setLugar(request.getParameter("lugar"));
        evento.setFecha(fecha);

        try (Connection conn = getConnection()) {
            EventoDao dao = new EventoDao();
            dao.crearEvento(conn, evento);
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("EventoServlet?action=listar");
    }
}