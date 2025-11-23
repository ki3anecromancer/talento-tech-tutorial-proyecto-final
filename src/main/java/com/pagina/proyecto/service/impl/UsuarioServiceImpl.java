package com.pagina.proyecto.service.impl;

import com.pagina.proyecto.dto.UsuarioActualizarRequest;
import com.pagina.proyecto.dto.UsuarioCrearRequest;
import com.pagina.proyecto.dto.UsuarioResponse;
import com.pagina.proyecto.exception.EmailDuplicadoException;
import com.pagina.proyecto.exception.UsuarioNoEncontradoException;
import com.pagina.proyecto.mapper.UsuarioMapper;
import com.pagina.proyecto.model.Usuario;
import com.pagina.proyecto.repository.UsuarioRepository;
import com.pagina.proyecto.service.UsuarioService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UsuarioServiceImpl implements UsuarioService {

  private final UsuarioRepository usuarioRepository;
  private final UsuarioMapper usuarioMapper;

  // Crear usuario
  @Override
  public UsuarioResponse crearUsuario(UsuarioCrearRequest request) {

    if (usuarioRepository.existsByEmail(request.email())) {
      throw new EmailDuplicadoException(String.format("El email '%s' no puede ser utilizado.", request.email()));
    }

    Usuario usuario = usuarioMapper.crearToUsuario(request);

    Usuario usuarioGuardado = usuarioRepository.save(usuario);

    return usuarioMapper.toResponse(usuarioGuardado);
  }

  // Obtener todos los usuarios
  @Override
  public List<UsuarioResponse> obtenerTodosLosUsuarios() {

                                          // List<Usuario>
    List<UsuarioResponse> listaResponse = usuarioRepository.findAll().stream()
        .map(usuario -> usuarioMapper.toResponse(usuario))
        .toList();

    return listaResponse;
  }

  // Obtener usuario por id
  @Override
  public UsuarioResponse obtenerUsuarioPorId(Long id) {

    Usuario usuario = usuarioRepository.findById(id).orElseThrow(() ->
        new UsuarioNoEncontradoException(id));

    return usuarioMapper.toResponse(usuario);
  }

  // Actualizar un usuario por id
  @Override
  public UsuarioResponse actualizarUsuario(Long id, UsuarioActualizarRequest request) {

    Usuario usuario = usuarioRepository.findById(id).orElseThrow(() ->
        new UsuarioNoEncontradoException(id));

    Usuario actualizado = usuarioMapper.actualizarToUsuario(usuario, request);

    Usuario usuarioGuardado = usuarioRepository.save(actualizado);

    return usuarioMapper.toResponse(usuarioGuardado);
  }

  // Eliminar un usuario por id
  @Override
  public void eliminarUsuario(Long id) {

    Usuario usuario = usuarioRepository.findById(id).orElseThrow(() ->
        new UsuarioNoEncontradoException(id));

    usuarioRepository.delete(usuario);
  }
}
