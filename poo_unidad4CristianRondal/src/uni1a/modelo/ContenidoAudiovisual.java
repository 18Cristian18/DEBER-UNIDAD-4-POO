package uni1a.modelo;

// Principio OCP: Diseñado para extensión.
public abstract class ContenidoAudiovisual {
    private static int contadorId = 0;
    private int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.id = ++contadorId;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
    }

    // Getters y Setters (Sin lógica de impresión)
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getDuracionEnMinutos() { return duracionEnMinutos; }
    public String getGenero() { return genero; }

    // Método abstracto para definir el tipo en el CSV
    public abstract String getTipoContenido();
}