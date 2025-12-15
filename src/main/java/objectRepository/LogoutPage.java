package main.java.objectRepository;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Allure;
import main.java.utils.AppiumUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LogoutPage extends AppiumUtils {
    AndroidDriver driver;

    // Pembuatan Konstruktor untuk inisialisasi driver
    public LogoutPage (AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //****************************************************************************
    // Blok program dibawah adalah elemen-elemen yang ada pada halaman logout
    //****************************************************************************
    // Ini adalah elemen tombol side menu
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"test-Menu\"]")
    private WebElement btnSideMenu;

    // Ini adalah elemen tombol logout
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"test-LOGOUT\"]")
    private WebElement btnLogout;

    //****************************************************************************
    // Blok program dibawah adalah method-method yang ada pada halaman logout
    //****************************************************************************

    public void userLogout(){
        explicityWait(driver).until(ExpectedConditions.elementToBeClickable(btnSideMenu));
        Allure.step("Klik side menu");
        takeScreenshot(driver, "Klik side menu");
        btnSideMenu.click();

        explicityWait(driver).until(ExpectedConditions.elementToBeClickable(btnLogout));
        Allure.step("Klik button logout");
        takeScreenshot(driver, "Klik button logout");
        btnLogout.click();

        Allure.step("Berhasil logout dari aplikasi dan tampil halaman login");
        takeScreenshot(driver, "Berhasil logout dari aplikasi dan tampil halaman login");
    }
}