package demo;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {

    ChromeDriver driver;

    public TestCases() {

        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);

        options.setCapability("goog:loggingPrefs", logs);

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
    }

    public void endTest() {

        System.out.println("End Test: TestCases");
        // driver.close();
        driver.quit();
    }

    // TestCase01
    public void testCase01() throws InterruptedException {

        System.out.println("Start Test case: testCase01");

        driver.get("https://leetcode.com/");
        Thread.sleep(3000);

        String url = driver.getCurrentUrl();

        if (url.contains("leetcode")) {
            System.out.println("PASS: URL contains leetcode");
        } else {
            System.out.println("FAIL: URL does not contain leetcode");
        }

        System.out.println("End Test case: testCase01");
    }

    // TestCase02
    public void testCase02() throws InterruptedException {

    System.out.println("Start Test case: testCase02");

    driver.findElement(By.linkText("View Questions")).click();
    Thread.sleep(5000);

    String url = driver.getCurrentUrl();

    if (url.contains("problemset")) {
        System.out.println("PASS: Problemset page opened");
    }

    List<WebElement> questions = driver.findElements(By.xpath("//a[contains(@href,'/problems/')]"));

    int count = 0;

    for (WebElement q : questions) {

        String text = q.getText();

        if (text != null && text.length() > 0) {
            System.out.println(text);
            count++;
        }

        if (count == 6) {
            break;
        }
    }

    System.out.println("End Test case: testCase02");
}

    // TestCase03
    public void testCase03() throws InterruptedException {

        System.out.println("Start Test case: testCase03");

        driver.findElement(By.xpath("//a[contains(@href,'two-sum')]")).click();
        Thread.sleep(5000);

        String url = driver.getCurrentUrl();

        if (url.contains("two-sum")) {
            System.out.println("PASS: Two Sum page opened");
        } else {
            System.out.println("FAIL: Two Sum page not opened");
        }

        System.out.println("End Test case: testCase03");
    }

    // TestCase04
public void testCase04() throws InterruptedException {

    System.out.println("Start Test case: testCase04");

    driver.findElement(By.xpath("//span[contains(text(),'Submit')]")).click();
    Thread.sleep(5000);

    WebElement register = driver.findElement(By.xpath("//a[contains(text(),'Register')]"));
    WebElement login = driver.findElement(By.xpath("//a[contains(text(),'Log in')]"));

    String registerText = register.getText();
    String loginText = login.getText();

    System.out.println(registerText);
    System.out.println(loginText);

    if (registerText.contains("Register") && loginText.contains("Log")) {
        System.out.println("PASS: Register or Login message displayed");
    } else {
        System.out.println("FAIL: Message not displayed");
    }

    System.out.println("End Test case: testCase04");
}
}