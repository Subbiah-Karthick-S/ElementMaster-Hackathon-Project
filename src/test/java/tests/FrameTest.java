package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramePage;
import pages.HomePage;

public class FrameTest extends BaseTest {

    @Test
    public void switchToIframeAndVerifyText() {
        HomePage homePage = new HomePage(driver);
        homePage.openFramesPage();

        FramePage framePage = new FramePage(driver);
        framePage.switchToFrameOne();

        Assert.assertEquals(framePage.getFrameText(), "This is a sample page");
    }

    @Test
    public void verifyTextInSecondFrame() {
        HomePage homePage = new HomePage(driver);
        homePage.openFramesPage();

        FramePage framePage = new FramePage(driver);
        framePage.switchToFrameTwo();

        Assert.assertEquals(framePage.getFrameText(), "This is a sample page");
    }

    @Test
    public void switchBackToMainPageAndVerifyMainPageElement() {
        HomePage homePage = new HomePage(driver);
        homePage.openFramesPage();

        FramePage framePage = new FramePage(driver);
        framePage.switchToFrameOne();
        framePage.switchBackToMainPage();

        Assert.assertTrue(framePage.verifyMainPageElement());
    }
}
