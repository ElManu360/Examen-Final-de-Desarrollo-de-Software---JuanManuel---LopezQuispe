package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferenciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {}

    public static final Target SPINNER_BENEFICIARIO =
            Target.the("Spinner de beneficiario").located(By.id(PAQUETE + "spn_beneficiario"));

    public static final Target CAMPO_MONTO =
            Target.the("campo Monto").located(By.id(PAQUETE + "inp_monto"));

    public static final Target BOTON_TRANSFERIR =
            Target.the("botón Transferir").located(By.id(PAQUETE + "btn_transferir"));

    public static final Target MENSAJE_ERROR_TRANSFERENCIA =
            Target.the("mensaje de error de transferencia").located(By.id(PAQUETE + "err_transferencia"));

    public static final Target NUMERO_OPERACION =
            Target.the("número de operación generado").located(By.id(PAQUETE + "lbl_nro_operacion"));

    public static final Target SALDO_ACTUAL =
            Target.the("saldo actual en pantalla").located(By.id(PAQUETE + "lbl_saldo"));
}