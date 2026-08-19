package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.DesplazarseLista;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class MovimientosStepDefinitions {

    @Cuando("abre la pantalla de movimientos")
    public void abre_la_pantalla_de_movimientos() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(DashboardScreen.MENU_MOVIMIENTOS) // o el botón correspondiente en el menú
        );
    }

    @Entonces("debería ver el contador {string}")
    public void deberia_ver_el_contador(String textoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MovimientosScreen.CONTADOR_MOVIMIENTOS).text().contains(textoEsperado)
        );
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplaza_la_lista_hasta_el_final() {
        theActorInTheSpotlight().attemptsTo(
                DesplazarseLista.hastaElFinal()
        );
    }
}