package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;

public class EscribirEnDialogo {

    private EscribirEnDialogo() {
    }

    public static Task llamada(String texto) {
        return Task.where(
                "{0} escribe " + texto + " en el dialogo",
                Enter.theValue(texto)
                        .into(ApiDemosScreen.campoDialogo())
        );
    }
}