package dao;

import bean.ReservaItem;
import dto.ReservaDto;
import java.sql.*;
import java.util.ArrayList;

public class ReservaItemDao {

    public ArrayList<ReservaItem> listarReservas(Connection conn) {
        ArrayList<ReservaItem> lista = new ArrayList<>();
        String sql = "SELECT * FROM reserva_item";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReservaItem r = new ReservaItem();
                r.setIdItem(rs.getInt("id_item"));
                r.setIdUsuario(rs.getInt("id_usuario"));
                r.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                r.setCantidad(rs.getInt("cantidad"));
                r.setAgregadoEn(rs.getTimestamp("agregado_en"));
                lista.add(r);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public ArrayList<ReservaDto> listarReservasDto(Connection conn) {
        ArrayList<ReservaDto> lista = new ArrayList<>();
        String sql = "SELECT e.titulo, e.fecha, u.nombres, u.apellidos, u.email, " +
                "tt.nombre as ticket_nombre, ri.cantidad " +
                "FROM reserva_item ri " +
                "JOIN usuario u ON ri.id_usuario = u.id_usuario " +
                "JOIN ticket_tipo tt ON ri.id_ticket_tipo = tt.id_ticket_tipo " +
                "JOIN evento e ON tt.id_evento = e.id_evento";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReservaDto dto = new ReservaDto();
                dto.setTituloEvento(rs.getString("titulo"));
                dto.setFechaEvento(rs.getDate("fecha").toString());
                dto.setNombresUsuario(rs.getString("nombres"));
                dto.setApellidosUsuario(rs.getString("apellidos"));
                dto.setEmailUsuario(rs.getString("email"));
                dto.setNombreTicket(rs.getString("ticket_nombre"));
                dto.setCantidad(rs.getInt("cantidad"));
                lista.add(dto);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public void crearReserva(Connection conn, ReservaItem reserva) {
        String sql = "INSERT INTO reserva_item (id_usuario, id_ticket_tipo, cantidad, agregado_en) VALUES (?, ?, ?, NOW())";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reserva.getIdUsuario());
            ps.setInt(2, reserva.getIdTicketTipo());
            ps.setInt(3, reserva.getCantidad());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void eliminarReserva(Connection conn, int idItem) {
        String sql = "DELETE FROM reserva_item WHERE id_item = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idItem);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}