package com.automation.questions;

import com.automation.ui.KudoListUi;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TheKudoInList implements Question<Boolean> {

    private final String from;
    private final String recipient;
    private final String category;
    private final String message;

    private static final Map<String, String> EMAIL_MAP = new HashMap<>();

    static {
        EMAIL_MAP.put("Christopher Pallo", "christopher@sofkianos.com");
        EMAIL_MAP.put("Santiago", "santiago@sofkianos.com");
        EMAIL_MAP.put("Frontend Team", "frontend@sofkianos.com");
        EMAIL_MAP.put("Backend Team", "backend@sofkianos.com");
    }

    public TheKudoInList(String from, String recipient, String category, String message) {
        this.from = from;
        this.recipient = recipient;
        this.category = category;
        this.message = message;
    }

    public static TheKudoInList withDetails(String from, String recipient, String category, String message) {
        return new TheKudoInList(from, recipient, category, message);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String fromEmail = EMAIL_MAP.getOrDefault(from, from);
        String recipientEmail = EMAIL_MAP.getOrDefault(recipient, recipient);
        String upperCategory = category.toUpperCase();

        try {
            List<WebElementFacade> rows = KudoListUi.KUDO_ROWS.resolveAllFor(actor);
            for (WebElementFacade row : rows) {
                var cells = row.findElements(By.tagName("td"));
                if (cells.size() >= 4) {
                    boolean matchesFrom = cells.get(0).getText().trim().equalsIgnoreCase(fromEmail);
                    boolean matchesTo = cells.get(1).getText().trim().equalsIgnoreCase(recipientEmail);
                    boolean matchesCategory = cells.get(2).getText().trim().equalsIgnoreCase(upperCategory);
                    boolean matchesMessage = cells.get(3).getText().trim().equalsIgnoreCase(message);

                    if (matchesFrom && matchesTo && matchesCategory && matchesMessage) {
                        return true;
                    }
                }
            }
        } catch (StaleElementReferenceException e) {
            // Retry once if stale
            return answeredBy(actor);
        }
        return false;
    }
}
