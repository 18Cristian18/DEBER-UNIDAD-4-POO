package uni1a;

import uni1a.controlador.ContenidoControlador;
import uni1a.vista.ConsolaVista;

public class MainApp {
    public static void main(String[] args) {
        // Inyección de dependencias manual
        ConsolaVista vista = new ConsolaVista();
        ContenidoControlador controlador = new ContenidoControlador(vista);
        
        controlador.iniciar();
    }
}