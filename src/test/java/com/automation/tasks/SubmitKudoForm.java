package com.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class SubmitKudoForm implements Task {

    public static SubmitKudoForm interaction() {
        return Tasks.instrumented(SubmitKudoForm.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(CompleteSubmitSlider.interaction());
    }
}
