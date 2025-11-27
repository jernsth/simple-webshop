package dev.jernsth.webshop.exception;

public class EntityNotFoundException extends RuntimeException {

  public EntityNotFoundException(Long id) {
    super("Could not find entity " + id);
  }
}