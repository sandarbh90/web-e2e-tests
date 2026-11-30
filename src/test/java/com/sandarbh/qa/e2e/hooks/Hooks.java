package com.sandarbh.qa.e2e.hooks;

import com.sandarbh.qa.core.driver.BrowserManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before(order = 0)
    public void startBrowser() {
        BrowserManager.start();
    }

    @After(order = 0)
    public void stopBrowser(Scenario scenario) {
        byte[] screenshot = BrowserManager.stop(scenario.getName(), scenario.isFailed());
        if (screenshot != null) {
            scenario.attach(screenshot, "image/png", "failure-screenshot");
        }
    }
}
