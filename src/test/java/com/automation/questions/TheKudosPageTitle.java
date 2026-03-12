package com.automation.questions;

import com.automation.ui.KudosUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheKudosPageTitle implements Question<String> {

    public static TheKudosPageTitle displayed() {
        return new TheKudosPageTitle();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(KudosUi.PAGE_TITLE).answeredBy(actor);
    }
}
