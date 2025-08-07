package Cucumberdemo;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.After;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class test1 {
    WebDriver driver;
    @Before
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        // Write code here that turns the phrase above into concrete actions
        // throw new io.cucumber.java.PendingException();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    @After
    public void  teardown(){
        if (driver!= null){
        driver.close();
        }
    }

    @Given("in on the loginpage")
    public void in_on_the_loginpage() {
       // driver = new ChromeDriver();
      //  driver.manage().window().maximize();
       // driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
      //   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @When("i enter valid username and password")
    public void i_enter_valid_username_and_password() {
        driver.findElement(By.name("username")).sendKeys("admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }

    @And("click on login button")
    public void click_on_login_button() {
        driver.findElement(By.xpath("//button[text()=' Login ']")).click();

     //   throw new io.cucumber.java.PendingException();
    }

    @Then("navigate to the homepage")
    public void navigate_to_the_homepage() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     String expectedurl ="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
     String actualurl =driver.getCurrentUrl();
        Assert.assertEquals(expectedurl, actualurl);

        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
    }

    @And("profile icon display")
    public void profile_icon_display() {
        WebElement profileName = driver.findElement(By.cssSelector("span.oxd-userdropdown-name"));
        Assert.assertEquals(profileName.getText().trim(), "Bhoomie m");


    }

    @When("user click on profile")
    public void user_click_on_profile() {
        driver.findElement(By.linkText("oxd-icon bi-caret-down-fill oxd-userdropdown-icon")).click();
       // throw new io.cucumber.java.PendingException();
    }

    @When("click on logout")
    public void click_on_logout() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("logout succful")
    public void logout_succful() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("login page display")
    public void login_page_display() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    // Write code here that turns the phrase above into concrete actions
      //  throw new io.cucumber.java.PendingException();
    }


