package com.pagina.proyecto.mapper;

import com.pagina.proyecto.dto.UsuarioActualizarRequest;
import com.pagina.proyecto.dto.UsuarioCrearRequest;
import com.pagina.proyecto.dto.UsuarioResponse;
import com.pagina.proyecto.model.Usuario;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

  // DTO crear -> Usuario
  public Usuario crearToUsuario(UsuarioCrearRequest request) {

    return Usuario.builder()
        .nombre(request.nombre())
        .email(request.email())
        .fechaCreacion(LocalDateTime.now())
        .build();
  }

  // DTO actualizar + Usuario = Usuario actualizado
  public Usuario actualizarToUsuario(Usuario usuario, UsuarioActualizarRequest request) {

    usuario.setNombre(request.nombre());
    usuario.setEmail(request.email());

    return usuario;
  }

  // Usuario -> DTO response
  public UsuarioResponse toResponse(Usuario usuario) {

    return new UsuarioResponse(
        usuario.getId(),
        usuario.getNombre(),
        usuario.getEmail(),
        usuario.getFechaCreacion()
    );
  }
}
