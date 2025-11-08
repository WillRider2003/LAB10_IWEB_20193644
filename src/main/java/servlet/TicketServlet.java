package servlet;

import bean.TicketTipo;
import dao.TicketTipoDao;
import dao.EventoDao;
import bean.Evento;
import dto.TicketDto;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class TicketServlet extends HttpServlet {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/lab10_eventos?useSSL=false&serverTimezone=UTC",
                "root",
                "");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "listar";

        TicketTipoDao ticketDao = new TicketTipoDao();
        EventoDao eventoDao = new EventoDao();

        try (Connection conn = getConnection()) {
            switch (action) {
                case "nuevo":
                    ArrayList<Evento> eventos = eventoDao.listarEventos(conn);
                    req.setAttribute("listaEventos", eventos);
                    req.getRequestDispatcher("ticket_form.jsp").forward(req, resp);
                    break;
                case "eliminar":
                    int id = Integer.parseInt(req.getParameter("id"));
                    ticketDao.eliminarTicket(conn, id);
                    resp.sendRedirect("TicketServlet?action=listar");
                    break;
                default:
                    ArrayList<TicketDto> lista = ticketDao.listarTicketsDto(conn);
                    req.setAttribute("listaTickets", lista);
                    req.getRequestDispatcher("ticket_list.jsp").forward(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        double precio = Double.parseDouble(req.getParameter("precio"));
        int cupoTotal = Integer.parseInt(req.getParameter("cupoTotal"));
        int cupoDisponible = Integer.parseInt(req.getParameter("cupoDisponible"));

        if (precio < 0 || cupoTotal < 0 || cupoDisponible < 0 || cupoDisponible > cupoTotal) {
            resp.sendRedirect("TicketServlet?action=nuevo&error=datos_invalidos");
            return;
        }

        TicketTipo t = new TicketTipo();
        t.setIdEvento(Integer.parseInt(req.getParameter("idEvento")));
        t.setNombre(req.getParameter("nombre"));
        t.setPrecio(precio);
        t.setCupoTotal(cupoTotal);
        t.setCupoDisponible(cupoDisponible);

        try (Connection conn = getConnection()) {
            new TicketTipoDao().crearTicket(conn, t);
        } catch (Exception e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("TicketServlet?action=listar");
    }
}