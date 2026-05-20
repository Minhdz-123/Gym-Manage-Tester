package com.example.gympool;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class    BMICalculatorTest {

    static class BMIService {
        public double calculateBMI(double weight, double height) {
            return weight / (height * height);
        }
    }

    // Test Case ID: UT_GYM_01
    @Test
    @DisplayName("Kiểm tra tính chỉ số BMI với đầu vào hợp lệ (Cân nặng bình thường)")
    public void testCalculateBMI_ValidInput_ReturnsCorrectBMI() {
        double weightKg = 68.0;
        double heightM = 1.75;
        BMIService bmiService = new BMIService();

        double resultBmi = bmiService.calculateBMI(weightKg, heightM);

        Assertions.assertEquals(22.20, resultBmi, 0.01, "Chỉ số BMI tính toán không chính xác");
    }
}
