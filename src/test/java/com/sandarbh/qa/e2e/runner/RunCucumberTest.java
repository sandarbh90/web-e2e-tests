package com.sandarbh.qa.e2e.runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Single entry point for Maven Surefire.
 *
 * Run everything:            mvn test
 * Run one story:             mvn test -Dcucumber.filter.tags="@SCRUM-12"
 * Re-run only failures:      mvn test -Dcucumber.features="<line from target/rerun.txt>"
 * Watch the browser locally: mvn test -Dheadless=false
 *
 * Reporting plugins (incl. rerun.txt used by Jenkins + fix-failure agent) live in junit-platform.properties.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.sandarbh.qa.e2e")
public class RunCucumberTest {
}
