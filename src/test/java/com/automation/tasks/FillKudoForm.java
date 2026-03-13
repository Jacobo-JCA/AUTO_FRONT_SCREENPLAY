package com.automation.tasks;

import com.automation.ui.KudosUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

public class FillKudoForm implements Task {

    private final String from;
    private final String recipient;
    private final String category;
    private final String message;

    public FillKudoForm(String from, String recipient, String category, String message) {
        this.from = from;
        this.recipient = recipient;
        this.category = category;
        this.message = message;
    }

    public static FillKudoForm withData(String from, String recipient, String category, String message) {
        return Tasks.instrumented(FillKudoForm.class, from, recipient, category, message);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                SelectFromOptions.byVisibleText(from).from(KudosUi.FROM_SELECT),
                SelectFromOptions.byVisibleText(recipient).from(KudosUi.TO_SELECT),
                SelectFromOptions.byVisibleText(category).from(KudosUi.CATEGORY_SELECT),
                Enter.theValue(message).into(KudosUi.MESSAGE_FIELD));
    }
}
