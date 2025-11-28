package clickablelinknavigate;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TestClickLinkToNavigate extends BaseTests {
    @Test
    public void clickThisLink() {
        var navigationPage = homePage.clickNavigation();
        assertEquals(navigationPage.getNavigateTextConfirmation(),
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do " +
                        "eiusmod tempor incididunt ut labore et dolore magna aliqua.",
                "Unexpected text");
    }
}
