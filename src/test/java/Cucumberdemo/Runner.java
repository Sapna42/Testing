package Cucumberdemo;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/featurefile/logindemo.feature",
         glue = {"Cucumberdemo"},
        plugin = {"pretty", "html:target/cucumber-reports/cucumber-html-report.html"},
        tags = "@login or @logout"
)
public class Runner {
}


