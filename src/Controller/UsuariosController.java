package Controller;

import Models.Usuario;
import Models.UsuarioModel;
import Views.VistaUsuarios;
import java.util.List;
import java.util.Scanner;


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
        Scanner leer = new Scanner(System.in);

        System.out.println("------------------------ Menu principal -----------------------");

         int  op = VistaUsuarios.MenuPrincipal();

        switch (op) {
            case 1:
                MostrarUsuarios();
                break;
            case 2: 
                System.out.println("Ingresa el Id del Usuario: ");
                int IdUser = leer.nextInt();
                MostrarUsuario(IdUser);
                
                break;
            case 8:
                leer.close();
                break;
            default:
                break;
        }


        

    }

    public void MostrarUsuarios(){
        List<Usuario> list = ModelUsuarios.GetAllUsuarios();
        VistaUsuarios.MostrarUsuarios(list);
        Iniciar();
        
        

    }

    public void MostrarUsuario(int id){
        Usuario userId = ModelUsuarios.GetUsuarioById(id);

        if(userId != null){
            VistaUsuarios.MostrarUsuario(userId);
        }
        else{
            VistaUsuarios.NullUserError();
        }
        Iniciar();

        

        
    }
    
    
    
}
