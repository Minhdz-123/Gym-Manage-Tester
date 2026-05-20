package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddCouponPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By codeInput = By.xpath("//input[@placeholder='vd: SUMMER2025']");
    private By discountTypeSelect = By.xpath("//div[contains(., 'Loại Giảm Giá')]/div/select");
    private By discountValueInput = By.xpath("//div[contains(., 'Giá Trị Giảm')]/div/input");
    private By statusSelect = By.xpath("//div[contains(., 'Trạng Thái')]/div/select");
    private By startDateInput = By.xpath("//div[contains(., 'Ngày Bắt Đầu')]/div/input");
    private By endDateInput = By.xpath("//div[contains(., 'Ngày Kết Thúc')]/div/input");
    private By totalUsesInput = By.xpath("//div[contains(., 'Số Lần Sử Dụng/Thành Viên')]/div/input");
    private By tierRadio = By.xpath("//input[@value='tier']");
    private By tierSelect = By.xpath("//div[contains(., 'Chọn Hạng')]/select");
    private By submitBtn = By.xpath("//button[contains(text(),'Tạo Mã Giảm Giá')]");

    public AddCouponPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillCouponForm(String code, String type, String value, String startDate, String endDate, String uses, String tier) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(codeInput)).sendKeys(code);
        new Select(driver.findElement(discountTypeSelect)).selectByValue(type);
        driver.findElement(discountValueInput).sendKeys(value);
        driver.findElement(startDateInput).sendKeys(startDate);
        driver.findElement(endDateInput).sendKeys(endDate);
        driver.findElement(totalUsesInput).clear();
        driver.findElement(totalUsesInput).sendKeys(uses);
        
        driver.findElement(tierRadio).click();
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(tierSelect))).selectByVisibleText(tier);
    }

    public void submitForm() {
        driver.findElement(submitBtn).click();
    }
}
