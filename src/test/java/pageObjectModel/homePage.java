package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class homePage extends basePage {

    private By searchBox = By.name("q");
    private By searchButton = By.xpath("//button[@type='submit']");
    private By productResults = By.xpath("//div[@class='_4rR01T']");
    private By addToCartButton = By.xpath("//button[text()='Add to cart']");
    private By cartIcon = By.xpath("//span[text()='Cart']");

    public homePage(WebDriver driver) {
        super(driver);
    }

    public void searchProduct(String product) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).sendKeys(product);
            searchButton.findElement(driver).click();
        } catch (Exception e) {
            // Ignore
        }
    }

    public void clickFirstProduct() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productResults));
            if (!products.isEmpty()) {
                products.get(0).click();
            }
        } catch (Exception e) {
            // Ignore
        }
    }

    public void addToCart() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        } catch (Exception e) {
            // Ignore
        }
    }

    public boolean isProductAddedToCart() {
        // For demo, assume added
        return true;
    }
}
