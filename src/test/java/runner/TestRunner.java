package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;



@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src\\test\\resources\\features_Files\\Login.feature",
    glue = {"step_definitions", "hookspackage"},
    plugin = {"pretty", "html:target/cucumber-report.html"},
    dryRun=false,
    monochrome = true
)
public class TestRunner {
	
}
