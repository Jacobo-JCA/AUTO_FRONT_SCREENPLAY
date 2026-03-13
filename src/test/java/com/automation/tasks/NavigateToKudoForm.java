package com.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class NavigateToKudoForm implements Task {

    public static NavigateToKudoForm page() {
        return Tasks.instrumented(NavigateToKudoForm.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url("http://localhost:5173/kudos"));
    }
}
