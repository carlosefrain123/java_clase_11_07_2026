package org.example.Tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Patch;

import static net.serenitybdd.screenplay.Tasks.instrumented;
//versión 4
public class PatchBooking implements Task {
    private final String firstname, lastname, totalprice, idBook, token;

    public PatchBooking(String firstname, String lastname, String totalprice) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.totalprice = totalprice;
        this.idBook = OnStage.theActorInTheSpotlight().recall("bookingId");
        this.token = OnStage.theActorInTheSpotlight().recall("token");
    }

    public static Performable fromPage(String firstname, String lastname, String totalprice) {
        return instrumented(PatchBooking.class, firstname, lastname, totalprice);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Patch.to("/booking/" + idBook)
                .with(requestSpecification -> requestSpecification
                        .contentType(ContentType.JSON)
                        .header("Accept", "application/json")
                        .header("Cookie", "token=" + token)
                        .body(
                                """
                                        {
                                        "firstname": "%s",
                                        "lastname": "%s",
                                        "totalprice": %s
                                        }""".formatted(firstname, lastname, totalprice)
                        ).log().all()));
        SerenityRest.lastResponse().body().prettyPrint();

    }


}
