package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CouponPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By createCouponBtn = By.xpath("//span[contains(text(),'Tạo Mã Giảm Giá')]");
    private By searchInput = By.xpath("//input[@placeholder='Tìm kiếm theo mã coupon...']");
    
    public CouponPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickCreateCoupon() {
        wait.until(ExpectedConditions.elementToBeClickable(createCouponBtn)).click();
    }

    public boolean isCouponPresent(String code) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).sendKeys(code);
        By couponRow = By.xpath("//tr[contains(., '" + code + "')]");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(couponRow));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
