package main.java.objectRepository;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Allure;
import main.java.utils.AppiumUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends AppiumUtils {
    AndroidDriver driver;

    // Pembuatan Konstruktor untuk inisialisasi driver
    public CheckoutPage (AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //****************************************************************************
    // Blok program dibawah adalah elemen-elemen yang ada pada halaman checkout
    //****************************************************************************
    // Ini adalah elemen first name
    @AndroidFindBy (uiAutomator = "new UiSelector().text(\"First Name\")")
    private WebElement inputFirstName;

    @AndroidFindBy (uiAutomator = "new UiSelector().text(\"Last Name\")")
    private WebElement inputLastName;

    @AndroidFindBy (uiAutomator = "new UiSelector().text(\"Zip/Postal Code\")")
    private WebElement inputPostalCode;

    @AndroidFindBy (uiAutomator = "new UiSelector().description(\"test-CONTINUE\")")
    private WebElement btnContinue;

    @AndroidFindBy (uiAutomator = "new UiSelector().description(\"test-BACK HOME\")")
    private WebElement btnbackHome;

    //****************************************************************************
    // Blok program dibawah adalah method-method yang ada pada halaman checkout
    //****************************************************************************
    public void checkoutProcess(String firstName, String lastName, String postalCode){
        explicityWait(driver).until(ExpectedConditions.visibilityOf(scrollByText(driver, "CHECKOUT")));
        Allure.step("Klik tombol CHECKOUT");
        takeScreenshot(driver,"Klik tombol CHECKOUT");
        scrollByText(driver, "CHECKOUT").click();

        explicityWait(driver).until(ExpectedConditions.elementToBeClickable(inputFirstName));
        Allure.step("Proses Checkout dengan data: " +
                "\nFirst Name: " + firstName +
                "\nLast Name: " + lastName +
                "\nPostal Code: " + postalCode);
        takeScreenshot(driver,"Proses Checkout dengan data: " +
                "\nFirst Name: " + firstName +
                "\nLast Name: " + lastName +
                "\nPostal Code: " + postalCode);
        inputFirstName.click();
        inputFirstName.sendKeys(firstName);
        inputLastName.click();
        inputLastName.sendKeys(lastName);
        inputPostalCode.click();
        inputPostalCode.sendKeys(postalCode);
        driver.hideKeyboard();

        explicityWait(driver).until(ExpectedConditions.elementToBeClickable(btnContinue));
        Allure.step("Klik tombol CONTINUE");
        takeScreenshot(driver,"Klik tombol CONTINUE");
        btnContinue.click();

        explicityWait(driver).until(ExpectedConditions.elementToBeClickable(scrollByText(driver, "FINISH")));
        Allure.step("Klik tombol FINISH");
        takeScreenshot(driver,"Klik tombol FINISH");
        scrollByText(driver,"FINISH").click();

        explicityWait(driver).until(ExpectedConditions.elementToBeClickable(btnbackHome));
        Allure.step("Klik tombol BACK HOME");
        takeScreenshot(driver,"Klik tombol BACK HOME");
        btnbackHome.click();
    }
}
