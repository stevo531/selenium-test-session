package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DialogBoxesPage {
    private WebDriver driver;
    private By launchButton = By.xpath("//button[text()='Launch alert']");
    private By launchConfirm = By.xpath("//button[text()='Launch confirm']");
    private By launchPrompt= By.xpath("//button[text()='Launch prompt']");
    private By launchModal = By.xpath("//button[text()='Launch modal']");

    public DialogBoxesPage(WebDriver driver) {
        this.driver = driver;
    }
    public void clickLaunchButton(){
        driver.findElement(launchButton).click();
    }
    public String getAlertText(){
        return driver.switchTo().alert().getText();
    }
    public void clickLaunchConfirm(){
        driver.findElement(launchConfirm).click();
    }
    public void clickLaunchPrompt(){
        driver.findElement(launchPrompt).click();
    }
    public void enterPromptText(String text) {
        driver.switchTo().alert().sendKeys(text);
    }
    public void clickLaunchModal(){
        driver.findElement(launchModal).click();
    }
    public void acceptAlert(){
        driver.switchTo().alert().accept();
    }

}
