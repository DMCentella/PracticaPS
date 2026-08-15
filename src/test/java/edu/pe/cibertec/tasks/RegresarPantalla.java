package edu.pe.cibertec.tasks;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;

public class RegresarPantalla implements Task {

    public RegresarPantalla() {
    }

    public static RegresarPantalla anterior() {
        return new RegresarPantalla();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriverFacade facade =
                (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();

        AndroidDriver driver =
                (AndroidDriver) facade.getProxiedDriver();

        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }
}