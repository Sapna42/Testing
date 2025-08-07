package maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.DataProviderHolder;
import org.testng.annotations.*;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.lang.reflect.Parameter;
import java.time.Duration;

public class dataprovider {
    WebDriver driver;
    @Test(dataProvider ="testlogin")
    public void setup(String username , String password) {
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.findElement(By.name("username")).sendKeys("usrername");
       driver.findElement(By.name("password")).sendKeys("password");

   }
   @DataProvider(name = "testlogin")
       public Object[][] tes_info (){
         return new  Object[][]{
                 {"admin","admin123"},
                 {"user1","password1"},
                 {"user2","password2"},
         };
       };
  @Test(priority = 3)
   public void click(){
     driver.findElement(By.xpath("//button[@class ='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   }
   @Test(priority = 4)
   public void quit(){
       if(driver!=null){
           driver.quit();
       }
   }
}
