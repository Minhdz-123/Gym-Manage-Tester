# Hướng Dẫn Quy Trình Chạy Test & Demo (Gym Management)

Tài liệu này tổng hợp các thao tác chuẩn để chạy và demo các loại hình kiểm thử trong dự án Gym Management (Backend: Spring Boot, Frontend: Vue 3, Automation: Selenium).

---

## 1. Chạy Unit Test (Kiểm thử đơn vị)

### A. Đối với Backend (Spring Boot + JUnit 5)
Backend sử dụng JUnit 5 để kiểm tra các Service và Controller.

*   **Công cụ:** IntelliJ IDEA, Maven.
*   **Thao tác trong IDE:**
    1.  Mở thư mục `src/test/java/com/example/gympool/service`.
    2.  Chuột phải vào class cần test (ví dụ: `BillServiceTest.java`).
    3.  Chọn **Run 'BillServiceTest'**.
    4.  Xem kết quả tại tab **Run** (Xanh: Pass, Đỏ: Fail).
*   **Thao tác Terminal:**
    ```bash
    cd BE/Gym-Management
    mvn test -Dtest=BillServiceTest
    ```

### B. Đối với Frontend (Vue 3 + Vite)
**Lưu ý:** Dự án hiện tại sử dụng **Vue 3**, không phải React. 

*   **Thực tế:** Hiện tại project chưa cấu hình Vitest/Jest (không có lệnh `npm test` trong `package.json`).
*   **Cách Demo:** Dự án có một view đặc biệt là `Test` (tại `src/views/Test`). Bạn có thể demo các chức năng bằng cách:
    1.  Chạy Frontend: `npm run dev`.
    2.  Truy cập vào route tương ứng (ví dụ: `/test`) để xem cách dữ liệu mockup được xử lý.

---

## 2. Chạy System Test (Kiểm thử hệ thống)
Đây là quá trình kiểm thử thủ công (Black box testing) để đảm bảo toàn bộ luồng nghiệp vụ hoạt động đúng.

*   **Chuẩn bị:**
    *   **Backend:** Chạy ứng dụng Spring Boot (Port 8080).
    *   **Frontend:** Chạy lệnh `npm run dev` (Port 5173).
    *   **Database:** Đảm bảo MySQL đang chạy và có dữ liệu mẫu.
*   **Thao tác:**
    1.  Mở trình duyệt: `http://localhost:5173`.
    2.  Thực hiện theo các kịch bản trong file **7_system.xlsx**.
    3.  **Ví dụ:** Đăng ký thành viên mới -> Kiểm tra danh sách -> Thực hiện thanh toán hóa đơn -> Kiểm tra doanh thu trong dashboard.

---

## 3. Chạy Tool Test (Automation Testing - Selenium)
Sử dụng Selenium kết hợp TestNG để tự động hóa trình duyệt.

*   **Công cụ:** Maven, Selenium WebDriver, TestNG, ExtentReports.
*   **Thao tác Terminal:**
    ```bash
    cd BE/Gym-Management
    # Chạy toàn bộ suite automation được định nghĩa trong testng.xml
    mvn test -DsuiteXmlFile=src/test/resources/testng.xml
    ```
*   **Cơ chế hoạt động:**
    *   Selenium sẽ tự động mở trình duyệt (Chrome/Edge), tự nhập liệu và click theo kịch bản.
    *   **Lưu ý:** Không chạm vào chuột/bàn phím khi trình duyệt đang tự chạy.
*   **Xem báo cáo (Report):**
    *   Sau khi chạy xong, mở file: `BE/Gym-Management/test-output/index.html` hoặc `target/surefire-reports/index.html`.
    *   Nếu có cài đặt **ExtentReports**, hãy tìm file `.html` trong thư mục `reports/` để xem biểu đồ kết quả trực quan.

---

## 4. Công cụ bổ sung (API & Performance)
Dự án của bạn còn có các file hỗ trợ test khác:
*   **API Test:** Sử dụng Postman import file `gym_management_postman.json`.
*   **Performance Test:** Sử dụng JMeter mở file `gym_performance_test.jmx`.

---

## 💡 Mẹo Demo hiệu quả:
1.  **Quay Video:** Luôn quay lại màn hình khi chạy Tool Test (Selenium) vì đôi khi demo trực tiếp có thể gặp lỗi mạng/môi trường.
2.  **Dữ liệu sạch:** Trước khi demo System Test, nên reset database hoặc sử dụng một bộ data mẫu sạch để đảm bảo các bước không bị trùng lặp.
3.  **Kiểm tra Port:** Đảm bảo Port 8080 (BE) và 5173 (FE) không bị chiếm dụng bởi ứng dụng khác.
