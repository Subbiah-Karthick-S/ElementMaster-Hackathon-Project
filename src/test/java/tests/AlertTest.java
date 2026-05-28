package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AlertPage;
import pages.HomePage;

public class AlertTest extends BaseTest {

    @DataProvider(name = "promptTextData")
    public Object[][] promptTextData() {
        return new Object[][]{
                {"ElementMaster"}
        };
    }

    @Test
    public void acceptSimpleAlertAndVerifyResult() {
        HomePage homePage = new HomePage(driver);
        homePage.openAlertsPage();

        AlertPage alertPage = new AlertPage(driver);
        alertPage.clickSimpleAlert();
        alertPage.acceptSimpleAlert();

        Assert.assertEquals(alertPage.getResultText(), "Alert accepted");
    }

    @Test
    public void dismissConfirmAlertAndVerifyResult() {
        HomePage homePage = new HomePage(driver);
        homePage.openAlertsPage();

        AlertPage alertPage = new AlertPage(driver);
        alertPage.clickConfirmAlert();
        alertPage.dismissConfirmAlert();

        Assert.assertEquals(alertPage.getResultText(), "You selected Cancel");
    }

    @Test(dataProvider = "promptTextData")
    public void enterPromptAlertTextAndVerifyTextDisplayed(String text) {
        HomePage homePage = new HomePage(driver);
        homePage.openAlertsPage();

        AlertPage alertPage = new AlertPage(driver);
        alertPage.clickPromptAlert();
        alertPage.enterPromptText(text);

        Assert.assertTrue(alertPage.getResultText().contains(text));
    }

    @Test
    public void openNewTabAndVerifyTitle() {
        HomePage homePage = new HomePage(driver);
        homePage.openBrowserWindowsPage();

        AlertPage alertPage = new AlertPage(driver);
        alertPage.openNewWindow();
        alertPage.switchToNewWindow();

        Assert.assertTrue(alertPage.getPageTitle().contains("demoqa") || alertPage.getPageTitle().contains("DEMOQA"));
    }
}
