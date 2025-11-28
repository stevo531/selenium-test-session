package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class DropDownMenu {
    private WebDriver driver;
    private By firstDropdown = By.id("my-dropdown-1");
    public DropDownMenu(WebDriver driver) {
        this.driver = driver;
    }
    public void selectDropdownMenuOption(String option) {
         driver.findElement(firstDropdown).click();
    }
    public void clickDropdownMenuOption1() {
        driver.findElement(firstDropdown).click();
    }
//public List<String> getSelectedOptions() {
//    List<WebElement> selectedElements = clickDropdownMenu().getAllSelectedOptions();
//    return selectedElements.stream().map(e->e.getText()).collect(Collectors.toList());
//}
}
