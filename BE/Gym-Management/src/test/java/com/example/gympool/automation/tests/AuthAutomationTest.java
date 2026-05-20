package com.example.gympool.automation.tests;

import com.example.gympool.automation.pages.LoginPage;
import com.example.gympool.automation.utils.DatabaseUtils;
import com.example.gympool.automation.utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AuthAutomationTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws IOException {
        String path = "src/test/resources/testdata.xlsx";
        return ExcelUtils.getTableArray(path, "Login");
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String email, String password, String expectedUrlPart) {
        test = extent.createTest("Login Test - " + email);
        LoginPage loginPage = new LoginPage(driver);

        test.info("Attempting login for: " + email);
        loginPage.login(email, password);

        // Verification via URL redirection (more robust than toast for generic test data)
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
            .until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains(expectedUrlPart));
            
        Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrlPart), 
            "Login redirection failed. Expected part: " + expectedUrlPart);

        // JDBC Verification
        test.info("Verifying user existence in Database for email: " + email);
        List<Map<String, Object>> dbResults = DatabaseUtils.executeQuery(
            "SELECT * FROM users WHERE email = '" + email + "'"
        );
        
        Assert.assertFalse(dbResults.isEmpty(), "User not found in DB");
        test.pass("Login verified via UI Redirection and Database");
    }
}
