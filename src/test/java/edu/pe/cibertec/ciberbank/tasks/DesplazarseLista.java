package edu.pe.cibertec.ciberbank.tasks;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebElement;

public class DesplazarseLista implements Task {

    public static DesplazarseLista hastaElFinal() {
        return Tasks.instrumented(DesplazarseLista.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Realiza un scroll hacia abajo en el contenedor de la lista usando UIAutomator
        BrowseTheWeb.as(actor).getDriver().findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(0)).scrollToEnd(1)"
                )
        );
    }
}