package com.tatame.connect.exception.handler;

import com.tatame.connect.exception.model.ErrorResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * Handler global de exceptions. Devolve sempre o formato padrão da API:
 * { timestamp, status, error, message, path, fields }.
 */
@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponseDto> handleResponseStatusException(
        ResponseStatusException exception,
        HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.valueOf(exception.getStatusCode().value());
        String message = resolveMessage(exception);

        log.warn(
            "Business error. status={}, path={}, message={}",
            status.value(),
            request.getRequestURI(),
            message
        );

        return ResponseEntity
            .status(status)
            .body(buildResponse(status, message, request, Map.of()));
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNoResourceFoundException(
        NoResourceFoundException exception,
        HttpServletRequest request
    ) {
        log.warn(
            "Route not found. status={}, path={}",
            HttpStatus.NOT_FOUND.value(),
            request.getRequestURI()
        );

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(buildResponse(HttpStatus.NOT_FOUND, "Rota não encontrada", request, Map.of()));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDto> handleAccessDeniedException(
        AccessDeniedException exception,
        HttpServletRequest request
    ) {
        log.warn(
            "Access denied. status={}, path={}",
            HttpStatus.FORBIDDEN.value(),
            request.getRequestURI()
        );

        return ResponseEntity
            .status(HttpStatus.FORBIDDEN)
            .body(buildResponse(HttpStatus.FORBIDDEN, "Acesso negado", request, Map.of()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleMethodArgumentNotValidException(
        MethodArgumentNotValidException exception,
        HttpServletRequest request
    ) {
        Map<String, String> fields = exception
            .getBindingResult()
            .getFieldErrors()
            .stream()
            .collect(
                Collectors.toMap(
                    FieldError::getField,
                    fieldError -> fieldError.getDefaultMessage() == null
                        ? "invalid value"
                        : fieldError.getDefaultMessage(),
                    (current, ignored) -> current
                )
            );

        log.warn(
            "Validation error. status={}, path={}, fields={}",
            HttpStatus.BAD_REQUEST.value(),
            request.getRequestURI(),
            fields
        );

        return ResponseEntity
            .badRequest()
            .body(
                buildResponse(
                    HttpStatus.BAD_REQUEST,
                    "Request validation failed",
                    request,
                    fields
                )
            );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleConstraintViolationException(
        ConstraintViolationException exception,
        HttpServletRequest request
    ) {
        log.warn(
            "Constraint violation. status={}, path={}, message={}",
            HttpStatus.BAD_REQUEST.value(),
            request.getRequestURI(),
            exception.getMessage()
        );

        return ResponseEntity
            .badRequest()
            .body(
                buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage(), request, Map.of())
            );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> handleIllegalArgumentException(
        IllegalArgumentException exception,
        HttpServletRequest request
    ) {
        log.warn(
            "Invalid request. status={}, path={}, message={}",
            HttpStatus.BAD_REQUEST.value(),
            request.getRequestURI(),
            exception.getMessage()
        );

        return ResponseEntity
            .badRequest()
            .body(
                buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage(), request, Map.of())
            );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleDataIntegrityViolationException(
        DataIntegrityViolationException exception,
        HttpServletRequest request
    ) {
        log.warn(
            "Data integrity violation. status={}, path={}",
            HttpStatus.CONFLICT.value(),
            request.getRequestURI(),
            exception
        );

        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(
                buildResponse(
                    HttpStatus.CONFLICT,
                    "Registro já existe com os dados informados",
                    request,
                    Map.of()
                )
            );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleException(
        Exception exception,
        HttpServletRequest request
    ) {
        log.error(
            "Unexpected error. status={}, path={}",
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            request.getRequestURI(),
            exception
        );

        return ResponseEntity
            .internalServerError()
            .body(
                buildResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unexpected internal error",
                    request,
                    Map.of()
                )
            );
    }

    private ErrorResponseDto buildResponse(
        HttpStatus status,
        String message,
        HttpServletRequest request,
        Map<String, String> fields
    ) {
        return ErrorResponseDto
            .builder()
            .timestamp(OffsetDateTime.now())
            .status(status.value())
            .error(status.getReasonPhrase())
            .message(message)
            .path(request.getRequestURI())
            .fields(fields)
            .build();
    }

    private String resolveMessage(ResponseStatusException exception) {
        if (exception.getReason() == null || exception.getReason().isBlank()) {
            return exception.getStatusCode().toString();
        }
        return exception.getReason();
    }
}
