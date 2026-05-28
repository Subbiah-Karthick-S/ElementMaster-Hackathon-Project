package base;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utils.WaitHelper;

public class BasePage {

    protected WebDriver driver;
    protected WaitHelper waitHelper;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        waitHelper = new WaitHelper(driver);
    }

    public void click(By locator) {
        WebElement element = waitHelper.waitForElementClickable(locator);
        scrollToElement(locator);
        try {
            element.click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    public void type(By locator, String text) {
        WebElement element = waitHelper.waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        WebElement element = waitHelper.waitForElementVisible(locator);
        return element.getText();
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitHelper.waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public WebElement waitForVisibility(By locator) {
        return waitHelper.waitForElementVisible(locator);
    }

    public void selectRadioButton(By locator) {
        click(locator);
    }

    public void selectCheckbox(By locator) {
        click(locator);
    }

    public Alert switchToAlert() {
        waitHelper.waitForAlert();
        return driver.switchTo().alert();
    }

    public void acceptAlert() {
        switchToAlert().accept();
    }

    public void dismissAlert() {
        switchToAlert().dismiss();
    }

    public void enterAlertText(String text) {
        switchToAlert().sendKeys(text);
    }

    public void switchToFrame(WebElement frame) {
        driver.switchTo().frame(frame);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    public void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public void dragSlider(By locator, int xOffset) {
        WebElement slider = waitHelper.waitForElementVisible(locator);
        Actions actions = new Actions(driver);
        actions.dragAndDropBy(slider, xOffset, 0).perform();
    }
}
