package com.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class NavigateToKudoList implements Task {

    public static NavigateToKudoList page() {
        return Tasks.instrumented(NavigateToKudoList.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url("http://localhost:5173/kudos/list"));
    }
}
