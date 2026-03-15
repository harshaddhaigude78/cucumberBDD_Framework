package StepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjectModel.loginPage;
import pageObjectModel.homePage;

public class StepDefinationSteps {
    private WebDriver driver;
    private loginPage login;
    private homePage home;

    @Given("User is on Flipkart login page")
    public void user_is_on_flipkart_login_page() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        login = new loginPage(driver);
        login.navigateToLoginPage();
    }

    @When("User enters {string} and {string}")
    public void user_enters_and(String username, String password) {
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickSignIn();
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        assert login.isLoggedIn() : "Login failed";
        driver.quit();
    }

    @Given("User is logged in to Flipkart")
    public void user_is_logged_in_to_flipkart() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        login = new loginPage(driver);
        login.navigateToLoginPage();
        login.enterUsername("test@example.com");
        login.enterPassword("pass123");
        login.clickSignIn();
        home = new homePage(driver);
    }

    @When("User searches for {string}")
    public void user_searches_for(String product) {
        home.searchProduct(product);
    }

    @When("User adds the product to cart")
    public void user_adds_the_product_to_cart() {
        home.clickFirstProduct();
        // Switch to new window if opened
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
        home.addToCart();
    }

    @Then("Product should be added to cart")
    public void product_should_be_added_to_cart() {
        assert home.isProductAddedToCart() : "Product not added to cart";
        driver.quit();
    }
}
