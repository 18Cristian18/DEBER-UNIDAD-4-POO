package uni1a;

// Importaciones de JUnit 5
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// Importaciones de utilidades de Java
import java.util.List;
import java.util.ArrayList;
import java.io.IOException;

// Importaciones de tus paquetes (Modelo y Persistencia)
import uni1a.modelo.Actor;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Documental;
import uni1a.modelo.Investigador;
import uni1a.modelo.Pelicula;
import uni1a.modelo.Podcast;
import uni1a.modelo.SerieDeTV;
import uni1a.modelo.Temporada;
import uni1a.modelo.VideoMusical;
import uni1a.persistencia.ArchivoServicio;

public class PruebasUnitarias {

    // 1. Prueba básica: Verificar que una Película guarda bien sus datos
    @Test
    void testCrearPelicula() {
        Pelicula p = new Pelicula("Matrix", 136, "Ciencia Ficción", "Warner Bros");
        
        assertEquals("Matrix", p.getTitulo());
        assertEquals(136, p.getDuracionEnMinutos());
        assertEquals("Warner Bros", p.getEstudio());
        assertEquals("PELICULA", p.getTipoContenido());
    }

    // 2. Prueba de Lógica: Verificar que se agregan temporadas a una Serie
    @Test
    void testAgregarTemporadaASerie() {
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 50, "Drama");
        // Agregamos temporadas
        serie.agregarTemporada(new Temporada(1, 7));
        serie.agregarTemporada(new Temporada(2, 13));

        List<Temporada> lista = serie.getTemporadas();

        // Verificamos que hay 2 temporadas
        assertEquals(2, lista.size());
        // Verificamos datos de la primera temporada
        assertEquals(1, lista.get(0).getNumero());
        assertEquals(7, lista.get(0).getEpisodios());
    }

    // 3. Prueba de Lógica: Verificar Documental e Investigadores
    @Test
    void testDocumentalConInvestigadores() {
        Documental doc = new Documental("Cosmos", 60, "Ciencia", "Universo");
        Investigador inv = new Investigador("Carl Sagan", "Astronomía");

        doc.agregarInvestigador(inv);

        assertFalse(doc.getInvestigadores().isEmpty(), "La lista de investigadores no debería estar vacía");
        assertEquals("Carl Sagan", doc.getInvestigadores().get(0).getNombre());
        assertEquals("DOCUMENTAL", doc.getTipoContenido());
    }

    // 4. Prueba de Polimorfismo (Principio de Sustitución de Liskov)
    @Test
    void testPolimorfismo() {
        // Una Pelicula PUEDE ser tratada como un ContenidoAudiovisual genérico
        ContenidoAudiovisual contenido = new Pelicula("Titanic", 195, "Romance", "Fox");
        
        assertNotNull(contenido);
        // Verificamos que hereda el ID (que debe ser > 0)
        assertTrue(contenido.getId() > 0); 
    }
    
    // 5. Prueba de Video Musical y Podcast (Cobertura de nuevos tipos)
    @Test
    void testOtrosContenidos() {
        VideoMusical video = new VideoMusical("Thriller", 14, "Pop", "Michael Jackson", "Thriller");
        Podcast podcast = new Podcast("TED Daily", 20, "Educación", "Elise Hu", 500);

        assertEquals("Michael Jackson", video.getArtista());
        assertEquals("Thriller", video.getAlbum());
        
        assertEquals("Elise Hu", podcast.getConductor());
        assertEquals("PODCAST", podcast.getTipoContenido());
    }

    // 6. Prueba de la clase Actor 
    @Test
    void testActor() {
        Actor actor = new Actor("Robert De Niro", 79, "Estadounidense");
        
        assertEquals("Robert De Niro", actor.getNombre());
        assertEquals(79, actor.getEdad());
        assertEquals("Estadounidense", actor.getNacionalidad());
    }

    // 7. Prueba de Persistencia (Lectura y Escritura de Archivos)
    @Test
    void testPersistencia() throws IOException {
        ArchivoServicio servicio = new ArchivoServicio();
        List<ContenidoAudiovisual> listaParaGuardar = new ArrayList<>();
        
        // Creamos un contenido de prueba
        listaParaGuardar.add(new Pelicula("Pelicula Test", 100, "Test", "Estudio Test"));
        
        // 1. Guardamos en el archivo (esto creará/sobreescribirá 'contenidos.csv')
        servicio.guardarContenidos(listaParaGuardar);
        
        // 2. Leemos del archivo
        List<ContenidoAudiovisual> listaCargada = servicio.cargarContenidos();
        
        // 3. Verificamos que lo que leímos es igual a lo que guardamos
        assertNotNull(listaCargada);
        assertFalse(listaCargada.isEmpty(), "El archivo debería tener contenido");
        assertEquals("Pelicula Test", listaCargada.get(listaCargada.size() - 1).getTitulo());
        
        System.out.println("Prueba de persistencia exitosa: Archivo creado y leído.");
    }
}