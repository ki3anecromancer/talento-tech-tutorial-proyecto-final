package com.pagina.proyecto.service;

import com.pagina.proyecto.dto.UsuarioActualizarRequest;
import com.pagina.proyecto.dto.UsuarioCrearRequest;
import com.pagina.proyecto.dto.UsuarioResponse;
import java.util.List;

public interface UsuarioService {

  UsuarioResponse crearUsuario(UsuarioCrearRequest request);

  List<UsuarioResponse> obtenerTodosLosUsuarios();

  UsuarioResponse obtenerUsuarioPorId(Long id);

  UsuarioResponse actualizarUsuario(Long id, UsuarioActualizarRequest request);

  void eliminarUsuario(Long id);
}
