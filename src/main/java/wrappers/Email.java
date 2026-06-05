package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Email extends BaseWrapper{

    public Email(WebDriver driver, String label) {
        super(driver, label);
    }

    public void write(String text) {
        WebElement element = driver.findElement(By.xpath("//div[contains(@class, 'email-address-input-group')]/input[@type='email']"));
                element.sendKeys(text);
    }

    public String getValue() {
        return driver.findElement(By.xpath("//div[contains(@class, 'email-address-input-group')]/input[@type='email']"))
                .getAttribute("value");
    }
}
