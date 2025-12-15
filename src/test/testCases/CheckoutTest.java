package testCases;

import io.qameta.allure.*;
import main.java.config.BaseTestAppium;
import main.java.objectRepository.CheckoutPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * @author Daning Retno Dewi
 * testCases.CheckoutTest class is used to perform checkout action on the swag labs app.
 */

@Epic("Swag Labs App")
@Feature("Checkout Product - Swag Labs")
@Owner("Daning Retno Dewi")
public class CheckoutTest extends BaseTestAppium {
    // initialize
    CheckoutPage checkoutPage;

    @BeforeMethod
    public void setUp() {
        checkoutPage = new CheckoutPage(driver);
    }

    // This test is used to verify product details
    @Severity(SeverityLevel.NORMAL)
    @Test(priority = 1, description = "Checkout Products Swag Labs App")
    @Description("Verifikasi bahwa user dapat checkout products.")
    public void checkoutTest() {
        checkoutPage.checkoutProcess("John", "Doe", "12345");
    }
}