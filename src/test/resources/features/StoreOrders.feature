Feature: API Store - Gestion Ordenes

  @TestEjecucion
  Scenario Outline: Creacion de Order: POST /store/order
    Given defino la URL "https://petstore.swagger.io/v2/"
    When envío la solicitud POST a "/store/order" con la orden:
      | id        | <orderId>  |
      | petId     | <petId>    |
      | quantity  | <quantity> |
      | status    | <status>   |
      | complete  | <complete> |
    Then valido el codigo de respuesta sea 200
    And valido que el body tenga "id" = <orderId>
    And valido que el body tenga "petId" = <petId>
    And valido que el body tenga "quantity" = <quantity>
    And valido que el body tenga "status" = "<status>"
    And valido que el body tenga "complete" = <complete>

    Examples:
      | orderId | petId | quantity | status    | complete |
      | 101     | 1     | 2        | placed    | true     |
      | 103     | 7     | 3        | delivered | true     |

  @TestEjecucion
  Scenario Outline: Consulta de Order: GET /store/order/{orderId}
    Given defino la URL "https://petstore.swagger.io/v2/"
    And existe la orden con id "<orderId>" creada previamente
    When envio la solicitud GET a "/store/order/<orderId>"
    Then valido el codigo de respuesta sea 200
    And valido que el body tenga "id" = <orderId>
    And valido que el body tenga "status" = "<status>"
    And valido que el body tenga "complete" = <complete>

    Examples:
      | orderId | status    | complete |
      | 101     | placed    | true     |
      | 103     | delivered | true     |


