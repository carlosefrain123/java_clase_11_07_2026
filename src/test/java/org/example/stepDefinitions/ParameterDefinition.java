package org.example.stepDefinitions;

import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

//4Creamos el ParameterType
public class ParameterDefinition {
    //version 1
    @ParameterType(".*")
    public Actor actor(String actorName) { return OnStage.theActorCalled(actorName);}
}

