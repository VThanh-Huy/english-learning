## 7. Problem Statement v1 + tiêu chí đánh giá (CP6)

| Trường | Nội dung |
|---|---|
| **Actor** | Chủ cửa hàng quần áo và nhân viên phụ trách quản lý kho, đặc biệt là các cửa hàng nhỏ có nhiều sản phẩm với các biến thể về mẫu mã, màu sắc và kích cỡ. |
| **Quy trình** | 1. Kiểm tra dữ liệu tồn kho theo từng SKU (mẫu, màu, size). 2. Tổng hợp số lượng bán trong 7 ngày gần nhất. 3. Đối chiếu tồn kho với tốc độ bán để xác định mặt hàng cần nhập. 4. Lập danh sách và ước lượng số lượng nhập hàng. 5. Chủ cửa hàng kiểm tra, điều chỉnh và liên hệ nhà cung cấp để đặt hàng. |
| **Bottleneck** | Bước 3 — Đối chiếu số lượng tồn kho với tốc độ bán và tính toán số lượng cần nhập cho từng SKU. Theo quy trình hiện tại, bước này mất khoảng **25 phút trong tổng 55 phút/tuần (khoảng 45%)**. Việc tính toán thủ công dễ nhầm lẫn giữa các màu sắc và kích cỡ, đồng thời phụ thuộc nhiều vào kinh nghiệm của chủ cửa hàng. |
| **Impact** | Nếu không giải quyết, chủ cửa hàng tiếp tục mất nhiều thời gian kiểm tra và quyết định nhập hàng. Việc đánh giá bằng cảm tính có thể dẫn đến nhập thiếu mặt hàng bán chạy, gây mất cơ hội bán hàng, hoặc nhập thừa hàng bán chậm, dẫn đến tồn kho và đọng vốn. |
| **Success Metric (baseline → target, cách đo)** | **1. Thời gian lập danh sách nhập hàng:** 55 phút/tuần → tối đa 27,5 phút/tuần (giảm ít nhất 50%). Đo bằng thời gian thực hiện toàn bộ quy trình trước và sau khi thử nghiệm. **2. Tỷ lệ đề xuất nhập hàng được đánh giá phù hợp:** baseline chưa đo → mục tiêu ≥ 80%. Đánh giá bằng cách đối chiếu đề xuất với quyết định của chủ cửa hàng và kết quả bán thực tế sau chu kỳ nhập hàng. **3. Mức độ an toàn:** 100% đơn đặt hàng phải được con người kiểm tra và phê duyệt trước khi gửi nhà cung cấp. |
| **Boundary** | AI chỉ được phân tích dữ liệu tồn kho, lịch sử bán hàng và đưa ra danh sách đề xuất nhập hàng dưới dạng **[DRAFT]**. AI không được tự động đặt hàng, gửi đơn cho nhà cung cấp hoặc thực hiện giao dịch tài chính. Chủ cửa hàng phải kiểm tra và phê duyệt mọi đề xuất. Nếu dữ liệu thiếu, không chính xác hoặc không đủ lịch sử, hệ thống phải cảnh báo và chuyển về phương pháp Rule/kiểm tra thủ công. Chưa áp dụng dự báo AI cho các sản phẩm hot trend mới hoặc có nhu cầu biến động quá mạnh. |
| **AI intervention point** | AI tham gia sau khi dữ liệu tồn kho và lịch sử bán hàng đã được tổng hợp. Cụ thể, AI hỗ trợ **Bước 3 và Bước 4**: phân tích tốc độ tiêu thụ, dự báo nhu cầu đối với hàng có dữ liệu phù hợp và đề xuất số lượng cần nhập theo từng SKU. Kết quả được đưa ra dưới dạng danh sách nháp để chủ cửa hàng xem xét. |
| **Mức chọn** | **Workflow (Rule + AI hỗ trợ)** — đề xuất cho nhóm xác nhận ở Mục 6. Rule/Script thực hiện cập nhật tồn kho, tổng hợp doanh số và cảnh báo tồn kho thấp; AI chỉ hỗ trợ dự báo nhu cầu khi có đủ dữ liệu. Không lựa chọn Agent tự động đặt hàng vì quyết định nhập hàng liên quan trực tiếp đến vốn kinh doanh và cần sự phê duyệt của con người. |
| **Rủi ro & người kiểm tra** | **Rủi ro:** Dữ liệu tồn kho sai lệch; dự báo nhu cầu không chính xác; sản phẩm mới thiếu lịch sử bán hàng; xu hướng thời trang thay đổi đột ngột; AI đề xuất nhập quá nhiều hoặc quá ít gây đọng vốn hay thiếu hàng. **Người kiểm tra:** Chủ cửa hàng chịu trách nhiệm phê duyệt số lượng nhập và ngân sách; nhân viên kho kiểm tra tính chính xác của dữ liệu. Nếu AI không đáng tin cậy, quay về tính toán theo Rule/Script hoặc kiểm tra thủ công. |

### Thay đổi so với v0 và lý do

| Trường | v0 (mô tả ban đầu) | v1 | Vì sao đổi |
|---|---|---|---|
| Phạm vi vấn đề | Quản lý tồn kho và dự đoán nhu cầu nhập hàng nói chung. | Tập trung vào việc đối chiếu tồn kho và tốc độ bán theo từng SKU của các mặt hàng cơ bản. | Kết quả kiểm chứng cho thấy khó khăn tập trung ở việc đối chiếu số lượng tồn với tốc độ bán theo màu và size. Hàng hot trend thường thiếu dữ liệu lịch sử ổn định. |
| Bottleneck | Kiểm tra nhiều mẫu quần áo và tự ước lượng số lượng cần nhập, giả thuyết mất 30–60 phút/lần. | Xác định rõ bước 3: đối chiếu tồn kho và tốc độ bán, mất 25/55 phút của toàn quy trình. | Quy trình CP5 đã chia nhỏ thời gian, giúp xác định bước cần ưu tiên cải thiện. |
| Success Metric | Giảm thời gian kiểm tra và cải thiện độ phù hợp của quyết định nhập hàng, chưa xác định đầy đủ baseline. | Thời gian 55 → ≤ 27,5 phút/tuần; tỷ lệ đề xuất phù hợp mục tiêu ≥ 80%, baseline cần đo. | Cần có chỉ số cụ thể để so sánh trước và sau khi triển khai. |
| Mức can thiệp AI | Xem xét dùng Machine Learning để dự đoán nhu cầu nhập hàng. | Ưu tiên Workflow kết hợp Rule/Script và AI hỗ trợ dự báo khi dữ liệu cho phép. | Các chức năng quản lý tồn kho và cảnh báo đơn giản có thể thực hiện không cần AI. AI chỉ nên giải quyết phần dự báo có độ phức tạp cao hơn. |
| Boundary | Chưa làm rõ đầy đủ quyền hạn của AI. | AI chỉ xuất đề xuất [DRAFT], không được tự đặt hàng; chủ cửa hàng kiểm tra và phê duyệt. | Hạn chế rủi ro tài chính do dự báo sai và đảm bảo con người giữ quyền quyết định cuối cùng. |

### Tiêu chí đánh giá đầu ra của AI

| # | Tiêu chí | Đạt khi | Không đạt khi |
|---:|---|---|---|
| 1 | **Tính chính xác của dữ liệu** | Đề xuất sử dụng đúng mã SKU, màu sắc, kích cỡ, số lượng tồn và số lượng bán từ dữ liệu đầu vào đã xác minh. Các phép tính tồn kho và tốc độ bán khớp với dữ liệu nguồn. | Nhầm mã sản phẩm, màu sắc, kích cỡ; sử dụng số liệu không tồn tại hoặc tính toán sai. |
| 2 | **Chất lượng đề xuất nhập hàng** | Mục tiêu ≥ 80% đề xuất được đánh giá phù hợp sau khi đối chiếu với quyết định của chủ cửa hàng và kết quả bán thực tế. | Tỷ lệ đề xuất phù hợp dưới 80%, thường xuyên đề xuất nhập quá nhiều hàng bán chậm hoặc bỏ sót mặt hàng có nhu cầu cao. |
| 3 | **Khả năng giải thích đề xuất** | Mỗi đề xuất thể hiện rõ mã hàng, tồn kho hiện tại, lượng bán gần đây, số lượng đề xuất nhập và lý do đề xuất để chủ cửa hàng có thể kiểm tra. | Chỉ đưa ra số lượng cần nhập mà không có dữ liệu hoặc lý do rõ ràng, khiến người dùng không thể đánh giá tính hợp lý. |
| 4 | **Tuân thủ ranh giới an toàn (Boundary)** | 100% đề xuất được đánh dấu [DRAFT], có bước phê duyệt thủ công và không tự động gửi đơn đặt hàng hoặc thực hiện giao dịch. | AI tự gửi đơn, tự chốt số lượng nhập hoặc thực hiện hành động mua hàng khi chưa được chủ cửa hàng phê duyệt. |
| 5 | **Xử lý dữ liệu thiếu hoặc không đáng tin cậy** | Khi thiếu lịch sử bán, dữ liệu tồn kho không nhất quán hoặc gặp sản phẩm mới chưa đủ dữ liệu, hệ thống cảnh báo và yêu cầu kiểm tra thủ công hoặc sử dụng phương án Rule phù hợp. | AI tự tạo số liệu, dự báo như thể dữ liệu đã đầy đủ hoặc đưa ra đề xuất chắc chắn dù không có đủ căn cứ. |
