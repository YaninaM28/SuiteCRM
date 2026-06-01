package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Input extends BaseWrapper {

    public Input(WebDriver driver, String label) {
        super(driver, label);
    }

    public void write(String text) {
        WebElement element = driver.findElement(By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//input", label)));
                element.sendKeys(text);
    }

    public String getValue() {
        return driver.findElement(
                        By.xpath(String.format("//div[contains(text(),'%s')]/parent::div//input", label)))
                .getAttribute("value");
    }
}