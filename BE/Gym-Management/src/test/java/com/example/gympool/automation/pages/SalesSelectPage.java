package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SalesSelectPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By productTab = By.xpath("//button[contains(.,'Sản phẩm')]");
    private By serviceTab = By.xpath("//button[contains(.,'Dịch vụ')]");
    private By productCards = By.cssSelector(".grid > div");
    private By cartItems = By.cssSelector(".col-span-4 .overflow-y-auto > div");
    private By checkoutBtn = By.xpath("//button[contains(text(),'Thanh toán ngay')]");

    public SalesSelectPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectTab(String tabName) {
        if (tabName.equalsIgnoreCase("product")) {
            wait.until(ExpectedConditions.elementToBeClickable(productTab)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(serviceTab)).click();
        }
    }

    public void addFirstItemToCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
        List<WebElement> cards = driver.findElements(productCards);
        if (!cards.isEmpty()) {
            cards.get(0).click();
        }
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
    }
}
