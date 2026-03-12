package com.automation.tasks;

import com.automation.ui.KudosUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.interactions.Actions;

public class CompleteSubmitSlider implements Task {

    public static CompleteSubmitSlider interaction() {
        return Tasks.instrumented(CompleteSubmitSlider.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var sliderElement = KudosUi.SUBMIT_SLIDER.resolveFor(actor);
        int width = sliderElement.getSize().getWidth();
        Actions action = new Actions(BrowseTheWeb.as(actor).getDriver());
        action.clickAndHold(sliderElement)
                .moveByOffset(width, 0)
                .release()
                .perform();
    }
}
