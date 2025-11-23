package com.pagina.proyecto.dto;

public record ErrorResponse(
    int status,
    String error,
    String message
) {

}
