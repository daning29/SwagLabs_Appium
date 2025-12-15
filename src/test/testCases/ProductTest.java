package testCases;

import io.qameta.allure.*;
import main.java.config.BaseTestAppium;
import main.java.objectRepository.ProductPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * @author Daning Retno Dewi
 * testCases.ProductTest class is used to perform product actions on the swag labs app.
 */

@Epic("Swag Labs App")
@Feature("Product - Swag Labs")
@Owner("Daning Retno Dewi")
public class ProductTest extends BaseTestAppium {
    // initialize
    ProductPage productPage;

    @BeforeClass
    public void setUp() {
        productPage = new ProductPage(driver);
    }

    // This test is used to verify product details
    @Severity(SeverityLevel.NORMAL)
    @Test(priority = 1, description = "Product Swag Labs App")
    @Description("Verifikasi bahwa User dapat login ke aplikasi swag labs dengan menggunakan standard_user.")
    public void productTest() {
        productPage.addProductToCart("Sauce Labs Backpack");
        productPage.addProductToCart("Sauce Labs Fleece Jacket");
        productPage.addProductToCart("Sauce Labs Onesie");
        productPage.goToCart();
    }
}