package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ConfirmarDialogo {

    private ConfirmarDialogo() {
    }

    public static Task llamada() {
        return Task.where(
                "{0} confirma el dialogo",
                Click.on(ApiDemosScreen.botonConfirmar())
        );
    }
}