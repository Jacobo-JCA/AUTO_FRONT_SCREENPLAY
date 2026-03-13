package com.automation.stepdefinitions;

import com.automation.questions.TheSuccessToastVisibility;
import com.automation.tasks.FillKudoForm;
import com.automation.tasks.NavigateToKudoForm;
import com.automation.tasks.SubmitKudoForm;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class KudoCreationStepDefinitions {

    @Given("the Sofkiano is on the Kudos recognition form")
    public void theSofkianoIsOnTheKudosRecognitionForm() {
        OnStage.theActorCalled("Sofkiano").attemptsTo(NavigateToKudoForm.page());
    }

    @When("they send a Kudo recognizing a colleague with from {string}, recipient {string}, category {string}, and message {string}")
    public void theySendAKudoRecognizingAColleague(String from, String recipient, String category, String message) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                FillKudoForm.withData(from, recipient, category, message),
                SubmitKudoForm.interaction());
    }

    @Then("the Kudo should be successfully registered")
    public void theKudoShouldBeSuccessfullyRegistered() {
        OnStage.theActorInTheSpotlight().should(
                seeThat("el mensaje de éxito es visible", TheSuccessToastVisibility.displayed(), is(true)));
    }
}
