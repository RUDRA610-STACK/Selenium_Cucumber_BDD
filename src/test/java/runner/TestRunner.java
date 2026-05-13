package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features", glue={"stepdefinitions", "utility"},
//tags= "@alphabet",
plugin= {"pretty", "html:target/reports/report.html", "json:target/reports/report1.json"}
)
public class TestRunner {

}
