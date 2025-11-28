package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationPage {
    private WebDriver driver;
    private By navigationExample = By.className("lead");
    public NavigationPage(WebDriver driver) {
        this.driver = driver;
    }
    public String getNavigateTextConfirmation() {
     return driver.findElement(navigationExample).getText();
    }
}
