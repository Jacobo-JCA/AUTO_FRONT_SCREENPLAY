package com.automation.questions;

import com.automation.ui.KudosUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class TheKudosFormVisibility implements Question<Boolean> {

    public static TheKudosFormVisibility state() {
        return new TheKudosFormVisibility();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(KudosUi.SUBMIT_SLIDER_TEXT).answeredBy(actor);
    }
}
