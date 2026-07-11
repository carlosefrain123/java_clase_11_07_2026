package org.example;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
//Paso 1: Creamos el RunWith y CucumberOptions
//version 1_boo.feature
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue= "org.example",
        tags= "@CP01_Booking"
)
public class RunnerTest {

}
