package org.example.Tasks;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Delete;

import static net.serenitybdd.screenplay.Tasks.instrumented;

//versión 5
public class DeleteBooking implements Task {
    private final String idBook, token;

    public DeleteBooking() {
        this.idBook = OnStage.theActorInTheSpotlight().recall("bookingId");
        this.token = OnStage.theActorInTheSpotlight().recall("token");
    }

    public static Performable fromPage() {
        return instrumented(DeleteBooking.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Delete.from("/booking/" + idBook)
                .with(requestSpecification -> requestSpecification
                        .header("Cookie", "token=" + token)
                        .log().all()));
        SerenityRest.lastResponse().body().prettyPrint();
    }
}