package uni1a.modelo;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }

    public String getEstudio() { return estudio; }

    @Override
    public String getTipoContenido() {
        return "PELICULA";
    }
}