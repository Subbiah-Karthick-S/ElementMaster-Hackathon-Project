package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;

public class WidgetPage extends BasePage {

    private By dateInput = By.id("datePickerMonthYearInput");
    private By slider = By.cssSelector("input[type='range']");
    private By sliderValue = By.id("sliderValue");
    private By firstAccordionHeading = By.xpath("//*[normalize-space(text())='What is Lorem Ipsum?']");
    private By firstAccordionContent = By.xpath("//*[contains(normalize-space(text()),'Lorem Ipsum is simply dummy text')]");

    public WidgetPage(WebDriver driver) {
        super(driver);
    }

    public void selectDate(String dateValue) {
        WebElement element = waitForVisibility(dateInput);
        element.click();
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(dateValue);
        element.sendKeys(Keys.ENTER);
    }

    public String getSelectedDate() {
        WebElement element = waitForVisibility(dateInput);
        return element.getAttribute("value");
    }

    public void moveSlider() {
        WebElement element = waitForVisibility(slider);
        element.click();
        element.sendKeys(Keys.ARROW_RIGHT);
        element.sendKeys(Keys.ARROW_RIGHT);
        element.sendKeys(Keys.ARROW_RIGHT);
        element.sendKeys(Keys.ARROW_RIGHT);
        element.sendKeys(Keys.ARROW_RIGHT);
    }

    public String getSliderValue() {
        return driver.findElement(sliderValue).getAttribute("value");
    }

    public void expandAccordion() {
        if (!isAccordionExpanded()) {
            WebElement element = waitHelper.waitForElementPresent(firstAccordionHeading);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    public void collapseAccordion() {
        if (isAccordionExpanded()) {
            WebElement element = waitHelper.waitForElementPresent(firstAccordionHeading);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    public boolean isAccordionExpanded() {
        try {
            WebElement heading = driver.findElement(firstAccordionHeading);
            String value = heading.getAttribute("aria-expanded");
            if (value != null) {
                return value.equals("true");
            }

            WebElement content = driver.findElement(firstAccordionContent);
            return content.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
