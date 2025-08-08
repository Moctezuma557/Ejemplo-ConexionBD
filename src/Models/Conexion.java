
package Models;
import java.sql.*;

public final class Conexion {

    //Constructor privado para evitar instanciar en otras clases
    private Conexion(){

    }

    public static Connection ObtenerConexion() throws SQLException{

        String host = "localhost";
        String Usuario = "root";
        //int Puerto = 3306;
        String BaseDatos = "usuarios";
        String Contraseña = "SQLaso";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            
        } catch (Exception e) {
            System.out.println("Libreria no encontrada "+ e.getMessage());
        }

        String url = String.format("jdbc:mysql://%s/%s",host,BaseDatos);
        return DriverManager.getConnection(url, Usuario, Contraseña);
    }

}
