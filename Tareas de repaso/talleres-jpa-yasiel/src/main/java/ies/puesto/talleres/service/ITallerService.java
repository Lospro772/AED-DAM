package ies.puesto.talleres.service;

import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;

import java.util.List;
import java.util.Optional;

/**
 * Documenta las operaciones de la api que se pueden realizar sobre los talleres.
 * ITallerService
 */

public interface ITallerService {
    List<Taller> listar();

    Optional<Taller> buscarPorId(long id);

    Taller crear(DatosTaller datos);

    Optional<Taller> actualizar(long id, DatosTaller datos);

    boolean eliminar(long id);

    List<Taller> buscarPorNombre(String texto);

    List<Taller> buscarPorCategoriaYDuracion(String categoria, int maxMinutos);

    Optional<Taller> buscarMasBaratoParaGrupo(int participantes, int maxMinutos);
}
