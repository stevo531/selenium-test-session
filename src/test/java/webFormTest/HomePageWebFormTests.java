package webFormTest;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.SubmissionSuccessPage;

import static org.testng.Assert.assertEquals;

public class HomePageWebFormTests extends BaseTests {
    @Test
    public void testFormSubmit() {
        var webForm = homePage.clickWebForm();
        webForm.enterText("Steven");
        webForm.enterPassword("this is the password");
        webForm.enterTextArea("Hi, today is friday");
        SubmissionSuccessPage submissionSuccessPage = webForm.clickSubmit();
        assertEquals(submissionSuccessPage.getSubmitMessage(), "Form submitted","Incorrect submit message");

    }
}
