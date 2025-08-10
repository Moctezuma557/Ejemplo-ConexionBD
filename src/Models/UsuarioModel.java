package Models;

import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class UsuarioModel {

    public List<Usuario> GetAllUsuarios() {

        List<Usuario> list = new ArrayList<>();
        try {
            Connection c = Conexion.ObtenerConexion();
            String sql = "SELECT * FROM usuario";

            Statement stm = c.createStatement();
            ResultSet Resultado = stm.executeQuery(sql);

            while (Resultado.next()) {
                Usuario user = new Usuario(
                        Resultado.getInt(1),
                        Resultado.getString(2),
                        Resultado.getString(3));

                list.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Error con la consulta: " + e.getMessage());
        }

        return list;
    }

    public Usuario GetUsuarioById(int id) {
        Usuario user1 = null;

        try {
            Connection c = Conexion.ObtenerConexion();
            PreparedStatement stms = c.prepareStatement("SELECT * FROM usuario WHERE Id = ?");
            stms.setInt(1, id);

            ResultSet rs = stms.executeQuery();

            if (rs.next()) {
                user1 = new Usuario(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3));
            }

        } catch (SQLException e) {
            System.out.println("Error al  procesar la consulta!!");
        }

        return user1;

    }

}
