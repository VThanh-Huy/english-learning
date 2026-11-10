# Báo cáo cá nhân — Lab Day 03

## 1. Thông tin thành viên

- Họ tên: [Họ tên của bạn]
- MSSV: [MSSV]
- Email: [Email]
- Nhóm: Group T — K5-L3B

## 2. Phần việc phụ trách

Tôi tham gia phần kiểm thử và đánh giá Research Agent, chủ yếu ở CP4. Ngoài ra, tôi cũng hỗ trợ chuẩn bị phần giới thiệu Agent và poster để nhóm sử dụng khi demo.

## 3. Đóng góp cụ thể

Trong quá trình làm bài, tôi đã thực hiện các công việc sau:

- Tích hợp các file CP4 vào dự án và kiểm tra lại cấu trúc thư mục.
- Chạy Unit Test cho tool `prepare_research_request`, kết quả 5/5 test PASS.
- Chạy kiểm tra Tool Contract, kết quả 60/60 test PASS.
- Chạy bộ Group Eval gồm 10 case bằng Gemini 3.5 Flash-Lite.
- Kiểm tra kết quả Eval: 8 case PASS và 2 case FAIL.
- Xem lại hai case lỗi G04 và G09 để tìm nguyên nhân.
- Hỗ trợ chuẩn bị nội dung Phần A và poster HTML giới thiệu Research Agent.

## 4. Bằng chứng

Các file liên quan đến công việc:

- `starter_v0/data/eval_group.json`: Bộ 10 Eval Case.
- `starter_v0/tests/test_prepare_research_request.py`: Unit Test cho tool mới.
- `starter_v0/tools/prepare_research_request/`: Code và mô tả tool.
- `starter_v0/runs/v3_cp4_B_group_gemini_20261110T231030967596.json`: Kết quả Group Eval.
- `report/team/poster.html`: Poster giới thiệu Agent.

Commit GitHub: [Điền commit hash hoặc link commit sau khi push].

### Sử dụng AI

Tôi có sử dụng ChatGPT để hỗ trợ tìm hiểu yêu cầu bài lab, chuẩn bị nội dung báo cáo, viết và kiểm tra file phục vụ CP4.

Sau khi nhận hướng dẫn, tôi tự tích hợp các file vào dự án, chạy test trên VS Code và kiểm tra kết quả trong Terminal. Tôi sử dụng kết quả chạy thật để đánh giá, không tự tạo số liệu.

## 5. Tự đánh giá

Qua bài lab này, tôi hiểu rõ hơn cách một AI Agent lựa chọn và gọi công cụ để xử lý yêu cầu của người dùng.

Tôi học được cách chạy Unit Test, đọc kết quả Eval và phân biệt lỗi của model với lỗi API.

Khó khăn lớn nhất của tôi là cấu hình môi trường và API. Khi chạy OpenRouter, tôi gặp lỗi giới hạn request. Sau đó, Gemini cũng có lúc bị quá tải. Tôi đã thử lại bằng một model Gemini khác và chạy được đầy đủ 10 Eval Case.

Kết quả cuối cùng là 8/10 case PASS. Hai lỗi còn lại liên quan đến việc xác nhận và hủy thao tác gửi Telegram. Tôi nhận ra rằng Agent không chỉ cần chọn đúng tool mà còn phải kiểm soát được những hành động có thể ảnh hưởng đến hệ thống bên ngoài.

Tôi cần tìm hiểu thêm cách viết System Prompt, thiết kế Tool Calling và cải thiện việc xử lý các trường hợp đặc biệt.
