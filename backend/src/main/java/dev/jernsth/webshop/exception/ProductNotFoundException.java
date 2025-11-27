package dev.jernsth.webshop.exception;

public class ProductNotFoundException extends RuntimeException {

  public ProductNotFoundException(Long id) {
    super("Could not find employee " + id);
  }
}