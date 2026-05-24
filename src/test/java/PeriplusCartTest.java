import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.cdimascio.dotenv.Dotenv;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class PeriplusCartTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeTest
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void testAddProductToCart() {
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        String email = dotenv.get("PERIPLUS_EMAIL");
        String password = dotenv.get("PERIPLUS_PASSWORD");

        Assert.assertNotNull(email, "PERIPLUS_EMAIL is not set in .env or environment");
        Assert.assertNotNull(password, "PERIPLUS_PASSWORD is not set in .env or environment");

        driver.get("https://www.periplus.com/");

        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[@id='close-button' or contains(@class,'popup-close') or @aria-label='Close']")
                    )
            ).click();
        } catch (TimeoutException ignored) {}

        WebElement signInLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(., 'Sign In') or contains(@href, 'Your-Account')]")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signInLink);

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='email' or @name='email']")
        ));
        emailField.sendKeys(email);

        WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
        passwordField.sendKeys(password);

        WebElement loginButton = driver.findElement(
                By.xpath("//button[@type='submit'] | //input[@type='submit']")
        );
        loginButton.click();

        try {
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("Login")));
        } catch (TimeoutException e) {
            Assert.fail("Login failed. Still on login page after submitting credentials.");
        }

        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@name='search' or @placeholder[contains(., 'Search')]]")
        ));
        searchBox.clear();
        searchBox.sendKeys("Fundamentals of Data Engineering: Plan and Build Robust Data Systems");
        searchBox.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.preloader")));

        WebElement firstProductLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[contains(@class, 'product-content')]//h3//a)[1]")
        ));
        firstProductLink.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.preloader")));

        WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'quickview-content')]//h2")
        ));
        String selectedProductTitle = titleElement.getText().trim();
        Assert.assertFalse(selectedProductTitle.isEmpty(), "Could not read product title on detail page.");

        WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class, 'btn-add-to-cart')]")
        ));
        addToCartButton.click();

        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[contains(@class, 'alert-success')]")
                    ),
                    ExpectedConditions.urlContains("cart")
            ));
        } catch (TimeoutException ignored) {}

        WebElement cartLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='show-your-cart']//a[contains(@href, 'checkout/cart')]")
        ));
        cartLink.click();

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'row-cart-product')]")
            ));
        } catch (TimeoutException e) {
            Assert.fail("Cart page did not load. Could not verify cart contents.");
        }

        List<WebElement> cartItems = driver.findElements(By.xpath("//div[contains(@class, 'row-cart-product')]"));
        Assert.assertFalse(cartItems.isEmpty(), "Cart is empty. Product was not added successfully.");

        String cartPageText = driver.findElement(By.tagName("body")).getText();
        Assert.assertTrue(cartPageText.contains(selectedProductTitle),
                "Product '" + selectedProductTitle + "' was not found on the cart page.");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
