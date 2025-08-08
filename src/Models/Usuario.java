package Models;
public class Usuario {


    private int id;
    private String Usuario;
    private String Contraseña;


    public Usuario(int id, String Usuario, String contraseña){
        this.id = id;
        this.Usuario = Usuario;
        this.Contraseña = contraseña;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getUsuario() {
        return Usuario;
    }


    public void setUsuario(String usuario) {
        Usuario = usuario;
    }


    public String getContraseña() {
        return Contraseña;
    }


    public void setContraseña(String contraseña) {
        Contraseña = contraseña;
    }


    
}
