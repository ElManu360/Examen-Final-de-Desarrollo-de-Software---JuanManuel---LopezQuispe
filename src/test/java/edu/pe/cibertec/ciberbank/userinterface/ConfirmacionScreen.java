package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ConfirmacionScreen {

    private ConfirmacionScreen() {}
    public static final Target BOTON_ACEPTAR =
            Target.the("botón Aceptar del diálogo nativo").located(By.id("android:id/button1"));

    public static final Target BOTON_CANCELAR =
            Target.the("botón Cancelar del diálogo nativo").located(By.id("android:id/button2"));
}