package uni1a.modelo;

import java.util.ArrayList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracion, String genero) {
        super(titulo, duracion, genero);
        this.temporadas = new ArrayList<>();
    }

    public void agregarTemporada(Temporada t) {
        this.temporadas.add(t);
    }

    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    @Override
    public String getTipoContenido() { return "SERIE"; }
}