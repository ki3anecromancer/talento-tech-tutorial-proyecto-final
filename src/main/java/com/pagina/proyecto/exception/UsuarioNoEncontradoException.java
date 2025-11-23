package com.pagina.proyecto.exception;

public class UsuarioNoEncontradoException extends RuntimeException {

  public UsuarioNoEncontradoException(String message) {
    super(message);
  }

  public UsuarioNoEncontradoException(Long id) {
    super("No se encontró un usuario con la id: " + id);
  }
}
