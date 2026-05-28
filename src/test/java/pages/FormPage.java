package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class FormPage extends BasePage {

    private By firstNameBox = By.id("firstName");
    private By lastNameBox = By.id("lastName");
    private By emailBox = By.id("userEmail");
    private By maleGenderLabel = By.xpath("//label[text()='Male']");
    private By maleGenderInput = By.id("gender-radio-1");
    private By mobileBox = By.id("userNumber");
    private By sportsLabel = By.xpath("//label[text()='Sports']");
    private By readingLabel = By.xpath("//label[text()='Reading']");
    private By sportsInput = By.id("hobbies-checkbox-1");
    private By readingInput = By.id("hobbies-checkbox-2");
    private By submitButton = By.id("submit");
    private By successMessage = By.id("example-modal-sizes-title-lg");

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstName(String firstName) {
        type(firstNameBox, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameBox, lastName);
    }

    public void enterEmail(String email) {
        type(emailBox, email);
    }

    public void selectGender() {
        selectRadioButton(maleGenderLabel);
    }

    public void enterMobile(String mobile) {
        type(mobileBox, mobile);
    }

    public void selectHobbies() {
        selectCheckbox(sportsLabel);
        selectCheckbox(readingLabel);
    }

    public void submitForm() {
        click(submitButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public boolean isGenderSelected() {
        return driver.findElement(maleGenderInput).isSelected();
    }

    public boolean isCheckboxSelected() {
        boolean sportsSelected = driver.findElement(sportsInput).isSelected();
        boolean readingSelected = driver.findElement(readingInput).isSelected();
        return sportsSelected && readingSelected;
    }

    public void submitEmptyForm() {
        click(submitButton);
    }

    public boolean isMandatoryFieldErrorDisplayed() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Boolean valid = (Boolean) js.executeScript("return arguments[0].checkValidity();", driver.findElement(firstNameBox));
        return !valid.booleanValue();
    }
}
