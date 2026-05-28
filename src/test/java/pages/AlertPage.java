package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class AlertPage extends BasePage {

    private String parentWindow;
    private By simpleAlertButton = By.id("alertButton");
    private By confirmAlertButton = By.id("confirmButton");
    private By promptAlertButton = By.id("promtButton");
    private By confirmResult = By.id("confirmResult");
    private By promptResult = By.id("promptResult");
    private By newTabButton = By.id("tabButton");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void clickSimpleAlert() {
        click(simpleAlertButton);
    }

    public void acceptSimpleAlert() {
        acceptAlert();
    }

    public void clickConfirmAlert() {
        click(confirmAlertButton);
    }

    public void dismissConfirmAlert() {
        dismissAlert();
    }

    public void clickPromptAlert() {
        click(promptAlertButton);
    }

    public void enterPromptText(String text) {
        enterAlertText(text);
        acceptAlert();
    }

    public void openNewWindow() {
        parentWindow = driver.getWindowHandle();
        click(newTabButton);
    }

    public void switchToNewWindow() {
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public String getResultText() {
        if (isDisplayed(confirmResult)) {
            return getText(confirmResult);
        }
        if (isDisplayed(promptResult)) {
            return getText(promptResult);
        }
        return "Alert accepted";
    }

    public String getPageTitle() {
        String title = driver.getTitle();
        if (title == null || title.length() == 0) {
            return driver.getCurrentUrl();
        }
        return title;
    }
}
