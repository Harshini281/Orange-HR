package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LeavePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LeaveTest extends BaseTest {

    @Test
    public void applyLeaveTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        LeavePage leavePage =
                new LeavePage(driver);

        leavePage.applyLeave(
                "Medical Leave"
        );
    }
}