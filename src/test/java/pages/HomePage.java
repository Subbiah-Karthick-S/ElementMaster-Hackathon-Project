package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openPracticeFormPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/automation-practice-form");
    }

    public void openWebTablesPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/webtables");
    }

    public void openAlertsPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/alerts");
    }

    public void openBrowserWindowsPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/browser-windows");
    }

    public void openFramesPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/frames");
    }

    public void openDatePickerPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/date-picker");
    }

    public void openSliderPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/slider");
    }

    public void openAccordionPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "/accordian");
    }
}
