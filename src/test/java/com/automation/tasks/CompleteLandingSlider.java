package com.automation.tasks;

import com.automation.ui.LandingUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.interactions.Actions;

public class CompleteLandingSlider implements Task {

    public static CompleteLandingSlider interaction() {
        return Tasks.instrumented(CompleteLandingSlider.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var sliderElement = LandingUi.HERO_SLIDER.resolveFor(actor);
        int width = sliderElement.getSize().getWidth();
        Actions action = new Actions(BrowseTheWeb.as(actor).getDriver());
        action.clickAndHold(sliderElement)
                .moveByOffset(width, 0)
                .release()
                .build()
                .perform();
    }
}
