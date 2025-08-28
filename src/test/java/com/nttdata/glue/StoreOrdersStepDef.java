package com.nttdata.glue;

import com.nttdata.steps.StoreOrders;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

import java.util.HashMap;
import java.util.Map;

public class StoreOrdersStepDef {
    @Steps
    StoreOrders store;

    private Object smartParse(String raw) {
        if (raw == null) return null;
        String s = raw.trim();
        if ("true".equalsIgnoreCase(s) || "false".equalsIgnoreCase(s)) {
            return Boolean.parseBoolean(s);
        }
        if (s.matches("\\d+")) { // entero positivo
            try { return Integer.parseInt(s); } catch (Exception ignored) {}
        }
        return s; // string
    }

    private Map<String, Object> toJson(DataTable table) {
        Map<String, String> raw = table.asMap(String.class, String.class);
        Map<String, Object> json = new HashMap<>();
        raw.forEach((k, v) -> json.put(k, smartParse(v)));
        return json;
    }

    @Given("defino la URL {string}")
    public void definoLaURL(String url) {
        store.setURL_BASE(url);

    }
    @And("existe la orden con id {string} creada previamente")
    public void existeLaOrdenConIdCreadaPreviamente(String orderId) {
        store.asegurarOrdenExiste(orderId);

    }

    @When("envío la solicitud POST a {string} con la orden:")
    public void envíoLaSolicitudPOSTAConLaOrden(String path, DataTable data) {
        store.crearOrden(path, toJson(data));
    }

    @When("envio la solicitud GET a {string}")
    public void envioLaSolicitudGETA(String path) {
        store.consultarOrden(path);
    }

    @Then("valido el codigo de respuesta sea {int}")
    public void validoElCodigoDeRespuestaSea(int statusCodeEsperado) {
        store.validarStatusCode(statusCodeEsperado);
    }

    @And("valido que el body tenga {string} = {int}")
    public void validoQueElBodyTengaEntero(String campo, int esperado) {
        store.validarCampoEntero(campo, esperado);
    }

    @And("valido que el body tenga {string} = {string}")
    public void validoQueElBodyTengaString(String campo, String esperado) {
        store.validarCampoString(campo, esperado);
    }

    // {word} captura true/false sin comillas
    @And("^valido que el body tenga \"([^\"]+)\" = (true|false)$")
    public void validoQueElBodyTengaBoolean(String campo, String esperado) {
        store.validarCampoBoolean(campo, Boolean.parseBoolean(esperado));
    }




}
