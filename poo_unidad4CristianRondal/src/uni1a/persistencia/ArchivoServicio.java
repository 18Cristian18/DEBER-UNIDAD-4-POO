package uni1a.persistencia;

import uni1a.modelo.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoServicio {
    private final String RUTA_ARCHIVO = "contenidos.csv";

    public void guardarContenidos(List<ContenidoAudiovisual> contenidos) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RUTA_ARCHIVO))) {
            for (ContenidoAudiovisual c : contenidos) {
                writer.write(convertirAStringCSV(c));
                writer.newLine();
            }
        }
    }

    public List<ContenidoAudiovisual> cargarContenidos() throws IOException {
        List<ContenidoAudiovisual> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);
        if (!archivo.exists()) return lista;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                ContenidoAudiovisual c = convertirDesdeCSV(linea);
                if (c != null) lista.add(c);
            }
        }
        return lista;
    }

    // --- ESCRITURA (OBJETO -> CSV) ---
    private String convertirAStringCSV(ContenidoAudiovisual c) {
        StringBuilder sb = new StringBuilder();
        
        // Parte común: TIPO,TITULO,DURACION,GENERO
        sb.append(c.getTipoContenido()).append(",")
          .append(c.getTitulo()).append(",")
          .append(c.getDuracionEnMinutos()).append(",")
          .append(c.getGenero());

        // Parte específica
        if (c instanceof Pelicula) {
            sb.append(",").append(((Pelicula) c).getEstudio());
        } 
        else if (c instanceof SerieDeTV) {
            sb.append(",");
            List<Temporada> temps = ((SerieDeTV) c).getTemporadas();
            for (int i = 0; i < temps.size(); i++) {
                Temporada t = temps.get(i);
                // Formato: Num-Eps (separados por ;)
                sb.append(t.getNumero()).append("-").append(t.getEpisodios());
                if (i < temps.size() - 1) sb.append(";");
            }
        } 
        else if (c instanceof Documental) {
            Documental doc = (Documental) c;
            sb.append(",").append(doc.getTema()).append(",");
            List<Investigador> invs = doc.getInvestigadores();
            for (int i = 0; i < invs.size(); i++) {
                Investigador inv = invs.get(i);
                // Formato: Nombre-Espec (separados por ;)
                sb.append(inv.getNombre()).append("-").append(inv.getEspecialidad());
                if (i < invs.size() - 1) sb.append(";");
            }
        } 
        else if (c instanceof VideoMusical) {
            VideoMusical vm = (VideoMusical) c;
            sb.append(",").append(vm.getArtista())
              .append(",").append(vm.getAlbum());
        } 
        else if (c instanceof Podcast) {
            Podcast pod = (Podcast) c;
            sb.append(",").append(pod.getConductor())
              .append(",").append(pod.getNumeroEpisodios());
        }

        return sb.toString();
    }

    // --- LECTURA (CSV -> OBJETO) ---
    private ContenidoAudiovisual convertirDesdeCSV(String linea) {
        String[] partes = linea.split(",");
        if (partes.length < 4) return null; // Validación básica

        String tipo = partes[0];
        String titulo = partes[1];
        int duracion = Integer.parseInt(partes[2]);
        String genero = partes[3];

        switch (tipo) {
            case "PELICULA":
                if (partes.length > 4) 
                    return new Pelicula(titulo, duracion, genero, partes[4]);
                break;
            
            case "SERIE":
                SerieDeTV serie = new SerieDeTV(titulo, duracion, genero);
                if (partes.length > 4 && !partes[4].isEmpty()) {
                    String[] tempsStr = partes[4].split(";");
                    for (String tStr : tempsStr) {
                        try {
                            String[] datosT = tStr.split("-");
                            serie.agregarTemporada(new Temporada(Integer.parseInt(datosT[0]), Integer.parseInt(datosT[1])));
                        } catch (Exception e) { /* Ignorar temp corrupta */ }
                    }
                }
                return serie;

            case "DOCUMENTAL":
                if (partes.length > 4) {
                    String tema = partes[4];
                    Documental doc = new Documental(titulo, duracion, genero, tema);
                    if (partes.length > 5 && !partes[5].isEmpty()) {
                        String[] invsStr = partes[5].split(";");
                        for (String iStr : invsStr) {
                            try {
                                String[] datosI = iStr.split("-");
                                doc.agregarInvestigador(new Investigador(datosI[0], datosI[1]));
                            } catch (Exception e) { /* Ignorar inv corrupto */ }
                        }
                    }
                    return doc;
                }
                break;

            case "VIDEOMUSICAL":
                if (partes.length > 5) {
                    // partes[4] = Artista, partes[5] = Album
                    return new VideoMusical(titulo, duracion, genero, partes[4], partes[5]);
                }
                break;

            case "PODCAST":
                if (partes.length > 5) {
                    // partes[4] = Conductor, partes[5] = NumEpisodios
                    return new Podcast(titulo, duracion, genero, partes[4], Integer.parseInt(partes[5]));
                }
                break;
        }
        return null;
    }
}