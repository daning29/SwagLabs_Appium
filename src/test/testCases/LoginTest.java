package testCases;

import io.qameta.allure.*;
import main.java.config.BaseTestAppium;
import main.java.objectRepository.LoginPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.io.IOException;

/**
 * @author Daning Retno Dewi
 * testCases.LoginTest class is used to perform login action on the swag labs app.
 */

@Epic("Swag Labs App")
@Feature("Login - Swag Labs")
@Owner("Daning Retno Dewi")
public class LoginTest extends BaseTestAppium {
    //initialize
    LoginPage loginPage;

    @BeforeClass
    public void setUp() throws IOException {
        loginPage = new LoginPage(driver);
        loginPage.startSwagLabs();
    }

    // This test is used to login to the swag labs app with positive test case
    @Severity(SeverityLevel.NORMAL)
    @Test(priority = 1, description = "Login Swag Labs dengan username tidak diisi")
    @Description("Verifikasi bahwa user tidak dapat login ke aplikasi swag labs dengan tidak menginputkan username.")
    public void loginUsernameTidakDiisi() {
        loginPage.usernameTidakDiisi();
    }

    // This test is used to login to the swag labs app with positive test case
    @Severity(SeverityLevel.NORMAL)
    @Test(priority = 2, description = "Login Swag Labs dengan password tidak diisi")
    @Description("Verifikasi bahwa user tidak dapat login ke aplikasi swag labs dengan tidak menginputkan password.")
    public void loginPasswordTidakDiisi() {
        loginPage.passwordTidakDiisi("standard_user");
    }

    // This test is used to login to the swag labs app with positive test case
    @Severity(SeverityLevel.NORMAL)
    @Test(priority = 3, description = "Login Swag Labs dengan username dan password tidak valid")
    @Description("Verifikasi bahwa user tidak dapat login ke aplikasi swag labs dengan menginputkan username dan password tidak valid.")
    public void loginUsernamePasswordTidakValid() {
        loginPage.usernamePasswordTidakValid("problem_user", "wrong_password");
    }

    // This test is used to login to the swag labs app with positive test case
    @Severity(SeverityLevel.NORMAL)
    @Test(priority = 4, description = "Login Swag Labs App")
    @Description("Verifikasi bahwa user dapat login ke aplikasi swag labs dengan menggunakan standard_user.")
    public void loginTest() {
        loginPage.userLogin();
    }
}