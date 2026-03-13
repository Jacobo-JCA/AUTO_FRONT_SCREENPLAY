package com.automation.ui;

import net.serenitybdd.screenplay.targets.Target;

public class KudoListUi {
    public static final Target PAGE_HEADER = Target.the("kudos list page header")
            .locatedBy("//h1[contains(.,'Explorar')]");

    public static final Target KUDO_ROWS = Target.the("kudo list rows")
            .locatedBy("//tbody/tr");
}
