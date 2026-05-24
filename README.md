# Periplus Cart Test

This project contains a simple automated test for the shopping cart feature on periplus.com. The test opens Chrome, logs in to a Periplus account, searches for a product, adds the product to the cart, and checks that the product appears in the cart.

The project uses Java, Selenium WebDriver, TestNG, Maven, and WebDriverManager. WebDriverManager is used so ChromeDriver does not need to be downloaded manually.

Before running the test, make sure Java, Maven, and Google Chrome are installed. Create a `.env` file in the project root and add your Periplus account credentials:

PERIPLUS_EMAIL=your_email@example.com
PERIPLUS_PASSWORD=your_password

To run the test, open the project folder in terminal and run:

mvn test

If the test fails, the error message should show which step failed, such as login, product search, adding the product to the cart, or cart verification. If the Periplus page structure changes, the locators in `src/test/java/PeriplusCartTest.java` may need to be updated.