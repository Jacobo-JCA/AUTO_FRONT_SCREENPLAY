package com.automation.stepdefinitions;

import com.automation.questions.TheKudoInList;
import com.automation.tasks.NavigateToKudoList;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class KudoListStepDefinitions {

    private String from;
    private String recipient;
    private String category;

    @Given("the Sofkiano navigates to the Kudos list page")
    public void theSofkianoNavigatesToTheKudosListPage() {
        OnStage.theActorCalled("Sofkiano").attemptsTo(NavigateToKudoList.page());
    }

    @Then("the list should display a Kudo from {string} to {string}")
    public void theListShouldDisplayAKudoFromTo(String from, String recipient) {
        this.from = from;
        this.recipient = recipient;
    }

    @And("the Kudo should show the category {string}")
    public void theKudoShouldShowTheCategory(String category) {
        this.category = category;
    }

    @And("the Kudo should show the message {string}")
    public void theKudoShouldShowTheMessage(String message) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("el kudo aparece en la lista con los detalles correctos",
                        TheKudoInList.withDetails(from, recipient, category, message),
                        is(true)));
    }
}
