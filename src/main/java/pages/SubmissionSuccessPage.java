package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SubmissionSuccessPage {
    private WebDriver driver;
    private By submissionMessage = By.className("display-6");
    public SubmissionSuccessPage(WebDriver driver) {
        this.driver = driver;
    }
    public String getSubmitMessage() {
       return driver.findElement(submissionMessage).getText();
    }
}
