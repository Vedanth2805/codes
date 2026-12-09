package selenium.sele;

// Import required Selenium packages
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.*;

public class Seleni {

    public static void main(String[] args) throws Exception {

        // Store login credentials and expected webpage title
        String username = "YOUR_USERNAME",
               password = "YOUR_PASSWORD",
               expectedtitle = "IONERP";

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        try {

            // Maximize the browser window
            driver.manage().window().maximize();

            // Open the college ERP login page
            driver.get("https://vvce.ion-education.in/login");

            // Create an explicit wait of maximum 10 seconds
            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
            );

            // Wait until username field is visible
            // and enter the username
            wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("username")))
                .sendKeys(username);

            // Find password field using ID and enter password
            driver.findElement(By.id("password"))
                .sendKeys(password);

            // Locate Sign In button using XPath and click it
            driver.findElement(By.xpath(
                "//button[@type='submit' and normalize-space()='Sign In']"
            )).click();

            // Wait for 3 seconds to allow login processing
            Thread.sleep(3000);

            // Retrieve the title of the current webpage
            String actualtitle = driver.getTitle();

            // Compare expected title with actual title
            boolean ispass = expectedtitle.equals(actualtitle);

            // Print PASS if titles match, otherwise print FAIL
            System.out.println("result :" +
                (ispass ? "PASS" : "FAIL") +
                "(Actual title:" + actualtitle + ")");

            // Throw an error if the test fails
            if (!ispass)
                throw new AssertionError(
                    "Expected:" + expectedtitle +
                    " actual:" + actualtitle
                );

        } finally {

            // Wait for 2 seconds to observe the result
            Thread.sleep(2000);

            // Close the browser and end the WebDriver session
            driver.quit();
        }
    }
}
