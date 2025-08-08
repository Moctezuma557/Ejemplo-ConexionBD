package Controller;

import Models.Usuario;
import Models.UsuarioModel;
import Views.VistaUsuarios;
import java.util.List;


public class UsuariosController {

    private UsuarioModel ModelUsuarios = new UsuarioModel();
    private VistaUsuarios VistaUsuarios = new VistaUsuarios();



//-------------------------- CONSTRUCTORES ------------------------------------

    public UsuariosController(){

    }

    public UsuariosController(UsuarioModel Model, VistaUsuarios Vista){
        this.ModelUsuarios = Model;
        this.VistaUsuarios = Vista;
    }

//------------------------------------------------------------------------------


    public void Iniciar(){

        System.out.println("------------ BIENVENIDO AL SISTEMA ------------------");

        int op = VistaUsuarios.MenuPrincipal();

        switch (op) {
            case 1:
                MostrarUsuarios();
                break;
        
            default:
                break;
        }

        

    }

    public void MostrarUsuarios(){

        List<Usuario> list = ModelUsuarios.GetAllUsuarios();
        VistaUsuarios.MostrarUsuarios(list);


    }
    
    
    
}
