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
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

/** Juegos en un fichero JSON con Jackson 3. En el fichero se guardan JuegoArchivo, no Juego. */
@Repository
@Profile("json")
public class JuegoJsonRepository extends AbstractFileRepository<Juego, Long> implements IJuegoRepository {

    private final JsonMapper mapper = JsonMapper.builder()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .build();

    public JuegoJsonRepository(@Value("${repository.juegos.path}") String ruta) {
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
            List<JuegoArchivo> archivos = mapper.readValue(path.toFile(), new TypeReference<List<JuegoArchivo>>() { });
            return new ArrayList<>(JuegoArchivoMapper.aDominios(archivos));
        } catch (IOException | RuntimeException e) {
            throw new RepositoryException("Error leyendo juegos desde JSON: " + path, e);
        }
    }

    @Override
    protected void writeAll(List<Juego> juegos) {
        try {
            createParentDirectories();
            mapper.writeValue(path.toFile(), JuegoArchivoMapper.aArchivos(juegos));
        } catch (IOException | RuntimeException e) {
            throw new RepositoryException("Error escribiendo juegos en JSON: " + path, e);
        }
    }

    @Override
    protected Juego assignId(Juego juego, List<Juego> actuales) {
        return juego.conId(Identificadores.siguiente(actuales));
    }
}
