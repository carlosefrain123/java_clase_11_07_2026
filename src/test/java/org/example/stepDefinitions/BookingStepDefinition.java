package org.example.stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.example.Questions.ResponseCode;
import org.example.Tasks.*;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.CoreMatchers.equalTo;

//3. Primero creamos el Boock.feature y con el mouse creamos el create definitions
public class BookingStepDefinition {
    public static Logger LOGGER= LoggerFactory.getLogger((BookingStepDefinition.class));
    @Before
    public void setTheStage(){
        OnStage.setTheStage(new OnlineCast());
    }


    @Given("el {actor} establece el endpoint de booking")
    public void elActorEstableceElEndpointDeBooking(Actor actor) {
        // Inicializando la api
        actor.whoCan(CallAnApi.at("https://restful-booker.herokuapp.com"));
    }

    @When("el {actor} realiza una solicitud GET")
    public void elActorRealizaUnaSolicitudGET(Actor actor) {
        // Write code here that turns the phrase above into concrete actions
        actor.attemptsTo(GetAllBookings.fromEndpoint("/booking"));
    }

    @Then("el codigo de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int responseCode) {
        // Write code here that turns the phrase above into concrete actions
        theActorInTheSpotlight().should(seeThat("el codigo de respuesta",ResponseCode.getStatus(),equalTo(responseCode)));
    }
    //Agregar las comillas como literales en el regex
    //version 2
    @When("^el actor crea un booking con el \"(.*?)\" \"(.*?)\" \"(.*?)\" \"(.*?)\" \"(.*?)\" \"(.*?)\" \"(.*?)\"$")
    public void elActorCreaUnBookingConEl(String firstname, String lastname, String totalprice, String depositpaid, String checkin, String checkout, String additionalneeds) {
        theActorInTheSpotlight().attemptsTo(PostBooking.fromPage(firstname, lastname, totalprice, depositpaid, checkin, checkout, additionalneeds));
    }

    @When("^el actor actualiza un booking con los datos (.*) (.*) (.*)$")
    public void elActorActualizaUnBookingConLosDatos(String firstname, String lastname, String totalprice) {
        theActorInTheSpotlight().attemptsTo(PostToken.generateToken());
        System.out.println(PostToken.generateToken());
    }
    @Given("el actor se autentica")
    public void elActorSeAutentica() {
        theActorInTheSpotlight().attemptsTo(PostToken.generateToken());
    }

    @When("^el actor actualiza el booking con el \"(.*?)\" \"(.*?)\" \"(.*?)\"$")
    public void elActorActualizaElBookingConEl(String firstname, String lastname, String totalprice) {
        theActorInTheSpotlight().attemptsTo(PatchBooking.fromPage(firstname, lastname, totalprice));
    }

    @When("el actor elimina el booking")
    public void elActorEliminaElBooking() {
        theActorInTheSpotlight().attemptsTo(DeleteBooking.fromPage());
    }
}
