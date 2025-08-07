package Stepdefinition;


import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "C:\\Users\\42sap\\mavenproject1.0\\src\\test\\java\\Stepdefinition\\Datademologin.feature",
        glue = {"Cucumberdemo"},
        plugin = {"pretty", "html:target/cucumber-reports/cucumber-html-report.html"},
        monochrome = true
)
public class DataDemologin {
}
