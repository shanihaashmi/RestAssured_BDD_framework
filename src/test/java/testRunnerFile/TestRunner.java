package testRunnerFile;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/FeatureFiles", glue = "stepDefinitions", monochrome = true, plugin = {
		"pretty", "json:target/jsonReports/Cucumber_Reports.json" })
public class TestRunner {
//"pretty", "html:target/Cucumber_Reports/Cucumber_Reports.html" - HTML Reports
}
