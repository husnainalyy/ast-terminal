package shop;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * JUnit 5 Platform suite that discovers and runs every feature file under
 * src/test/resources/features via the Cucumber engine.
 *
 * Plugins, glue and tag defaults live in junit-platform.properties so this
 * class stays declarative.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class RunCucumberTest {
}
