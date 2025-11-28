package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoadingImagesPage {
    private WebDriver driver;
    private By loader = By.id("text");
    private By spinner = By.id("spinner");
    public LoadingImagesPage(WebDriver driver) {
        this.driver = driver;
    }
public void loading() {

}
public String getLoaderText() {
        return driver.findElement(loader).getText();
}
}
