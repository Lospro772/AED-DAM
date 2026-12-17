package ies.puesto.juegos.error;

import ies.puesto.juegos.repository.RepositoryException;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/** Convierte las excepciones en respuestas ProblemDetail (application/problem+json). */
@RestControllerAdvice
public class ErroresRest extends ResponseEntityExceptionHandler {

    @ExceptionHandler(RecursoNoEncontradoException.class)
    ProblemDetail noEncontrado(RecursoNoEncontradoException error) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, error.getMessage());
    }

    @ExceptionHandler(ConflictoException.class)
    ProblemDetail conflicto(ConflictoException error) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, error.getMessage());
    }

    /** No se ha podido leer o escribir el fichero o la base de datos. El detalle queda en el registro del servidor. */
    @ExceptionHandler(RepositoryException.class)
    ProblemDetail almacenamiento(RepositoryException error) {
        logger.error("Fallo del almacenamiento", error);
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR,
                "No se ha podido leer o escribir el almacenamiento.");
    }

    /** Validación de @Valid: indica qué campo ha fallado y por qué. */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException error, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {
        var campos = error.getBindingResult().getFieldErrors().stream()
                .map(campo -> Map.of(
                        "campo", campo.getField(),
                        "mensaje", String.valueOf(campo.getDefaultMessage())))
                .toList();
        var problema = ProblemDetail.forStatusAndDetail(status, "Revisa los campos indicados.");
        problema.setProperty("errores", campos);
        return handleExceptionInternal(error, problema, headers, status, request);
    }
}
