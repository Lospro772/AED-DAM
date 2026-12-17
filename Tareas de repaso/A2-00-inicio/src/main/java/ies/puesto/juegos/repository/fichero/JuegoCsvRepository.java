package ies.puesto.juegos.repository.fichero; 

import ies.puesto.juegos.mapper.JuegoCsvMapper;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import ies.puesto.juegos.repository.RepositoryException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

/** Juegos en un fichero CSV con Apache Commons CSV. El CRUD lo pone AbstractFileRepository. */
@Repository
@Profile("csv")
public class JuegoCsvRepository extends AbstractFileRepository<Juego, Long> implements IJuegoRepository {

    private static final CSVFormat READ_FORMAT = CSVFormat.DEFAULT.builder()
            .setHeader(JuegoCsvMapper.CABECERA)
            .setSkipHeaderRecord(true)
            .build();

    private static final CSVFormat WRITE_FORMAT = CSVFormat.DEFAULT.builder()
            .setHeader(JuegoCsvMapper.CABECERA)
            .build();

    public JuegoCsvRepository(@Value("${repository.juegos.path}") String ruta) {
        super(Path.of(ruta), Juego::getId);
        entities = readAll();
    }

    @Override
    protected List<Juego> readAll() {
        if (Files.notExists(path)) {
            return new ArrayList<>();
        }
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8);
             CSVParser parser = READ_FORMAT.parse(reader)) {
            List<Juego> juegos = new ArrayList<>();
            for (CSVRecord registro : parser) {
                juegos.add(JuegoCsvMapper.desdeRegistro(registro));
            }
            return juegos;
        } catch (IOException | RuntimeException e) {
            throw new RepositoryException("Error leyendo juegos desde CSV: " + path, e);
        }
    }

    @Override
    protected void writeAll(List<Juego> juegos) {
        try {
            createParentDirectories();
            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8);
                 CSVPrinter printer = new CSVPrinter(writer, WRITE_FORMAT)) {
                for (Juego juego : juegos) {
                    printer.printRecord(JuegoCsvMapper.aValores(juego));
                }
            }
        } catch (IOException e) {
            throw new RepositoryException("Error escribiendo juegos en CSV: " + path, e);
        }
    }

    @Override
    protected Juego assignId(Juego juego, List<Juego> actuales) {
        return juego.conId(Identificadores.siguiente(actuales));
    }
}
