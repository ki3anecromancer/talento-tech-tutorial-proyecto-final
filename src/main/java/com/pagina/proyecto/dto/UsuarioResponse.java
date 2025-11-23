package com.pagina.proyecto.dto;

import java.time.LocalDateTime;

public record UsuarioResponse(

    Long id,
    String nombre,
    String email,
    LocalDateTime fechaCreacion
) {

}
