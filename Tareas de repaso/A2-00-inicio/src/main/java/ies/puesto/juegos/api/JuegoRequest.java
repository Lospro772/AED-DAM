package ies.puesto.juegos.api;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Datos que el cliente envía para crear o cambiar un juego (JSON → Java).
 * Las anotaciones van en los componentes del record y se comprueban con @Valid en el controlador.
 */
public record JuegoRequest(
        @NotBlank @Size(max = 80) String titulo,
        // Expresión regular: empieza por mayúscula y solo lleva letras y espacios sueltos («Rol de acción»)
        @NotBlank
        @Pattern(regexp = "^[A-ZÁÉÍÓÚÑ][a-záéíóúñü]+( [a-záéíóúñü]+)*$",
                 message = "debe empezar por mayúscula y llevar solo letras y espacios sueltos")
        @Size(max = 30) String genero,
        @NotNull @PositiveOrZero @Digits(integer = 5, fraction = 2) BigDecimal precio,
        @NotBlank @Size(max = 60) String desarrolladora) {
}
