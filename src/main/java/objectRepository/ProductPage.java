package main.java.objectRepository;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Allure;
import main.java.utils.AppiumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends AppiumUtils {
    AndroidDriver driver;

    // Pembuatan Konstruktor untuk inisialisasi driver
    public ProductPage (AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //****************************************************************************
    // Blok program dibawah adalah elemen-elemen yang ada pada halaman product
    //****************************************************************************
    // Ini adalah elemen tombol ADD TO CART
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"ADD TO CART\")")
    private WebElement addToCartButton;

//    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"ADD TO CART\"])[2]")

    // Ini adalah elemen tombol BACK TO PRODUCTS
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"BACK TO PRODUCTS\")")
    private WebElement backToProductsButton;

    // Ini adalah elemen tombol CART
    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"test-Cart\")")
    private WebElement cartButton;

    //****************************************************************************
    // Blok program dibawah adalah method-method yang ada pada halaman product
    //****************************************************************************

    // Metode ini untuk menambahkan produk ke keranjang
    public void addProductToCart(String productName) {
        explicityWait(driver).until(ExpectedConditions.visibilityOf(scrollByText(driver, productName)));
        Allure.step("Menambahkan produk ke keranjang: " + productName);
        takeScreenshot(driver, "Menambahkan produk ke keranjang: " + productName);
        scrollByText(driver, productName);
        addToCartButton.click();

        Allure.step("Klik tombol ADD TO CART");
        takeScreenshot(driver, "Klik tombol ADD TO CART");
    }

    // Metode ini untuk pergi ke halaman keranjang
    public void goToCart() {
        try{
            explicityWait(driver).until(ExpectedConditions.elementToBeClickable(cartButton));
            Allure.step("Pergi ke halaman keranjang");
            takeScreenshot(driver, "Pergi ke halaman keranjang");
            cartButton.click();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}