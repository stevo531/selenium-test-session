package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private String webFormHref = "web-form.html";
    private By navigationLink = By.linkText("Navigation");
   // private By webFormLink = By.cssSelector("a[href='"+webFormHref+"']");
    private By webFormLink = By.linkText("Web Form");
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLink(String linkText) {
        driver.findElement(By.linkText(linkText)).click();
    }
    public NavigationPage clickNavigation() {
        clickLink("Navigation");
        return new NavigationPage(driver);
    }
    public WebFormPage clickWebForm(){
        clickLink("Web form");
        return new WebFormPage(driver);
    }
    public DropDownMenu clickDropDownMenu() {
        clickLink("Dropdown menu");
        return new DropDownMenu(driver);
    }
    public DialogBoxesPage clickDialogBoxes() {
        clickLink("Dialog boxes");
        return new DialogBoxesPage(driver);
    }
    public LoadingImagesPage clickLoadingImages() {
        clickLink("Loading images");
        return new LoadingImagesPage(driver);
    }
    public InfiniteScrollPage clickInfiniteScroll() {
        clickLink("Infinite scroll");
        return new InfiniteScrollPage(driver);
    };
}
