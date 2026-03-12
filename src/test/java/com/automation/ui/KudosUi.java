package com.automation.ui;

import net.serenitybdd.screenplay.targets.Target;

public class KudosUi {

    public static final Target PAGE_TITLE = Target.the("kudos page title")
            .locatedBy("//h2[contains(.,'Reconoce a un')]");

    public static final Target SUBMIT_SLIDER_TEXT = Target.the("submit slider text")
            .locatedBy("//span[contains(text(),'Desliza para enviar')]");

    public static final Target SUBMIT_SLIDER = Target.the("submit slider")
            .locatedBy("//span[contains(text(),'Desliza para enviar')]/ancestor::div[contains(@class,'rounded-full')]");
}
