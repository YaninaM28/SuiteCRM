package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

@Log4j2
public class Input extends BaseWrapper {

    public Input(WebDriver driver, String label) {
        super(driver, label);
    }

    public void write(String text) {
        log.info("Entering text '{}' into field '{}'", text, label);
        WebElement element = driver.findElement(By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//input", label)));
                element.sendKeys(text);
    }

    public String getValue() {
        return driver.findElement(
                        By.xpath(String.format("//div[contains(text(),'%s')]/parent::div//input", label)))
                .getAttribute("value");
    }
}