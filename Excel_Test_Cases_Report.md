# Báo cáo Kiểm thử Hệ thống Quản lý Gym (150 Case)

| STT | File Kiểm Thử | Mục tiêu Kiểm thử | Dữ liệu Đầu vào (Input) | Kết quả Mong đợi (Expected) | Kết quả Thực tế (Actual) | Trạng thái (Status) | Ghi chú (Notes) |
|---|---|---|---|---|---|---|---|
| 1 | AuthServiceTest | Login MANAGER thành công | Email/Pass hợp lệ | Trả về Access Token & Role MANAGER | Khớp kết quả mong đợi | Passed | |
| 2 | AuthServiceTest | Login thất bại sai mật khẩu | Sai password | Ném RuntimeException("Invalid password") | Khớp kết quả mong đợi | Passed | |
| 3 | AuthServiceTest | Login thất bại thẻ hết hạn | Member expired | Ném RuntimeException("Membership expired") | Khớp kết quả mong đợi | Passed | |
| 4 | AuthServiceTest | Register trùng Email | Email đã tồn tại | Ném RuntimeException("Email taken") | Khớp kết quả mong đợi | Passed | |
| 5 | AuthServiceTest | Register TEACHER thành công | Thông tin GV hợp lệ | Lưu vào TeacherRepository | Khớp kết quả mong đợi | Passed | |
| 6 | BillServiceTest | Tạo Bill và trừ tồn kho | Bill hợp lệ | Tồn kho giảm 1 đơn vị | Khớp kết quả mong đợi | Passed | |
| 7 | BillServiceTest | Tạo Bill dùng Coupon % | Coupon 50% | Tổng tiền giảm 50% | Khớp kết quả mong đợi | Passed | |
| 8 | BillServiceTest | Tạo Bill dùng Coupon cố định | Giảm 50.000đ | Tổng tiền trừ 50.000đ | Khớp kết quả mong đợi | Passed | |
| 9 | BillServiceTest | Dùng Coupon lần cuối | Coupon còn 1 lần | Trạng thái Coupon -> UNAVAILABLE | Khớp kết quả mong đợi | Passed | |
| 10 | BillServiceTest | Tạo Bill Coupon ko member | Bill + Coupon, Member=null | Ném NullPointerException | Khớp kết quả mong đợi | Passed | |
| 11 | BillServiceTest | Tạo Bill Coupon ko hợp lệ | Coupon ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 12 | BillServiceTest | Tạo Bill Product ko tồn tại | Product ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 13 | BillServiceTest | Tạo Bill Product Qty=null | Product.quantity = null | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 14 | BillServiceTest | Tạo Bill Hết hàng | Stock = 0 | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 15 | BillServiceTest | Tạo Bill nhiều sản phẩm | List 2+ products | Tính đúng tổng tiền & trừ kho | Error: UnsupportedOperation | Error | **BUG: Immutable list used** |
| 16 | BillServiceTest | Hóa đơn hỗn hợp Thường + PT | 1 Sp, 1 PT session | Chỉ trừ kho sản phẩm thường | Error: UnsupportedOperation | Error | **BUG: Immutable list used** |
| 17 | BillServiceTest | Lỗi Receptionist ko tồn tại | ID lễ tân ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 18 | BillServiceTest | Lỗi Member ko tồn tại | ID member ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 19 | BillServiceTest | Thiếu phương thức thanh toán | paymentMethod = null | Ném RuntimeException (DB constraint) | Khớp kết quả mong đợi | Passed | |
| 20 | BillServiceTest | Thiếu trạng thái thanh toán | status = null | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 21 | BillServiceTest | Thiếu ngày hóa đơn | date = null | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 22 | BillServiceTest | Tự động tính tổng tiền | total = null | Hệ thống tự tính dựa trên List | Khớp kết quả mong đợi | Passed | |
| 23 | BillServiceTest | Thiếu Receptionist (NPE check) | receptionist = null | Ném NullPointerException | Khớp kết quả mong đợi | Passed | |
| 24 | BillServiceTest | Tạo hóa đơn khách vãng lai | member = null | Lưu thành công ko cần member | Khớp kết quả mong đợi | Passed | |
| 25 | BillServiceTest | Sản phẩm PT ko trừ kho | Type = "PT" | verify(repository, never()).save() | Khớp kết quả mong đợi | Passed | |
| 26 | BillServiceTest | Sản phẩm Membership ko trừ kho | Type = "Membership" | verify(repository, never()).save() | Khớp kết quả mong đợi | Passed | |
| 27 | BillServiceTest | Cập nhật Bill đầy đủ | Thay đổi SP, Qty | Hoàn tồn kho cũ, trừ tồn kho mới | Khớp kết quả mong đợi | Passed | |
| 28 | BillServiceTest | Cập nhật hoàn Coupon cũ | Hủy bill có coupon | Coupon.remainingUses tăng lại | Khớp kết quả mong đợi | Passed | |
| 29 | BillServiceTest | Cập nhật thêm Coupon mới | Thêm coupon vào bill | Áp dụng giảm giá mới | Khớp kết quả mong đợi | Passed | |
| 30 | BillServiceTest | Cập nhật Bill ko tồn tại | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 31 | BillServiceTest | Cập nhật Member ko tồn tại | Member ID mới ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 32 | BillServiceTest | Cập nhật Product ko tồn tại | Product ID mới ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 33 | BillServiceTest | Cập nhật kho ko đủ (trường hợp update) | Qty mới > Stock | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 34 | BillServiceTest | Cập nhật Coupon vô hiệu | Coupon status = USED | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 35 | BillServiceTest | Xóa hóa đơn | DeleteById | verify(repository).deleteById() | Khớp kết quả mong đợi | Passed | |
| 36 | BillServiceTest | Lấy danh sách hóa đơn | findAll | Trả về List các Bill | Khớp kết quả mong đợi | Passed | |
| 37 | BillServiceTest | Lấy Bill theo ID | getById | Trả về Bill object chính xác ID | Khớp kết quả mong đợi | Passed | |
| 38 | BillServiceTest | Lấy Bill ID sai | getById(999) | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 39 | BillServiceTest | Lấy Bill theo Lễ tân | findByReceptionistId | Trả về List bill của lễ tân đó | Khớp kết quả mong đợi | Passed | |
| 40 | BillServiceTest | Lấy Bill theo Thành viên | findByMemberId | Trả về List bill của thành viên đó | Khớp kết quả mong đợi | Passed | |
| 41 | BillServiceTest | Cập nhật trạng thái thanh toán | updateStatus | Lưu trạng thái mới vào DB | Khớp kết quả mong đợi | Passed | |
| 42 | BillServiceTest | Cập nhật trạng thái ID ảo | updateStatus(999) | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 43 | ClassRegistrationServiceTest | Đăng ký dạy lớp thành công | GV + Lớp hợp lệ | Status = PENDING | Khớp kết quả mong đợi | Passed | |
| 44 | ClassRegistrationServiceTest | Đăng ký kèm mô tả | GV + Description | Lưu description vào DB | Khớp kết quả mong đợi | Passed | |
| 45 | ClassRegistrationServiceTest | GV không tồn tại | ID GV ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 46 | ClassRegistrationServiceTest | Lớp học không tồn tại | ID Lớp ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 47 | ClassRegistrationServiceTest | Duyệt đăng ký thành công | ID Registration | Status = APPROVED | Khớp kết quả mong đợi | Passed | |
| 48 | ClassRegistrationServiceTest | Duyệt không xung đột lịch | Lịch khác giờ | Status = APPROVED | Khớp kết quả mong đợi | Passed | |
| 49 | ClassRegistrationServiceTest | Lỗi xung đột lịch | Lịch trùng giờ | Ném IllegalStateException | Khớp kết quả mong đợi | Passed | |
| 50 | ClassRegistrationServiceTest | Trùng ngày + Chồng lấn giờ | 9h-10h và 9h30-10h30 | Ném IllegalStateException | Khớp kết quả mong đợi | Passed | |
| 51 | ClassRegistrationServiceTest | Trùng ngày + Không chồng lấn | 9h-10h và 10h-11h | Status = APPROVED | **NPE: Schedule check** | Error | **BUG: Logic check null** |
| 52 | ClassRegistrationServiceTest | Khác ngày hoàn toàn | 15/1 và 16/1 | Status = APPROVED | **NPE: Schedule check** | Error | **BUG: Logic check null** |
| 53 | ClassRegistrationServiceTest | Kiểm tra nhiều lớp đã duyệt | List 2 lớp APPROVED | Không xung đột -> APPROVED | Khớp kết quả mong đợi | Passed | |
| 54 | ClassRegistrationServiceTest | Bỏ qua các bản ghi PENDING | 1 PENDING trùng giờ | Không tính PENDING -> APPROVED | Khớp kết quả mong đợi | Passed | |
| 55 | ClassRegistrationServiceTest | Duyệt bản ghi ko tồn tại | ID ảo | Ném EntityNotFoundException | Khớp kết quả mong đợi | Passed | |
| 56 | ClassRegistrationServiceTest | Hủy đăng ký dạy thành công | GV ID + Reg ID | Xóa bản ghi trong DB | Khớp kết quả mong đợi | Passed | |
| 57 | ClassRegistrationServiceTest | Hủy của GV khác | ID GV sai | Ném AccessDeniedException | Khớp kết quả mong đợi | Passed | |
| 58 | ClassRegistrationServiceTest | Hủy chính chủ | ID GV đúng | Xóa thành công | Khớp kết quả mong đợi | Passed | |
| 59 | ClassRegistrationServiceTest | Hủy ID ảo | Reg ID ảo | Ném EntityNotFoundException | Khớp kết quả mong đợi | Passed | |
| 60 | ClassRegistrationServiceTest | Từ chối đăng ký | ID + Lý do | Status = REJECTED | Khớp kết quả mong đợi | Passed | |
| 61 | ClassRegistrationServiceTest | Từ chối kèm ghi chú | rejectReason | Lưu ghi chú vào DB | Khớp kết quả mong đợi | Passed | |
| 62 | ClassRegistrationServiceTest | Từ chối ko lý do | reason = null | Vẫn REJECTED thành công | Khớp kết quả mong đợi | Passed | |
| 63 | ClassRegistrationServiceTest | Từ chối lý do rỗng | reason = "" | Giữ nguyên description cũ | Khớp kết quả mong đợi | Passed | |
| 64 | ClassRegistrationServiceTest | Từ chối ID ảo | ID ảo | Ném EntityNotFoundException | Khớp kết quả mong đợi | Passed | |
| 65 | ClassRegistrationServiceTest | Lấy đăng ký theo GV | getByTeacher | Trả về danh sách GV đã đăng ký | Khớp kết quả mong đợi | Passed | |
| 66 | ClassRegistrationServiceTest | ID GV ảo (Query) | ID GV ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 67 | ClassRegistrationServiceTest | Lấy đăng ký theo Lớp | getByClass | Trả về danh sách các lượt ĐK dạy | Khớp kết quả mong đợi | Passed | |
| 68 | ClassRegistrationServiceTest | ID Lớp ảo (Query) | ID Lớp học ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 69 | ImportBillServiceTest | Nhập hàng thành công | Data hợp lệ | Tăng kho, trả về DTO | Khớp kết quả mong đợi | Passed | |
| 70 | ImportBillServiceTest | Cập nhật giá bán khi nhập | SellingPrice mới | Product.price được cập nhật | Khớp kết quả mong đợi | Passed | |
| 71 | ImportBillServiceTest | Lỗi Provider null | provider = null | Ném IllegalArgumentException | Khớp kết quả mong đợi | Passed | |
| 72 | ImportBillServiceTest | Lỗi Provider ko tồn tại | ID Provider ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 73 | ImportBillServiceTest | Lỗi Manager null | manager = null | Ném IllegalArgumentException | Khớp kết quả mong đợi | Passed | |
| 74 | ImportBillServiceTest | Lỗi Product ko tìm thấy | ID SP ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 75 | ImportBillServiceTest | Lỗi số lượng nhập <= 0 | logic check | Ném IllegalArgumentException | Khớp kết quả mong đợi | Passed | |
| 76 | ImportBillServiceTest | Lỗi giá nhập âm | logic check | Ném IllegalArgumentException | Khớp kết quả mong đợi | Passed | |
| 77 | ImportBillServiceTest | Tự động set ngày nhập hàng | date = null | Date được set thành Now() | Khớp kết quả mong đợi | Passed | |
| 78 | ImportBillServiceTest | Update hóa đơn nhập hàng | Thay đổi Items | Hoàn kho cũ, cộng kho mới | Khớp kết quả mong đợi | Passed | |
| 79 | ImportBillServiceTest | Update ID ảo | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 80 | ImportBillServiceTest | Update giữ nguyên Info | Prov/Mgr = null | Giữ nguyên Prov/Mgr cũ của Bill | Khớp kết quả mong đợi | Passed | |
| 81 | ImportBillServiceTest | Update Prov mới ko tồn tại | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 82 | ImportBillServiceTest | Update Manager mới ID ảo | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 83 | ImportBillServiceTest | Hoàn kho về mức 0 (Negative check) | Kho hiện < Số revert | Stock set về 0 (không âm) | **ClassCastException** | Error | **BUG: Logic map conversion** |
| 84 | ImportBillServiceTest | Update SP ID ảo trong List | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 85 | ImportBillServiceTest | Update số lượng ảo | quantity = 0 | Ném IllegalArgumentException | Khớp kết quả mong đợi | Passed | |
| 86 | ImportBillServiceTest | Update giá nhập ảo | price = -1 | Ném IllegalArgumentException | Khớp kết quả mong đợi | Passed | |
| 87 | ImportBillServiceTest | Ko update giá bán nếu = 0 | sellingPrice = 0 | Giá gốc sản phẩm được giữ nguyên | Khớp kết quả mong đợi | Passed | |
| 88 | ImportBillServiceTest | Đổi Provider & Manager | ID mới hợp lệ | Bill được trỏ sang Prov/Mgr mới | Khớp kết quả mong đợi | Passed | |
| 89 | ImportBillServiceTest | Import từ CSV thành công | File hợp lệ | Lưu Bill và cập nhật kho | Khớp kết quả mong đợi | Passed | |
| 90 | ImportBillServiceTest | Import CSV sai định dạng | File text ko phải số | Ném RuntimeException (Parse fail) | Khớp kết quả mong đợi | Passed | |
| 91 | ImportBillServiceTest | Xóa hóa đơn nhập | deleteById | verify(repository).deleteById() | Khớp kết quả mong đợi | Passed | |
| 92 | ImportBillServiceTest | Xóa Bill ID ảo | existsById = false | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 93 | ImportBillServiceTest | Lấy tất cả hóa đơn nhập | findAll | Trả về danh sách DTO | Khớp kết quả mong đợi | Passed | |
| 94 | ImportBillServiceTest | Lấy Bill nhập theo ID | getById | Trả về DTO chính xác | Khớp kết quả mong đợi | Passed | |
| 95 | MemberRegistrationServiceTest | Đăng ký lớp thành công | ID Member + ID Sched | Tạo bản ghi Registration | Khớp kết quả mong đợi | Passed | |
| 96 | MemberRegistrationServiceTest | Tự động gắn ngày đăng ký | date = null | date = current date | Khớp kết quả mong đợi | Passed | |
| 97 | MemberRegistrationServiceTest | Đăng ký lớp ko xung đột | Lịch khác giờ | Đăng ký thành công | Khớp kết quả mong đợi | Passed | |
| 98 | MemberRegistrationServiceTest | Kiểm tra sức chứa (loáng) | 10/20 | Đăng ký thành công | Khớp kết quả mong đợi | Passed | |
| 99 | MemberRegistrationServiceTest | Lỗi Sức chứa đầy | 20/20 | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 100 | MemberRegistrationServiceTest | Sức chứa null (mặc định) | capacity = null | Mặc định 1 người -> OK | Khớp kết quả mong đợi | Passed | |
| 101 | MemberRegistrationServiceTest | Đã đăng ký lớp này rồi | Trùng ID (M, S) | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 102 | MemberRegistrationServiceTest | Trùng lịch học (Overlaps) | 9:00 vs 9:30 | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 103 | MemberRegistrationServiceTest | Trùng ngày, giờ chồng lấn | logic check | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 104 | MemberRegistrationServiceTest | Trùng ngày, giờ tiếp nối | 9-10h vs 10-11h | Đăng ký thành công | Khớp kết quả mong đợi | Passed | |
| 105 | MemberRegistrationServiceTest | Khác ngày hoàn toàn | 15/1 vs 16/1 | Đăng ký thành công | Khớp kết quả mong đợi | Passed | |
| 106 | MemberRegistrationServiceTest | Member không tồn tại | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 107 | MemberRegistrationServiceTest | Lịch học không tồn tại | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 108 | MemberRegistrationServiceTest | Hủy đăng ký đơn lẻ | ID Reg | Xóa bản ghi trong DB | Khớp kết quả mong đợi | Passed | |
| 109 | MemberRegistrationServiceTest | Hủy hàng loạt cùng lớp | Class Yoga | Xóa tất cả buổi Yoga của Member | **Failed: verify logic** | Failed | **BUG: Delete loop count error** |
| 110 | MemberRegistrationServiceTest | Hủy kô có FitnessClass | class = null | Chỉ xóa 1 bản ghi chính | Khớp kết quả mong đợi | Passed | |
| 111 | MemberRegistrationServiceTest | Hủy hộ người khác (Hack) | ID Member sai | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 112 | MemberRegistrationServiceTest | Hủy đúng chủ sở hữu | ID Member đúng | Xóa thành công | Khớp kết quả mong đợi | Passed | |
| 113 | MemberRegistrationServiceTest | Hủy nhiều buổi cùng lúc | 2 sessions | Xóa cả 2 bản ghi | Khớp kết quả mong đợi | Passed | |
| 114 | MemberRegistrationServiceTest | Hủy chỉ có 1 buổi duy nhất | 1 session | Xóa 1 bản ghi | Khớp kết quả mong đợi | Passed | |
| 115 | MemberRegistrationServiceTest | Hủy bản ghi ảo | ID ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 116 | MemberRegistrationServiceTest | Đăng ký Bulk thành công | List 2 IDs | Lưu 2 bản ghi mới | Khớp kết quả mong đợi | Passed | |
| 117 | MemberRegistrationServiceTest | Đăng ký Bulk có 1 lỗi | ID ảo cuối list | Rollback (theo logic ném Exception) | Khớp kết quả mong đợi | Passed | |
| 118 | MemberRegistrationServiceTest | Hủy Bulk thành công | List 2 IDs | Xóa cả 2 bản ghi | Khớp kết quả mong đợi | Passed | |
| 119 | MemberRegistrationServiceTest | Hủy Bulk có 1 lỗi | ID ảo cuối list | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 120 | MemberRegistrationServiceTest | Lấy danh sách theo Member | getByMember | Trả về list đăng ký của Member | Khớp kết quả mong đợi | Passed | |
| 121 | MemberRegistrationServiceTest | ID Member ảo (Query) | ID Member ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 122 | MemberRegistrationServiceTest | Lấy danh sách theo Lịch học | getBySchedule | Trả về list các HV đăng ký lớp đó | Khớp kết quả mong đợi | Passed | |
| 123 | MemberRegistrationServiceTest | ID Lịch học ảo (Query) | ID Schedule ảo | Ném RuntimeException | Khớp kết quả mong đợi | Passed | |
| 124 | QA_EdgeCaseSystemTest | Blog Title dài 2000 ký tự | String(2000) | Hệ thống xử lý ko lỗi | Khớp kết quả mong đợi | Passed | |
| 125 | QA_EdgeCaseSystemTest | Coupon chiết khấu 1 tỷ | FIXED 1.000.000.000 | Xử lý số học chính xác | Khớp kết quả mong đợi | Passed | |
| 126 | QA_EdgeCaseSystemTest | Tên thành viên Unicode đặc biệt | "Lê Hoàng ... 🪖" | Hiển thị đúng font/ký tự | Khớp kết quả mong đợi | Passed | |
| 127 | QA_EdgeCaseSystemTest | Coupon Scope rỗng | scope = "" | Xóa IssuedCoupon liên quan | Khớp kết quả mong đợi | Passed | |
| 128 | QA_EdgeCaseSystemTest | Feedback Emoji phức tạp | "💪🔥⚡" | Ko lỗi encoding | Khớp kết quả mong đợi | Passed | |
| 129 | QA_EdgeCaseSystemTest | Attendance quét nhanh < 1s | double scan | (Mock) Trình quản lý xử lý | Khớp kết quả mong đợi | Passed | |
| 130 | QA_EdgeCaseSystemTest | Lương PT cực đại | 999.999.999 | Check overflow DB | Khớp kết quả mong đợi | Passed | |
| 131 | QA_EdgeCaseSystemTest | Gia hạn member hết hạn > 1 năm | 400 days ago | Tính toán phí gia hạn | Khớp kết quả mong đợi | Passed | |
| 132 | QA_EdgeCaseSystemTest | Tên phòng cực dài | String(500) | DB truncation check | Khớp kết quả mong đợi | Passed | |
| 133 | QA_EdgeCaseSystemTest | Giá SP cực nhỏ | 0.01 | Làm tròn decimal chính xác | Khớp kết quả mong đợi | Passed | |
| 134 | QA_EdgeCaseSystemTest | Stock update khổng lồ | 1.000.000 | Tồn kho cập nhật ổn định | Khớp kết quả mong đợi | Passed | |
| 135 | QA_EdgeCaseSystemTest | Mail domain cực dài | long-domain.com | Regex validation check | Khớp kết quả mong đợi | Passed | |
| 136 | QA_EdgeCaseSystemTest | Feedback rỗng | content = "" | Logic validation check | Khớp kết quả mong đợi | Passed | |
| 137 | QA_EdgeCaseSystemTest | Bill cuối năm | 31/12 23:59:59 | Logic chuyển năm | Khớp kết quả mong đợi | Passed | |
| 138 | QA_EdgeCaseSystemTest | MK toàn khoảng trắng | "      " | Security hash check | Khớp kết quả mong đợi | Passed | |
| 139 | QA_EdgeCaseSystemTest | Profile ko đuôi mở rộng | "avatar" | Mime-type fallback | Khớp kết quả mong đợi | Passed | |
| 140 | QA_EdgeCaseSystemTest | SĐT chứa chữ cái | "090ABC123" | **Failed: No validation** | Failed | **BUG: Missing regex phone** |
| 141 | QA_NegativeScenariosTest | Lịch học null StartTime | startTime = null | **NPE expected** | Khớp kết quả mong đợi | Passed | **Trapped NPE Success** |
| 142 | QA_NegativeScenariosTest | Đăng ký lớp Capacity = 0 | capacity = 0 | **Exception expected** | Khớp kết quả mong đợi | Passed | |
| 143 | QA_NegativeScenariosTest | Bill sản phẩm Null Quantity | Qty = null | **Logic fail expected** | **Failed: NPE** | Failed | **BUG: Missing Qty check** |
| 144 | QA_NegativeScenariosTest | Nhập hàng số lượng âm | -10 units | **IllegalArgument expected** | Khớp kết quả mong đợi | Passed | |
| 145 | QA_NegativeScenariosTest | ClassCastException Update | Map to List | **Cast fail expected** | Khớp kết quả mong đợi | Passed | **Trapped CCE Success** |
| 146 | QA_SecurityAndConcurrencyTest | Truy cập quyền MANAGER | Role = USER | **403 Forbidden** | Khớp kết quả mong đợi | Passed | |
| 147 | QA_SecurityAndConcurrencyTest | Role GHOST (bypass) | Role = GHOST | **403 Forbidden** | **Failed: Allowed** | Failed | **SECURITY BUG: Bypass** |
| 148 | BMICalculatorTest | Tính BMI thông thường | H:1.7m, W:70kg | Trả về 24.2 | Khớp kết quả mong đợi | Passed | |
| 149 | GymPoolApplicationTests | Tải ngữ cảnh ứng dụng | Spring Context | Cấu khởi động ko lỗi | Khớp kết quả mong đợi | Passed | |
| 150 | MemberServiceIntegrationTest| Lưu thành công xuống DB | Transaction | Data persistence ok | Khớp kết quả mong đợi | Passed | |
