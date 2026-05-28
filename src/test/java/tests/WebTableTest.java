package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.WebTablePage;

public class WebTableTest extends BaseTest {

    @DataProvider(name = "webTableData")
    public Object[][] webTableData() {
        return new Object[][]{
                {"Amit", "Kumar", "amit@example.com", "25", "40000", "QA"}
        };
    }

    @Test(dataProvider = "webTableData")
    public void addNewRowAndVerifyRowAdded(String firstName, String lastName, String email, String age, String salary, String department) {
        HomePage homePage = new HomePage(driver);
        homePage.openWebTablesPage();

        WebTablePage webTablePage = new WebTablePage(driver);
        webTablePage.openAddRecordForm();
        webTablePage.addRecord(firstName, lastName, email, age, salary, department);

        Assert.assertTrue(webTablePage.isRecordPresent(email));
    }

    @Test(dataProvider = "webTableData")
    public void searchRecordAndVerifyCorrectRowDisplayed(String firstName, String lastName, String email, String age, String salary, String department) {
        HomePage homePage = new HomePage(driver);
        homePage.openWebTablesPage();

        WebTablePage webTablePage = new WebTablePage(driver);
        webTablePage.openAddRecordForm();
        webTablePage.addRecord(firstName, lastName, email, age, salary, department);
        webTablePage.searchRecord(email);

        Assert.assertTrue(webTablePage.isRecordPresent(email));
    }

    @Test(dataProvider = "webTableData")
    public void deleteRowAndVerifyRowRemoved(String firstName, String lastName, String email, String age, String salary, String department) {
        HomePage homePage = new HomePage(driver);
        homePage.openWebTablesPage();

        WebTablePage webTablePage = new WebTablePage(driver);
        webTablePage.openAddRecordForm();
        webTablePage.addRecord(firstName, lastName, email, age, salary, department);
        webTablePage.deleteRecord(email);

        Assert.assertTrue(webTablePage.isRecordDeleted(email));
    }

    @Test
    public void verifyPaginationWorks() {
        HomePage homePage = new HomePage(driver);
        homePage.openWebTablesPage();

        WebTablePage webTablePage = new WebTablePage(driver);

        Assert.assertTrue(webTablePage.verifyPagination());
    }
}
