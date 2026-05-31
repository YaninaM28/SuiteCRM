package wrappers;

import org.openqa.selenium.WebDriver;

public abstract class BaseWrapper {

    protected WebDriver driver;
    protected String label;

    public BaseWrapper(WebDriver driver,
                       String label) {

        this.driver = driver;
        this.label = label;
    }
}
