package testCases;

import io.qameta.allure.*;
import main.java.config.BaseTestAppium;
import main.java.objectRepository.LogoutPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * @author Daning Retno Dewi
 * testCases.LogoutTest class is used to perform logout action on the swag labs app.
 */

@Epic("Swag Labs App")
@Feature("Logout Swag Labs")
@Owner("Daning Retno Dewi")
public class LogoutTest extends BaseTestAppium {
    // Initialize
    LogoutPage logoutPage;

    @BeforeMethod
    public void setUp() {
        logoutPage = new LogoutPage(driver);
    }

    // This test is used to verify logout process
    @Severity(SeverityLevel.NORMAL)
    @Test(priority = 1, description = "Logout from Swag Labs App")
    @Description("Verifikasi bahwa user dapat logout dari aplikasi swag labs.")
    public void logoutTest() {
        logoutPage.userLogout();
    }
}
