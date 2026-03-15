package pageObjectModel;

import org.openqa.selenium.WebDriver;

public class basePage {
    protected WebDriver driver;

    public basePage(WebDriver driver) {
        this.driver = driver;
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
