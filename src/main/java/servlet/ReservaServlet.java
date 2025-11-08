package servlet;

import bean.ReservaItem;
import bean.Usuario;
import bean.TicketTipo;
import bean.Evento;
import dao.ReservaItemDao;
import dao.UsuarioDao;
import dao.TicketTipoDao;
import dao.EventoDao;
import dto.ReservaDto;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class ReservaServlet extends HttpServlet {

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

        ReservaItemDao reservaDao = new ReservaItemDao();
        UsuarioDao usuarioDao = new UsuarioDao();
        TicketTipoDao ticketDao = new TicketTipoDao();
        EventoDao eventoDao = new EventoDao();

        try (Connection conn = getConnection()) {
            switch (action) {
                case "nuevo":
                    ArrayList<Usuario> usuarios = usuarioDao.listarUsuarios(conn);
                    ArrayList<TicketTipo> tickets = ticketDao.listarTickets(conn);
                    ArrayList<Evento> eventos = eventoDao.listarEventos(conn);

                    req.setAttribute("listaUsuarios", usuarios);
                    req.setAttribute("listaTickets", tickets);
                    req.setAttribute("listaEventos", eventos);
                    req.getRequestDispatcher("reserva_form.jsp").forward(req, resp);
                    break;
                case "eliminar":
                    int id = Integer.parseInt(req.getParameter("id"));
                    reservaDao.eliminarReserva(conn, id);
                    resp.sendRedirect("ReservaServlet?action=listar");
                    break;
                default:
                    ArrayList<ReservaDto> lista = reservaDao.listarReservasDto(conn);
                    req.setAttribute("listaReservas", lista);
                    req.getRequestDispatcher("reserva_list.jsp").forward(req, resp);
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

        ReservaItem r = new ReservaItem();
        r.setIdUsuario(Integer.parseInt(req.getParameter("idUsuario")));
        r.setIdTicketTipo(Integer.parseInt(req.getParameter("idTicketTipo")));
        r.setCantidad(Integer.parseInt(req.getParameter("cantidad")));

        try (Connection conn = getConnection()) {
            new ReservaItemDao().crearReserva(conn, r);
        } catch (Exception e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("ReservaServlet?action=listar");
    }
}