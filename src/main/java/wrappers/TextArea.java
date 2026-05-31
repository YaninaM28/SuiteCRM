package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextArea extends BaseWrapper {

    public TextArea(WebDriver driver, String label) {
        super(driver, label);
    }

    public void write(String text) {
        WebElement element = driver.findElement(By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//textarea", label)));
                element.sendKeys(text);
    }

    public String getValue() {
        return driver.findElement(By.xpath(String.format("//div[contains(text(),'%s')]/parent::div//textarea", label)))
                .getText();
    }
}