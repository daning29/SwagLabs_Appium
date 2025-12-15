package main.java.objectRepository;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Allure;
import main.java.utils.AppiumUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.IOException;

public class LoginPage extends AppiumUtils {
    AndroidDriver driver;

    // Pembuatan Konstruktor untuk inisialisasi driver dan PageFactory
    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //****************************************************************************
    // Blok program dibawah adalah elemen-elemen yang ada pada halaman login
    //****************************************************************************
    // Ini adalah elemen input username
    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc=\"test-Username\"]")
    private WebElement inputUsername;

    // Ini adalah elemen input password
    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc=\"test-Password\"]")
    private WebElement inputPassword;

    // Ini adalah elemen tombol standar_user untuk mengisi user dan password
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"standard_user\")")
    private WebElement tapStandardUser;

    // Ini adalah elemen tombol login
    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"test-LOGIN\")")
    private WebElement tapLogin;

    //****************************************************************************
    // Blok program dibawah adalah method-method yang ada pada halaman login
    //****************************************************************************

    // Metode ini akan membuka aplikasi swag labs dengan menggunakan driver yang telah diinisialisasi
    public void startSwagLabs() throws IOException {
        Allure.step("Buka Aplikasi SwagLabs");
        takeScreenshot(driver, "Buka Aplikasi SwagLabs");
        run_app(driver, getGlobalData().getProperty("appSwagLabs"), getGlobalData().getProperty("mainSwagLabs")); //open swag labs app
    }

    // Metode ini untuk melakukan login pada aplikasi swag labs dengan menggunakan akun standard_user
    public void userLogin() {
        try{
            Allure.step("Login dengan user standard_user");
            takeScreenshot(driver, "Login dengan user standard_user");
            scrollByText(driver, "standard_user");

            explicityWait(driver).until(ExpectedConditions.elementToBeClickable(tapStandardUser));
            Allure.step("Klik tombol standard_user");
            takeScreenshot(driver, "Klik tombol standard_user");
            tapStandardUser.click();

            explicityWait(driver).until(ExpectedConditions.elementToBeClickable(tapLogin));
            Allure.step("Klik tombol LOGIN");
            takeScreenshot(driver, "Klik tombol LOGIN");
            tapLogin.click();

            Allure.step("Berhasil login Aplikasi SwagLabs dan tampil halaman produk");
            takeScreenshot(driver, "Berhasil login ke Aplikasi SwagLabs dan tampil halaman produk");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Metode ini untuk melakukan login pada aplikasi swag labs tanpa mengisi username
    public void usernameTidakDiisi() {
        try {
            explicityWait(driver).until(ExpectedConditions.elementToBeClickable(tapLogin));
            Allure.step("Klik tombol LOGIN");
            takeScreenshot(driver, "Klik tombol LOGIN");
            tapLogin.click();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Metode ini untuk melakukan login pada aplikasi swag labs tanpa mengisi password
    public void passwordTidakDiisi(String username) {
        try{
            Allure.step("Input username: " + username);
            takeScreenshot(driver, "Input username: " + username);
            inputUsername.click();
            inputUsername.sendKeys(username);
            driver.hideKeyboard();

            Allure.step("Klik tombol LOGIN");
            takeScreenshot(driver, "Klik tombol LOGIN");
            tapLogin.click();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Metode ini untuk melakukan login pada aplikasi swag labs tanpa mengisi password
    public void usernamePasswordTidakValid(String username, String password) {
        try{
            Allure.step("Input username: " + username);
            takeScreenshot(driver, "Input username: " + username);
            inputUsername.click();
            inputUsername.clear();
            inputUsername.sendKeys(username);

            Allure.step("Input password: " + password);
            takeScreenshot(driver, "Input password: " + password);
            inputPassword.click();
            inputPassword.sendKeys(password);
            driver.hideKeyboard();

            Allure.step("Klik tombol LOGIN");
            takeScreenshot(driver, "Klik tombol LOGIN");
            tapLogin.click();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}