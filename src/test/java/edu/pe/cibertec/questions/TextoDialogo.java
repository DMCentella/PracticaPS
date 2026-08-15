package edu.pe.cibertec.questions;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Attribute;

public class TextoDialogo implements Question<String> {

    public static TextoDialogo llamada() {
        return new TextoDialogo();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Attribute.of(ApiDemosScreen.campoDialogo())
                .named("text")
                .answeredBy(actor);
    }
}