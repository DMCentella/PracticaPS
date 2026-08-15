package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ActivarCasilla {

    private ActivarCasilla() {
    }

    public static Task llamada(String nombre) {
        return Task.where(
                "{0} activa la casilla " + nombre,
                Click.on(ApiDemosScreen.casilla(nombre))
        );
    }
}