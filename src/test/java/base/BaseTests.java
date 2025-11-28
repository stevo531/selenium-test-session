package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;

public class BaseTests {
    private WebDriver driver;
    protected HomePage homePage;
    @BeforeClass // for verification, run before any other test classes
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        driver = new ChromeDriver(); //interaction we want to automate or read, its done using this drive
        beforeMethod();
        homePage = new HomePage(driver);
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
        System.out.println(driver.getTitle());
        //  driver.getTitle();

    }
   @BeforeMethod
    public void beforeMethod() {
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
    }
//    @AfterClass //
//    public void tearDown() {
//    driver.quit();
//    }
    void main() {
        BaseTests test = new BaseTests();
        test.setUp();
    }
}
