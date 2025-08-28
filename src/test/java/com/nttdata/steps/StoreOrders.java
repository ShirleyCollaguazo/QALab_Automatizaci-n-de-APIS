package com.nttdata.steps;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;

public class StoreOrders {

    private String URL_BASE;
    private Response lastResponse;

    public void setURL_BASE(String url) {
        this.URL_BASE = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public String getURL_BASE() {
        return URL_BASE;
    }

    // ---------------------------
    // Acciones (POST / GET)
    // ---------------------------
    public void crearOrden(String path, Map<String, Object> orden) {
        lastResponse = SerenityRest.given()
                .baseUri(URL_BASE)
                .contentType(ContentType.JSON)
                .body(orden)
                .when()
                .post(path);
    }

    public void consultarOrden(String path) {
        lastResponse = SerenityRest.given()
                .baseUri(URL_BASE)
                .when()
                .get(path);
    }

    /** Si la orden no existe, la crea con valores por defecto seguros */
    public void asegurarOrdenExiste(String orderId) {
        Response r = SerenityRest.given()
                .baseUri(URL_BASE)
                .when()
                .get("/store/order/{id}", orderId);

        if (r.statusCode() == 200) return;

        SerenityRest.given()
                .baseUri(URL_BASE)
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "id", Integer.parseInt(orderId),
                        "petId", 1,
                        "quantity", 1,
                        "status", "placed",
                        "complete", true
                ))
                .when()
                .post("/store/order")
                .then()
                .statusCode(200);
    }

    // ---------------------------
    // Validaciones
    // ---------------------------
    public void validarStatusCode(int esperado) {
        lastResponse.then().statusCode(esperado);
    }

    public void validarCampoEntero(String campo, int esperado) {
        lastResponse.then().body(campo, equalTo(esperado));
    }

    public void validarCampoString(String campo, String esperado) {
        lastResponse.then().body(campo, equalTo(esperado));
    }

    public void validarCampoBoolean(String campo, boolean esperado) {
        lastResponse.then().body(campo, equalTo(esperado));
    }
}
