package Views;

import java.util.List;
import Models.Usuario;
import java.util.Scanner;

public class VistaUsuarios {


    public int MenuPrincipal(){
        int opcion;
       
        Scanner leer = new Scanner(System.in);

        
        System.out.println("Selecciona una opción");
        System.out.println("1- Solicitar todo los usuarios");
        System.out.print("Opción: ");
        opcion = leer.nextInt();

        leer.close();
        return opcion;
    }



    public void MostrarUsuarios (List<Usuario> ListaUsuarios){
        System.out.println("----------------- Lista de usuarios ----------------------");
        System.out.println("ID ------ Usuario --------Contraseña----------------------");

        for (Usuario usuario : ListaUsuarios) {
            System.out.println(usuario.getId() + "\t" + 
                               usuario.getUsuario() + "\t" + 
                               usuario.getContraseña());
            System.out.println("-------------------------------------------------------");
        }
    }


    
}
