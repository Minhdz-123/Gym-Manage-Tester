package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddStaffPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By fullNameInput = By.xpath("//input[@placeholder='Nhập họ tên đầy đủ']");
    private By emailInput = By.xpath("//input[@placeholder='example@gmail.com']");
    private By passwordInput = By.xpath("//input[@placeholder='Nhập mật khẩu']");
    private By phoneInput = By.xpath("//input[@placeholder='Nhập số điện thoại']");
    private By dobInput = By.xpath("//input[@type='date']");
    private By genderSelect = By.xpath("//label[contains(text(),'Giới tính')]/following-sibling::select");
    private By roleSelect = By.xpath("//label[contains(text(),'Vai trò')]/following-sibling::select");
    private By submitBtn = By.xpath("//button[text()='Thêm nhân viên']");

    public AddStaffPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillStaffForm(String name, String email, String pass, String phone, String dob, String gender, String role) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameInput)).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(pass);
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(dobInput).sendKeys(dob);
        new Select(driver.findElement(genderSelect)).selectByValue(gender);
        new Select(driver.findElement(roleSelect)).selectByValue(role);
    }

    public void submitForm() {
        driver.findElement(submitBtn).click();
    }
}
