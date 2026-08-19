package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.Keys;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PerfilStepDefinitions {

    @Cuando("pulsa el botón de cerrar sesión")
    public void pulsa_el_boton_de_cerrar_sesion() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(PerfilScreen.BOTON_CERRAR_SESION)
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberia_regresar_a_la_pantalla_de_login() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.CAMPO_USUARIO).isDisplayed()
        );
    }

    @Cuando("presiona el botón atrás del sissstema")
    public void presiona_el_boton_atras_del_sistema() {
        // Simula la tecla de retroceso nativa de Android
        theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.abilities.BrowseTheWeb.as(theActorInTheSpotlight()).getDriver().navigate().back()
        );
    }

    @Entonces("no debería reingresar al dashboard")
    public void no_deberia_reingresar_al_dashboard() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.CAMPO_USUARIO).isDisplayed()
        );
    }
}

