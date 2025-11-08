package dao;

import bean.Evento;
import dto.EventoDto;
import java.sql.*;
import java.util.ArrayList;

public class EventoDao {

    public ArrayList<Evento> listarEventos(Connection conn) {
        ArrayList<Evento> lista = new ArrayList<>();
        String sql = "SELECT * FROM evento";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Evento e = new Evento();
                e.setIdEvento(rs.getInt("id_evento"));
                e.setTitulo(rs.getString("titulo"));
                e.setDescripcion(rs.getString("descripcion"));
                e.setFecha(rs.getDate("fecha"));
                e.setLugar(rs.getString("lugar"));
                e.setCreadoEn(rs.getTimestamp("creado_en"));
                lista.add(e);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public ArrayList<EventoDto> listarEventosDto(Connection conn) {
        ArrayList<EventoDto> lista = new ArrayList<>();
        String sql = "SELECT titulo, descripcion, fecha, lugar FROM evento";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                EventoDto dto = new EventoDto();
                dto.setTitulo(rs.getString("titulo"));
                dto.setDescripcion(rs.getString("descripcion"));
                dto.setFecha(rs.getDate("fecha").toString());
                dto.setLugar(rs.getString("lugar"));
                lista.add(dto);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public void crearEvento(Connection conn, Evento evento) {
        String sql = "INSERT INTO evento (titulo, descripcion, fecha, lugar, creado_en) VALUES (?, ?, ?, ?, NOW())";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, evento.getTitulo());
            ps.setString(2, evento.getDescripcion());
            ps.setDate(3, evento.getFecha());
            ps.setString(4, evento.getLugar());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void eliminarEvento(Connection conn, int idEvento) {
        String sql = "DELETE FROM evento WHERE id_evento = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEvento);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}