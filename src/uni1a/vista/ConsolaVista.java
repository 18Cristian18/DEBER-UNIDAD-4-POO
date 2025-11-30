package uni1a.vista;

import java.util.List;
import java.util.Scanner;
import uni1a.modelo.*;

public class ConsolaVista {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n--- GESTIÓN AUDIOVISUAL ---");
        System.out.println("1. Agregar Película");
        System.out.println("2. Agregar Serie de TV");
        System.out.println("3. Agregar Documental");
        System.out.println("4. Agregar Video Musical");
        System.out.println("5. Agregar Podcast");
        System.out.println("6. Listar Todo");
        System.out.println("7. Guardar y Salir");
        System.out.print("Seleccione una opción: ");
        return scanner.nextInt();
    }

    // Método auxiliar para no repetir código (DRY - Clean Code)
    private String pedirString(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private int pedirInt(String mensaje) {
        System.out.print(mensaje);
        int val = scanner.nextInt();
        scanner.nextLine(); // Consumir enter
        return val;
    }

    // --- Métodos de creación ---

    public Pelicula pedirDatosPelicula() {
        scanner.nextLine(); // Limpiar buffer si es necesario
        String titulo = pedirString("Título: ");
        int duracion = pedirInt("Duración (min): ");
        String genero = pedirString("Género: ");
        String estudio = pedirString("Estudio: ");
        return new Pelicula(titulo, duracion, genero, estudio);
    }

    public SerieDeTV pedirDatosSerie() {
        scanner.nextLine(); // Limpiar buffer
        String titulo = pedirString("Título Serie: ");
        int duracion = pedirInt("Duración promedio cap (min): ");
        String genero = pedirString("Género: ");
        
        // 1. Creamos la serie
        SerieDeTV serie = new SerieDeTV(titulo, duracion, genero);
        
        // 2. Agregamos la primera temporada obligatoria
        System.out.println("--- Agregar Temporada 1 ---");
        int eps = pedirInt("Cantidad de episodios: ");
        serie.agregarTemporada(new Temporada(1, eps)); 
        
        return serie;
    }

    public Documental pedirDatosDocumental() {
        scanner.nextLine(); // Limpiar buffer
        String titulo = pedirString("Título Documental: ");
        int duracion = pedirInt("Duración (min): ");
        String genero = pedirString("Género: ");
        String tema = pedirString("Tema: ");
            
        // 1. Creamos el objeto con el constructor que SÍ existe
        Documental doc = new Documental(titulo, duracion, genero, tema);
            
        // 2. Pedimos datos del investigador y lo agregamos
        System.out.println("--- Agregar Investigador Principal ---");
        String nomInv = pedirString("Nombre Investigador: ");
        String espInv = pedirString("Especialidad: ");
        doc.agregarInvestigador(new Investigador(nomInv, espInv));
            
        return doc;
        }

    public VideoMusical pedirDatosVideo() {
        scanner.nextLine();
        String titulo = pedirString("Título Canción: ");
        int duracion = pedirInt("Duración (min): ");
        String genero = pedirString("Género musical: ");
        String artista = pedirString("Artista: ");
        String album = pedirString("Álbum: ");
        return new VideoMusical(titulo, duracion, genero, artista, album);
    }

    public Podcast pedirDatosPodcast() {
        scanner.nextLine();
        String titulo = pedirString("Nombre Podcast: ");
        int duracion = pedirInt("Duración promedio (min): ");
        String genero = pedirString("Categoría: ");
        String conductor = pedirString("Conductor: ");
        int episodios = pedirInt("Número de episodios: ");
        return new Podcast(titulo, duracion, genero, conductor, episodios);
    }

    public void mostrarListaContenidos(List<ContenidoAudiovisual> lista) {
        System.out.println("\n--- LISTA DE CONTENIDOS ---");
        for (ContenidoAudiovisual c : lista) {
            // Polimorfismo: Java sabe qué objeto es, pero aquí imprimimos info básica
            System.out.printf("[%s] %s (%d min) - %s\n", 
                c.getTipoContenido(), c.getTitulo(), c.getDuracionEnMinutos(), c.getGenero());
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(">> " + mensaje);
    }
}