package com.automation.stepdefinitions;

import com.automation.questions.TheKudosFormVisibility;
import com.automation.questions.TheKudosPageTitle;
import com.automation.tasks.CompleteLandingSlider;
import com.automation.tasks.NavigateToLanding;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class E2EStepDefinitions {

    @Given("that the Sofkiano is on the home page")
    public void thatTheSofkianoIsOnTheHomePage() {
        OnStage.theActorCalled("Sofkiano").attemptsTo(
                NavigateToLanding.page());
    }

    @When("they complete the slider in the Hero section")
    public void theyCompleteTheSliderInTheHeroSection() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompleteLandingSlider.interaction());
    }

    @Then("they should see the Kudos form with the title {string}")
    public void theyShouldSeeTheKudosFormWithTheTitle(String expectedTitle) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheKudosPageTitle.displayed(), containsString(expectedTitle)));
    }

    @Then("the recognition form should be visible for interaction")
    public void theRecognitionFormShouldBeVisibleForInteraction() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheKudosFormVisibility.state(), is(true)));
    }
}
