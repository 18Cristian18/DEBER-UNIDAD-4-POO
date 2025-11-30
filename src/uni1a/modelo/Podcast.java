package uni1a.modelo;

public class Podcast extends ContenidoAudiovisual {
    private String conductor;
    private int numeroEpisodios;

    public Podcast(String titulo, int duracion, String genero, String conductor, int numeroEpisodios) {
        super(titulo, duracion, genero);
        this.conductor = conductor;
        this.numeroEpisodios = numeroEpisodios;
    }

    public String getConductor() { return conductor; }
    public int getNumeroEpisodios() { return numeroEpisodios; }

    @Override
    public String getTipoContenido() { return "PODCAST"; }
}