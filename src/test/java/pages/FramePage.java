package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FramePage extends BasePage {

    private By frameOne = By.id("frame1");
    private By frameTwo = By.id("frame2");
    private By frameHeading = By.id("sampleHeading");
    private By mainHeading = By.xpath("//*[text()='Frames']");

    public FramePage(WebDriver driver) {
        super(driver);
    }

    public void switchToFrameOne() {
        WebElement frame = waitForVisibility(frameOne);
        switchToFrame(frame);
    }

    public void switchToFrameTwo() {
        WebElement frame = waitForVisibility(frameTwo);
        switchToFrame(frame);
    }

    public String getFrameText() {
        return getText(frameHeading);
    }

    public void switchBackToMainPage() {
        switchToDefaultContent();
    }

    public boolean verifyMainPageElement() {
        return isDisplayed(mainHeading);
    }
}
