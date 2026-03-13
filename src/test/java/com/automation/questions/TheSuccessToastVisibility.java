package com.automation.questions;

import com.automation.ui.KudosUi;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class TheSuccessToastVisibility implements Question<Boolean> {

    public static TheSuccessToastVisibility displayed() {
        return new TheSuccessToastVisibility();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return KudosUi.SUCCESS_TOAST.resolveFor(actor).isVisible();
    }
}
