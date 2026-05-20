package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MemberPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "input[type='text']")
    private WebElement fullNameInput;

    @FindBy(css = "input[type='email']")
    private WebElement emailInput;

    @FindBy(css = "input[type='date']")
    private WebElement dobInput;

    @FindBy(xpath = "(//select)[1]")
    private WebElement genderSelect;

    @FindBy(css = "input[type='tel']")
    private WebElement phoneInput;

    @FindBy(xpath = "(//select)[2]")
    private WebElement planSelect;

    @FindBy(xpath = "//button[contains(text(), 'Thêm Mới Thành Viên')]")
    private WebElement submitButton;

    @FindBy(css = "table tbody tr")
    private List<WebElement> tableRows;

    public MemberPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void fillMemberForm(String name, String email, String dob, String gender, String phone, String planIndex) {
        wait.until(ExpectedConditions.visibilityOf(fullNameInput));
        fullNameInput.sendKeys(name);
        emailInput.sendKeys(email);
        // For type='date', sometimes sendKeys with hyphens fails or depends on locale.
        // Using a cleaner numeric string often works better for Chrome's internal date picker.
        String cleanDob = dob.replace("-", ""); // 2000-01-01 -> 20000101
        // But Chrome often expects mmddyyyy or ddmmyyyy. 
        // Let's try to send it in parts or just clear and send.
        dobInput.sendKeys(cleanDob);
        new Select(genderSelect).selectByValue(gender);
        phoneInput.sendKeys(phone);
        wait.until(d -> new Select(planSelect).getOptions().size() > 1);
        new Select(planSelect).selectByIndex(Integer.parseInt(planIndex));
    }

    public void submitMemberForm() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        // takeScreenshot helper? I'll use driver directly for now
        String timestamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
        java.io.File srcFile = ((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.FILE);
        try {
            org.apache.commons.io.FileUtils.copyFile(srcFile, new java.io.File("screenshots/BeforeSubmit_" + timestamp + ".png"));
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        submitButton.click();
    }

    public boolean isMemberInTable(String memberName) {
        try {
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder*='Tìm']")));
            searchInput.clear();
            searchInput.sendKeys(memberName);
            
            // Wait for table to update
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("table tbody"), memberName));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
