package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData")
    public void loginTest(String user, String pass) {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(user, pass);

        if(user.equals("Admin")
                && pass.equals("admin123")) {

            Assert.assertTrue(
                    loginPage.isDashboardDisplayed()
            );
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][]{

                {"Admin","admin123"},
                {"Admin","wrongpass"}
        };
    }
}