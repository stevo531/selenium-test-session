package dialogboxalert;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;


public class HomePageDialogBoxTest extends BaseTests {
    @Test
    public void testLaunchAlertButton() {
        var launchDialog = homePage.clickDialogBoxes();
        launchDialog.clickLaunchButton();
        assertEquals(launchDialog.getAlertText(), "Hello world!" , "Incorrect output");
    }

    @Test
    public void testLaunchConfirmButton() {
        var launchDialog = homePage.clickDialogBoxes();
        launchDialog.clickLaunchConfirm();
        assertEquals(launchDialog.getAlertText(), "Is this correct?" , "Incorrect output");
    }
    @Test
    public void testLaunchPromptButton() {
        var launchDialog = homePage.clickDialogBoxes();
        launchDialog.clickLaunchPrompt();
        launchDialog.enterPromptText("Hi there");
//          launchDialog.acceptAlert();
//        assertEquals(launchDialog.getAlertText(), "Hello world!" , "Incorrect output");
    }
    @Test
    public void testLaunchModalButton() {
        var launchDialog = homePage.clickDialogBoxes();
        launchDialog.clickLaunchModal();
        assertEquals(launchDialog.getAlertText(), "This is the modal body" , "Incorrect output");
    }
}
