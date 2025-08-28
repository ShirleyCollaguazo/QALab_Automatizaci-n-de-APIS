package com.nttdata.glue;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class MascotaStepDef {
    @Given("defino la URL {string}")
    public void definoLaURL(String arg0) {
        System.out.println("holi");
        System.out.println("la url es: " + arg0);
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
    }

    @When("consulto la mascota de ID {string}")
    public void consultoLaMascotaDeID(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
    }

    @And("valido el codigo de respuesta sea {int}")
    public void validoElCodigoDeRespuestaSea(int arg0) {
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
    }
}
