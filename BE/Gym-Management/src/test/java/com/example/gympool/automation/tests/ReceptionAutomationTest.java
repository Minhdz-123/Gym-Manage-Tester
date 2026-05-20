package com.example.gympool.automation.tests;

import com.example.gympool.automation.pages.LoginPage;
import com.example.gympool.automation.pages.ReceptionHeaderPage;
import com.example.gympool.automation.pages.SalesCheckoutPage;
import com.example.gympool.automation.pages.SalesSelectPage;
import com.example.gympool.automation.utils.DatabaseUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class ReceptionAutomationTest extends BaseTest {

    @Test
    public void testProductSaleAndVerifyDB() {
        test = extent.createTest("Reception - Product Sale Test");
        LoginPage loginPage = new LoginPage(driver);
        ReceptionHeaderPage header = new ReceptionHeaderPage(driver);
        SalesSelectPage salesSelectPage = new SalesSelectPage(driver);
        SalesCheckoutPage checkoutPage = new SalesCheckoutPage(driver);

        test.info("Logging in as Receptionist");
        loginPage.login("reception@gmail.com", "123456");

        test.info("Navigating to Sales");
        header.goToSales();

        test.info("Selecting a product and checking out");
        salesSelectPage.selectTab("product");
        salesSelectPage.addFirstItemToCart();
        salesSelectPage.clickCheckout();

        test.info("Completing cash payment");
        checkoutPage.selectCashPayment();
        checkoutPage.clickConfirm();

        Assert.assertTrue(checkoutPage.isPaymentSuccessful(), "Payment was not successful in UI");

        test.info("Verifying Bill in Database");
        // We look for the latest bill for the receptionist
        List<Map<String, Object>> bills = DatabaseUtils.executeQuery(
            "SELECT b.id, b.total_price FROM bills b " +
            "JOIN users u ON b.receptionist_id = u.id " +
            "WHERE u.email = 'reception@gmail.com' " +
            "ORDER BY b.date DESC LIMIT 1"
        );

        Assert.assertFalse(bills.isEmpty(), "No bill found in database for receptionist");
        test.pass("Reception product sale flow verified via UI and Database");
    }
}
