package uni1a.modelo;

public class Temporada {
    private int numero;
    private int episodios;

    public Temporada(int numero, int episodios) {
        this.numero = numero;
        this.episodios = episodios;
    }

    public int getNumero() { return numero; }
    public int getEpisodios() { return episodios; }

    @Override
    public String toString() {
        return "Temp " + numero + " (" + episodios + " eps)";
    }
}