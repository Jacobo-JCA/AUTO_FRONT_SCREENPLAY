package com.automation.ui;

import net.serenitybdd.screenplay.targets.Target;

public class KudosUi {

        public static final Target PAGE_TITLE = Target.the("kudos page title")
                        .locatedBy("//h2[contains(.,'Reconoce a un')]");

        public static final Target SUBMIT_SLIDER_TEXT = Target.the("submit slider text")
                        .locatedBy("//span[contains(text(),'Desliza para enviar')]");

        public static final Target SUBMIT_SLIDER = Target.the("submit slider")
                        .locatedBy("//span[contains(text(),'Desliza para enviar')]/ancestor::div[contains(@class,'rounded-full')]");

        public static final Target FROM_SELECT = Target.the("from select")
                        .locatedBy("//select[@name='from']");

        public static final Target TO_SELECT = Target.the("to select")
                        .locatedBy("//select[@name='to']");

        public static final Target CATEGORY_SELECT = Target.the("category select")
                        .locatedBy("//select[@name='category']");

        public static final Target MESSAGE_FIELD = Target.the("message field")
                        .locatedBy("//textarea[@name='message']");

        public static final Target SUCCESS_TOAST = Target.the("success toast")
                        .locatedBy("//li[@data-sonner-toast]//div[@data-title and contains(text(),'Kudo enviado')]");

        public static final Target SUBMIT_SLIDER_BUTTON = Target.the("submit slider button")
                        .locatedBy("//div[contains(@class,'rounded-full') and contains(@class,'cursor-pointer')]//div[contains(@class,'bg-brand')]");
}
