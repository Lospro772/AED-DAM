package ies.puesto.juegos.repository.fichero; 

import ies.puesto.juegos.mapper.JuegoArchivoMapper;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import ies.puesto.juegos.repository.RepositoryException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import tools.jackson.dataformat.xml.XmlMapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

/** Juegos en un fichero XML: <juegos> con un <juego> por cada juego. */
@Repository
@Profile("xml")
public class JuegoXmlRepository extends AbstractFileRepository<Juego, Long> implements IJuegoRepository {

    private final XmlMapper mapper = XmlMapper.builder()
            .defaultUseWrapper(false)
            .build();

    public JuegoXmlRepository(@Value("${repository.juegos.path}") String ruta) {
        super(Path.of(ruta), Juego::getId);
        entities = readAll();
    }

    @Override
    protected List<Juego> readAll() {
        if (Files.notExists(path)) {
            return new ArrayList<>();
        }
        try {
            if (Files.size(path) == 0) {
                return new ArrayList<>();
            }
            JuegosXml data = mapper.readValue(path.toFile(), JuegosXml.class);
            return data.getJuegos() == null
                    ? new ArrayList<>()
                    : new ArrayList<>(JuegoArchivoMapper.aDominios(data.getJuegos()));
        } catch (IOException | RuntimeException e) {
            throw new RepositoryException("Error leyendo juegos desde XML: " + path, e);
        }
    }

    @Override
    protected void writeAll(List<Juego> juegos) {
        try {
            createParentDirectories();
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(path.toFile(), new JuegosXml(JuegoArchivoMapper.aArchivos(juegos)));
        } catch (IOException | RuntimeException e) {
            throw new RepositoryException("Error escribiendo juegos en XML: " + path, e);
        }
    }

    @Override
    protected Juego assignId(Juego juego, List<Juego> actuales) {
        return juego.conId(Identificadores.siguiente(actuales));
    }

    /** Raíz del XML: igual que ProductosXml en la ruta de ficheros. */
    @JacksonXmlRootElement(localName = "juegos")
    public static class JuegosXml {
        @JacksonXmlElementWrapper(useWrapping = false)
        @JacksonXmlProperty(localName = "juego")
        private List<JuegoArchivo> juegos = new ArrayList<>();

        public JuegosXml() {
        }

        public JuegosXml(List<JuegoArchivo> juegos) {
            this.juegos = juegos;
        }

        public List<JuegoArchivo> getJuegos() {
            return juegos;
        }

        public void setJuegos(List<JuegoArchivo> juegos) {
            this.juegos = juegos;
        }
    }
}
