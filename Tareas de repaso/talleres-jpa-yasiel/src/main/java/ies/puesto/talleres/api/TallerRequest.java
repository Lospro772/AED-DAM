package ies.puesto.talleres.api;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TallerRequest(
        @NotBlank @Size(max = 120) String nombre,
        @NotBlank @Size(max = 60) String categoria,
        @NotNull @Min(0) @Max(1_000_000) Integer precioCentimos,
        @NotNull @Min(1) @Max(20) Integer minParticipantes,
        @NotNull @Min(1) @Max(20) Integer maxParticipantes,
        @NotNull @Min(1) @Max(600) Integer duracionMinutos) {
}
