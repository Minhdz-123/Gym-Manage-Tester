package com.example.gympool.automation.tests;

import com.example.gympool.automation.pages.LoginPage;
import com.example.gympool.automation.pages.MemberPage;
import com.example.gympool.automation.utils.ExcelUtils;
import com.example.gympool.automation.utils.TestListener;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class GymAutomationTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        // Path to your excel file
        return ExcelUtils.getTestData("src/test/resources/testdata.xlsx", "Login");
    }

    @DataProvider(name = "memberData")
    public Object[][] getMemberData() {
        return ExcelUtils.getTestData("src/test/resources/testdata.xlsx", "Members");
    }

    /**
     * Test Login tích hợp Kiểm tra Database (End-to-End Test)
     * - Module 1: Quản lý Hội viên & Xác thực
     */
    @Test(dataProvider = "loginData")
    public void testLogin(String email, String password, String expectedUrlPart) {
        test = extent.createTest("Login Test - " + email);
        LoginPage loginPage = new LoginPage(driver);

        test.info("Bắt đầu thử đăng nhập với email: " + email);
        loginPage.login(email, password);

        // [UI Verification] Kiểm tra chuyển hướng trên giao diện (Happy Case)
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
            .until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains(expectedUrlPart));
            
        Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrlPart), 
            "Lỗi: Không chuyển hướng đến trang mong đợi. Thực tế: " + driver.getCurrentUrl());

        // [DB Verification] Truy vấn trực tiếp vào Database để xác nhận user thực sự tồn tại
        // Đây là bước kiểm tra tính toàn vẹn dữ liệu (Data Integrity Check)
        test.info("Đang kiểm tra dữ liệu trong Database cho email: " + email);
        List<Map<String, Object>> dbResults = DatabaseUtils.executeQuery(
            "SELECT * FROM users WHERE email = '" + email + "'"
        );
        
        Assert.assertFalse(dbResults.isEmpty(), "Lỗi: Không tìm thấy người dùng này trong Database");
        test.pass("Kết quả: Đăng nhập thành công trên cả UI và Database (Happy Case Verified)");
    }

    /**
     * Kịch bản Test Thêm Hội viên mới (Happy Case)
     * - Luồng đi: Login (Lễ tân) -> Vào trang Quản lý -> Điền Form -> Lưu -> Kiểm tra danh sách.
     */
    @Test(dataProvider = "memberData")
    public void testAddMember(String name, String email, String dob, String gender, String phone, String planIndex) {
        // [Data Setup] Tạo email duy nhất để tránh lỗi trùng lặp dữ liệu (Data Integrity)
        String uniqueEmail = "sel." + System.currentTimeMillis() + "@gmail.com";
        
        // [Pre-condition] Phải đăng nhập với quyền Lễ tân (Receptionist) mới có quyền thêm hội viên
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("reception01@gmail.com", "123456");
        
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
            .until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("reception"));

        // [Action] Điều hướng trực tiếp đến trang thêm hội viên và điền Form
        driver.get("http://localhost:5173/reception/add-membership");
        
        MemberPage memberPage = new MemberPage(driver);
        memberPage.fillMemberForm(name, uniqueEmail, dob, gender, phone, planIndex);
        memberPage.submitMemberForm();
        
        // [Verification/Happy Case Check] Sau khi thêm thành công, quay lại danh sách để kiểm tra tên hội viên có xuất hiện không
        driver.get("http://localhost:5173/reception/customer-management");
        Assert.assertTrue(memberPage.isMemberInTable(name), 
            "New member '" + name + "' not found in the table.");
    }
}
