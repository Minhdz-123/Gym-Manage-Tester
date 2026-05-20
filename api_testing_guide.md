# Hướng dẫn Kiểm thử API với Postman & Newman

Hệ thống đã được thiết lập bộ test case chuyên nghiệp cho các API chính của Gym Management.

## 1. Cấu trúc bộ Test
- **Bộ sưu tập (Collection):** `gym_management_postman.json`
- **Môi trường (Environment):** `gym_management_env.json`

### Các kịch bản kiểm thử:
- **Auth:** Đăng nhập và tự động lưu `accessToken` cho các yêu cầu sau.
- **Members:** 
    - Lấy danh sách thành viên.
    - Tạo mới thành viên và lưu ID.
    - **Rollback:** Tự động xóa (soft delete) thành viên vừa tạo để giữ sạch dữ liệu.
- **Bills:** Kiểm tra danh sách hóa đơn.

## 2. Chạy với Newman và xuất báo cáo HTML

### Yêu cầu:
Cài đặt Node.js và Newman:
```bash
npm install -g newman
npm install -g newman-reporter-htmlextra
```

### Lệnh chạy:
Để chạy toàn bộ bộ test và xuất báo cáo HTML chuyên nghiệp, hãy sử dụng lệnh sau:

```bash
newman run gym_management_postman.json -e gym_management_env.json -r htmlextra --reporter-htmlextra-export ./API_Report.html
```

### Giải thích tham số:
- `-e`: Chỉ định tệp môi trường.
- `-r htmlextra`: Sử dụng reporter `htmlextra` để tạo giao diện báo cáo đẹp mắt.
- `--reporter-htmlextra-export`: Đường dẫn xuất tệp báo cáo.

## 3. Các điểm nổi bật trong Test Script
- **Validation:** Kiểm tra status code (200, 201, 204), cấu trúc JSON và thuộc tính bắt buộc.
- **Performance:** Đảm bảo thời gian phản hồi luôn dưới 500ms.
- **Automation:** Tự động xử lý biến môi trường (`token`, `member_id`) giữa các request.
