package dropdown;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.DropDownMenu;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class HomePageDropDownTest extends BaseTests {
    @Test
    public void testDropdownMenu() {
        DropDownMenu dropDownMenu = homePage.clickDropDownMenu();
        dropDownMenu.clickDropdownMenuOption1();
        dropDownMenu.selectDropdownMenuOption("Action");

        //assertEquals(selected.size(), 1), "Incorrect selection");
//        assertEquals(selected.size(), 1, "Incorrect selection");
//assertTrue(selected.contains("Use left-click here"), "Option not selected");
    }
}
