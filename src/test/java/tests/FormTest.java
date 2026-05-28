package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.FormPage;
import pages.HomePage;

public class FormTest extends BaseTest {

    @DataProvider(name = "practiceFormData")
    public Object[][] practiceFormData() {
        return new Object[][]{
                {"Rahul", "Sharma", "rahul@example.com", "9876543210"}
        };
    }

    @Test(dataProvider = "practiceFormData")
    public void fillPracticeFormWithValidData(String firstName, String lastName, String email, String mobile) {
        HomePage homePage = new HomePage(driver);
        homePage.openPracticeFormPage();

        FormPage formPage = new FormPage(driver);
        formPage.enterFirstName(firstName);
        formPage.enterLastName(lastName);
        formPage.enterEmail(email);
        formPage.selectGender();
        formPage.enterMobile(mobile);
        formPage.selectHobbies();
        formPage.submitForm();

        Assert.assertEquals(formPage.getSuccessMessage(), "Thanks for submitting the form");
    }

    @Test
    public void selectRadioButtonAndVerifySelected() {
        HomePage homePage = new HomePage(driver);
        homePage.openPracticeFormPage();

        FormPage formPage = new FormPage(driver);
        formPage.selectGender();

        Assert.assertTrue(formPage.isGenderSelected());
    }

    @Test
    public void selectMultipleCheckboxesAndVerifySelected() {
        HomePage homePage = new HomePage(driver);
        homePage.openPracticeFormPage();

        FormPage formPage = new FormPage(driver);
        formPage.selectHobbies();

        Assert.assertTrue(formPage.isCheckboxSelected());
    }

    @Test
    public void submitFormWithEmptyMandatoryFields() {
        HomePage homePage = new HomePage(driver);
        homePage.openPracticeFormPage();

        FormPage formPage = new FormPage(driver);
        formPage.submitEmptyForm();

        Assert.assertTrue(formPage.isMandatoryFieldErrorDisplayed());
    }
}
