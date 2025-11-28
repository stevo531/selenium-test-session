package loading;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LoadingImageTests extends BaseTests {
    @Test
    public void testLoadingImage() {
       var loadingImages = homePage.clickLoadingImages();
        loadingImages.loading();
        assertEquals(loadingImages.getLoaderText(), "Done!", "Incorrect message");
    }
}
