package dao;

import bean.Usuario;
import java.sql.*;
import java.util.ArrayList;

public class UsuarioDao {

    public ArrayList<Usuario> listarUsuarios(Connection conn) {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setEmail(rs.getString("email"));
                u.setCreadoEn(rs.getTimestamp("creado_en"));
                u.setActualizadoEn(rs.getTimestamp("actualizado_en"));
                lista.add(u);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }
}
