package uni1a.modelo;

public class VideoMusical extends ContenidoAudiovisual {
    private String artista;
    private String album;

    public VideoMusical(String titulo, int duracion, String genero, String artista, String album) {
        super(titulo, duracion, genero);
        this.artista = artista;
        this.album = album;
    }

    public String getArtista() { return artista; }
    public String getAlbum() { return album; }

    @Override
    public String getTipoContenido() { return "VIDEOMUSICAL"; }
}