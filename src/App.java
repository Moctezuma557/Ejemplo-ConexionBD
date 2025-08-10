import Controller.UsuariosController;

public class App {
    public static void main(String[] args) throws Exception {
        
        UsuariosController Init = new UsuariosController();
        System.out.println("Iniciando sistema...........");
        System.out.println("---------------------- BIENVENIDO AL SISTEMA ----------------------");
        System.out.println();
        
        Init.Iniciar();
    }
}
