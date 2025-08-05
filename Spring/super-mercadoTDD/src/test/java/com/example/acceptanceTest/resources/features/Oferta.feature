Feature: Aplicar Ofertas

  Scenario: Aplicar descuento de Azucar cuando el azucar tiene oferta
    Given un cliente agrega los siguientes productos al carrito
      | id | nombre       | precio |
      | 1  | azucar       | 1.5    |
      | 2  | desodoarante | 3.5    |
    When calcula el precio total
    Then el precio total es "4.25"

  Scenario: Aplicar descuento
    Given un cliente agrega los siguientes productos al carrito
      | id | nombre       | precio |
      | 1  | azucar       | 1.5    |
      | 2  | desodoarante | 3.5    |
    When calcula el precio total
    Then el precio total es "4.25"

  @jose
  Scenario: Aplicar
    Given un cliente agrega los siguientes productos al carrito
      | id | nombre       | precio |
      | 1  | azucar       | 1.5    |
      | 2  | desodoarante | 3.5    |
    When calcula el precio total
    Then el precio total es "4.25"
