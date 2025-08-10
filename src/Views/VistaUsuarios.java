package Views;

import java.util.List;
import Models.Usuario;
import java.util.Scanner;

public class VistaUsuarios {

    public int MenuPrincipal() {
        int opcion;

        Scanner leer = new Scanner(System.in);

        System.out.println("Selecciona una opción");
        System.out.println("1- Solicitar todo los usuarios");
        System.out.println("2- Buscar Usuario por Id");
        System.out.println("8- Salir del sistema");
        System.out.print("Opción: ");
        opcion = leer.nextInt();

        return opcion;
    }

    public void MostrarUsuarios(List<Usuario> ListaUsuarios) {
        System.out.println("----------------- Lista de usuarios ----------------------");
        System.out.println("ID ------ Usuario --------Contraseña----------------------");

        for (Usuario usuario : ListaUsuarios) {
            System.out.println(usuario.getId() + "\t" +
                    usuario.getUsuario() + "\t" +
                    usuario.getContraseña());
            System.out.println("-------------------------------------------------------");

        }
        System.out.println();
        System.out.println("***********************************************************");
        System.out.println("***********************************************************");
    }

    public void MostrarUsuario(Usuario user) {
        System.out.println("------------------- Información del usuario -----------------");
        System.out.println("ID ------ Usuario --------Contraseña----------------------");
        System.out.println(
                user.getId() + "\t" +
                        user.getUsuario() + "\t" +
                        user.getContraseña());
        System.out.println("-------------------------------------------------------");
        System.out.println();
        System.out.println("***********************************************************");
        System.out.println("***********************************************************");

    }

    public void NullUserError() {
        System.out.println("Usuario no encontrado con esto parametros");
    }

}
