package dao;

import bean.TicketTipo;
import dto.TicketDto;
import java.sql.*;
import java.util.ArrayList;

public class TicketTipoDao {

    public ArrayList<TicketTipo> listarTickets(Connection conn) {
        ArrayList<TicketTipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM ticket_tipo";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TicketTipo t = new TicketTipo();
                t.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                t.setIdEvento(rs.getInt("id_evento"));
                t.setNombre(rs.getString("nombre"));
                t.setPrecio(rs.getDouble("precio"));
                t.setCupoTotal(rs.getInt("cupo_total"));
                t.setCupoDisponible(rs.getInt("cupo_disponible"));
                lista.add(t);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public ArrayList<TicketDto> listarTicketsDto(Connection conn) {
        ArrayList<TicketDto> lista = new ArrayList<>();
        String sql = "SELECT e.titulo, e.descripcion, e.fecha, e.lugar, " +
                "tt.nombre, tt.precio, tt.cupo_disponible " +
                "FROM ticket_tipo tt " +
                "JOIN evento e ON tt.id_evento = e.id_evento";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TicketDto dto = new TicketDto();
                dto.setTituloEvento(rs.getString("titulo"));
                dto.setDescripcionEvento(rs.getString("descripcion"));
                dto.setFechaEvento(rs.getDate("fecha").toString());
                dto.setLugarEvento(rs.getString("lugar"));
                dto.setNombreTicket(rs.getString("nombre"));
                dto.setPrecio(rs.getDouble("precio"));
                dto.setCupoDisponible(rs.getInt("cupo_disponible"));
                lista.add(dto);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public void crearTicket(Connection conn, TicketTipo ticket) {
        String sql = "INSERT INTO ticket_tipo (id_evento, nombre, precio, cupo_total, cupo_disponible) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticket.getIdEvento());
            ps.setString(2, ticket.getNombre());
            ps.setDouble(3, ticket.getPrecio());
            ps.setInt(4, ticket.getCupoTotal());
            ps.setInt(5, ticket.getCupoDisponible());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void eliminarTicket(Connection conn, int idTicketTipo) {
        String sql = "DELETE FROM ticket_tipo WHERE id_ticket_tipo = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTicketTipo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}