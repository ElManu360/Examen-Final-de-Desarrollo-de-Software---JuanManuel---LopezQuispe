package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class TransferenciaStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} inició sesión con el usuario {string}")
    public void que_inicio_sesion_con_el_usuario(String actor, String usuario) {
        theActorCalled(actor).attemptsTo(
                IniciarSesion.con(usuario, "123456")
        );
    }

    @Cuando("transfiere {double} al beneficiario {string}")
    public void transfiere_al_beneficiario(Double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.actions.Click.on(TransferenciaScreen.SPINNER_BENEFICIARIO),
                net.serenitybdd.screenplay.actions.Click.on(net.serenitybdd.screenplay.targets.Target.the("opcion beneficiario").located(org.openqa.selenium.By.xpath("//android.widget.TextView[@text='" + beneficiario + "']"))),
                net.serenitybdd.screenplay.actions.Enter.theValue(String.valueOf(monto)).into(TransferenciaScreen.CAMPO_MONTO),
                net.serenitybdd.screenplay.actions.Click.on(TransferenciaScreen.BOTON_TRANSFERIR)
        );
    }

    @Cuando("intenta transferir {int} al beneficiario {string}")
    public void intenta_transferir_al_beneficiario(Integer monto, String beneficiario) {
        transfiere_al_beneficiario(monto.doubleValue(), beneficiario);
    }

    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConfirmacionScreen.BOTON_ACEPTAR, isClickable()).forNoMoreThan(5).seconds(),
                net.serenitybdd.screenplay.actions.Click.on(ConfirmacionScreen.BOTON_ACEPTAR)
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        theActorInTheSpotlight().should(
                seeThat("el número de operación", TextoDe.el(TransferenciaScreen.NUMERO_OPERACION), org.hamcrest.Matchers.notNullValue())
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldoEsperado) {
        theActorInTheSpotlight().should(
                seeThat("el saldo actualizado", TextoDe.el(TransferenciaScreen.SALDO_ACTUAL), is(saldoEsperado))
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberia_ver_el_mensaje_de_error(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat("el mensaje de error", TextoDe.el(TransferenciaScreen.MENSAJE_ERROR_TRANSFERENCIA), containsString(mensajeEsperado))
        );
    }
}