package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.EmployeePage;
import pages.LoginPage;
import utils.ConfigReader;

public class EmployeeTest extends BaseTest {

    @Test
    public void addEmployeeTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        EmployeePage employeePage =
                new EmployeePage(driver);

        employeePage.addEmployee(
                "Hari",
                "Kumar"
        );
    }
}