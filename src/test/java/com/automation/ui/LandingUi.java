package com.automation.ui;

import net.serenitybdd.screenplay.targets.Target;

public class LandingUi {

    public static final Target HERO_SLIDER_TEXT = Target.the("hero slider text")
            .locatedBy("//span[contains(text(),'Desliza para conectar')]");

    public static final Target HERO_SLIDER = Target.the("hero slider")
            .locatedBy(
                    "//span[contains(text(),'Desliza para conectar')]/ancestor::div[contains(@class,'rounded-full')]");
}
