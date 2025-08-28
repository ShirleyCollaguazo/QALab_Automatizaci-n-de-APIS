Feature: Mascota
  @TestEjecucion
  Scenario: Consultar Mascota por ID
    Given defino la URL "https://petstore.swagger.io/v2"
    When consulto la mascota de ID "1"
    And valido el codigo de respuesta sea 200

