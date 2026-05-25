package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class AddAccountTest extends BaseTest {

    @Test
    public void checkAddAccount() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Users&action=Login");
        driver.findElement(By.id("user_name")).sendKeys("will");
        driver.findElement(By.id("username_password")).sendKeys("will");
        driver.findElement(By.cssSelector("[title='Log In']")).click();

        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");

        driver.findElement(By.id("name")).sendKeys("test");
        driver.findElement(By.id("phone_office")).sendKeys("+375291234567");
        driver.findElement(By.id("phone_fax")).sendKeys("+375291234567");
    }
}
