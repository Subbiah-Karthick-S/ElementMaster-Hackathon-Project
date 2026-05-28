package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.WidgetPage;

public class WidgetTest extends BaseTest {

    @DataProvider(name = "dateData")
    public Object[][] dateData() {
        return new Object[][]{
                {"05/20/2026"}
        };
    }

    @Test(dataProvider = "dateData")
    public void selectDateAndVerifySelectedDate(String dateValue) {
        HomePage homePage = new HomePage(driver);
        homePage.openDatePickerPage();

        WidgetPage widgetPage = new WidgetPage(driver);
        widgetPage.selectDate(dateValue);

        Assert.assertEquals(widgetPage.getSelectedDate(), dateValue);
    }

    @Test
    public void moveSliderAndVerifyValueChanges() {
        HomePage homePage = new HomePage(driver);
        homePage.openSliderPage();

        WidgetPage widgetPage = new WidgetPage(driver);
        String oldValue = widgetPage.getSliderValue();
        widgetPage.moveSlider();
        String newValue = widgetPage.getSliderValue();

        Assert.assertNotEquals(newValue, oldValue);
    }

    @Test
    public void expandAccordionAndVerifyPanelExpanded() {
        HomePage homePage = new HomePage(driver);
        homePage.openAccordionPage();

        WidgetPage widgetPage = new WidgetPage(driver);
        widgetPage.expandAccordion();

        Assert.assertTrue(widgetPage.isAccordionExpanded());
    }

    @Test
    public void collapseAccordionAndVerifyPanelCollapsed() {
        HomePage homePage = new HomePage(driver);
        homePage.openAccordionPage();

        WidgetPage widgetPage = new WidgetPage(driver);
        widgetPage.collapseAccordion();

        Assert.assertFalse(widgetPage.isAccordionExpanded());
    }
}
