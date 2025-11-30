package uni1a.controlador;

import uni1a.modelo.*;
import uni1a.persistencia.ArchivoServicio;
import uni1a.vista.ConsolaVista;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ContenidoControlador {
    private List<ContenidoAudiovisual> contenidos;
    private ConsolaVista vista;
    private ArchivoServicio archivoServicio;

    public ContenidoControlador(ConsolaVista vista) {
        this.vista = vista;
        this.archivoServicio = new ArchivoServicio();
        this.contenidos = new ArrayList<>();
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            contenidos = archivoServicio.cargarContenidos();
        } catch (IOException e) {
            vista.mostrarMensaje("No se pudo cargar el archivo (puede que sea nuevo).");
        }
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            int opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    contenidos.add(vista.pedirDatosPelicula());
                    break;
                case 2:
                    contenidos.add(vista.pedirDatosSerie());
                    break;
                case 3:
                    contenidos.add(vista.pedirDatosDocumental());
                    break;
                case 4:
                    contenidos.add(vista.pedirDatosVideo());
                    break;
                case 5:
                    contenidos.add(vista.pedirDatosPodcast());
                    break;
                case 6:
                    vista.mostrarListaContenidos(contenidos);
                    break;
                case 7:
                    guardarDatos();
                    salir = true;
                    break;
                default:
                    vista.mostrarMensaje("Opción no válida.");
            }
            if (!salir) vista.mostrarMensaje("Operación realizada.");
        }
    }

    private void guardarDatos() {
        try {
            archivoServicio.guardarContenidos(contenidos);
            vista.mostrarMensaje("Datos guardados correctamente.");
        } catch (IOException e) {
            vista.mostrarMensaje("Error al guardar: " + e.getMessage());
        }
    }
}