package ies.puesto.juegos.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

/** Contrato inicial: el cliente puede indicar el autor (riesgo que corregiremos). */
public record ResenaRequest(@NotBlank @Size(max = 40) String autor,
                            @Min(1) @Max(5) int puntuacion,
                            @Size(max = 280) String comentario) {}
