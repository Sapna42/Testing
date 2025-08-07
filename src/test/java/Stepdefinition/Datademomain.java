package Stepdefinition;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Datademomain {

    WebDriver driver;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("go to the loginpage")
    public void go_to_the_loginpage() {
        // Already handled in setup
    }

    @When("enter credentails {string} and {string}")
    public void enter_credentails(String username, String password) {
        WebElement userfield = driver.findElement(By.name("username"));
        WebElement passwordfield = driver.findElement(By.name("password"));
        userfield.sendKeys(username);
        passwordfield.sendKeys(password);
    }

    @And("press the enter")
    public void press_the_enter() {
        driver.findElement(By.xpath("//button[text()=' Login ']")).click();
    }

    @Then("user navigate to the homepage for validation")
    public void user_navigate_to_the_homepage_for_validation() {
        boolean isDashboardVisible = driver.getCurrentUrl().contains("dashboard") ||
                driver.findElements(By.xpath("//h6[text()='Dashboard']")).size() > 0;

        if (isDashboardVisible) {
            System.out.println("✅ Login successful.");
        } else {
            System.out.println("❌ Login failed.");
        }
    }
}

