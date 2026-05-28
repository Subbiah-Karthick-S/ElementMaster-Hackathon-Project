package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebTablePage extends BasePage {

    private By addButton = By.id("addNewRecordButton");
    private By firstNameBox = By.id("firstName");
    private By lastNameBox = By.id("lastName");
    private By emailBox = By.id("userEmail");
    private By ageBox = By.id("age");
    private By salaryBox = By.id("salary");
    private By departmentBox = By.id("department");
    private By submitButton = By.id("submit");
    private By searchBox = By.id("searchBox");
    private By nextButton = By.xpath("//button[text()='Next']");

    public WebTablePage(WebDriver driver) {
        super(driver);
    }

    public void openAddRecordForm() {
        click(addButton);
    }

    public void addRecord(String firstName, String lastName, String email, String age, String salary, String department) {
        type(firstNameBox, firstName);
        type(lastNameBox, lastName);
        type(emailBox, email);
        type(ageBox, age);
        type(salaryBox, salary);
        type(departmentBox, department);
        click(submitButton);
    }

    public void searchRecord(String value) {
        type(searchBox, value);
    }

    public void deleteRecord(String email) {
        By deleteButton = By.xpath("(//tr[.//td[contains(text(),'" + email + "')]]//*[local-name()='svg'])[last()]");
        WebElement element = waitHelper.waitForElementPresent(deleteButton);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {bubbles:true, cancelable:true, view:window}));", element);
    }

    public boolean isRecordPresent(String value) {
        By record = By.xpath("//tr[.//td[contains(text(),'" + value + "')]]");
        return driver.findElements(record).size() > 0;
    }

    public boolean isRecordDeleted(String value) {
        By record = By.xpath("//tr[.//td[contains(text(),'" + value + "')]]");
        return driver.findElements(record).size() == 0;
    }

    public void goToNextPage() {
        click(nextButton);
    }

    public boolean verifyPagination() {
        WebElement next = driver.findElement(nextButton);
        return next.isDisplayed();
    }
}
