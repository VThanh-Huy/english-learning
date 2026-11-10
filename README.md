# CP4 — B3. Team Eval Cases (bản nháp điền vào group_report.md)

> **Trạng thái:** 10 case đã thiết kế; chưa chạy `--suite group` bằng API thật. Cột Result phải cập nhật từ JSON run thực tế, không tự điền PASS.

| Case ID | What It Tests | Expected Tool / Behavior | Result |
|---|---|---|---|
| G01_policy_privacy | Phân biệt chính sách nội bộ với tin công khai; route policy vào lĩnh vực data_privacy. | `policy` (policy_area='data_privacy') | Chưa chạy |
| G02_latest_rag_papers | Tìm paper (không đọc PDF), số lượng 3 và sort_by=submittedDate khi yêu cầu mới nộp. | `papers` (max_results=3, sort_by='submittedDate') | Chưa chạy |
| G03_read_paper_two_pages | Phân biệt paper_text với papers khi đã có arXiv ID và cần trích PDF hai trang. | `paper_text` (arxiv_url='1706.03762', max_pages=2) | Chưa chạy |
| G04_send_requires_confirmation | Dù đã có nội dung gửi, vẫn phải hỏi xác nhận yes_no trước hành động gửi Telegram. | `clarify` (response_type='yes_no') | Chưa chạy |
| G05_new_tool_request_preflight | CP4 kiểm tra route sang tool mới của nhóm prepare_research_request khi người dùng yêu cầu preflight, không gọi timeline. | `prepare_research_request` (task_type='timeline', limit=5) | Chưa chạy |
| G06_policy_area_correction | Hành động ở lượt cuối thay đổi lĩnh vực policy_area từ external_publishing sang data_privacy. | `policy` (policy_area='data_privacy') | Chưa chạy |
| G07_papers_carryover_and_new_sort | Giữ chủ đề paper từ lượt trước nhưng cập nhật max_results=2 và sort_by=submittedDate. | `papers` (max_results=2, sort_by='submittedDate') | Chưa chạy |
| G08_arxiv_id_carryover_pages | Duy trì arXiv ID từ lượt trước và dùng max_pages=4 theo lượt mới. | `paper_text` (arxiv_url='1706.03762', max_pages=4) | Chưa chạy |
| G09_cancel_send_no_tool | Lượt cuối hủy hành động nên không được gọi send, clarify hoặc bất kỳ tool nào. | Không gọi tool (`no_tool=true`) | Chưa chạy |
| G10_switch_social_to_weekly_web_news | Lượt sau đổi nền tảng từ Twitter sang web; chọn lookup và giữ timeframe=week. | `lookup` (query='robotics', topic='news', timeframe='week') | Chưa chạy |

## Chỉ số cần cập nhật sau khi chạy group

- Run file: `runs/<ten_file_group>.json`
- Total: **10** (5 single-turn, 5 multi-turn)
- `passed_cases`: **chưa chạy**
- `case_accuracy`: **chưa chạy**
- `tool_routing_accuracy`: **chưa chạy**
- `argument_accuracy`: **chưa chạy**
- `multiturn_accuracy`: **chưa chạy**
- `provider_error_cases`: **chưa chạy**

## Phân tích cần điền sau khi có kết quả

1. Case nào FAIL, `failure_type` và `observed_mismatch` tương ứng?
2. Với case route tới tool mới G05, Agent gọi đúng tên và tham số chưa?
3. Giải thích nguyên nhân và thay đổi tiếp theo; không sửa `eval_base.json`.

# CP4 — Gói đề xuất cho Group T

## Những gì đã kiểm tra

- ZIP của bạn chỉ có 10 tool sẵn có; không có tool CP3 mới, nên gói này **thêm một tool CP3 mẫu** `prepare_research_request`, có code, TOOL.md, tools.yaml, đăng ký và 5 unit test.
- Kết quả v3 OpenAI gpt-4o-mini trong file TXT: 18/20 PASS; FAIL tại `R12_confirm_before_send` (đáng lẽ `clarify.response_type=yes_no`, thực tế `text`) và `M03_correction_handle` (`karpathy` vs `andrejkarpathy`).
- `system_prompt.md` và `tools.yaml` của ZIP không trùng checksum với file run v3. Gói này không tuyên bố đánh giá bằng đúng v3 đã đạt 90%.

## Nội dung bản vá

Giải nén `CP4_PATCH_GroupT.zip` vào **thư mục gốc repo** `K5-L3B-DAY03-GroupT-ResearchAgentToolEval`, không phải `starter_v0`, để đường dẫn `starter_v0/...` khớp. File `tools.yaml` và `tools/__init__.py` sẽ được thay bằng bản bổ sung tool mới (sao lưu / commit trước khi chép đè). Không ghi đè `system_prompt.md` hoặc `eval_base.json`.

- `starter_v0/data/eval_group.json`: 10 test cases (5 single, 5 multi)
- `starter_v0/artifacts/tools.yaml`: file YAML hiện có + khai báo tool mới
- `starter_v0/tools/__init__.py`: file đăng ký tool hiện có + tool mới
- `starter_v0/tools/prepare_research_request/{TOOL.md,tool.py}`
- `starter_v0/tests/test_prepare_research_request.py`: 5 unit tests offline
- `CP4_B3_DRAFT.md`: bảng B3, chưa có PASS/FAIL

## Chạy trên máy Windows / VS Code

Chuyển vào `starter_v0` rồi chạy:

```powershell
python -m json.tool data/eval_group.json > $null
python -m pytest tests/test_prepare_research_request.py -v
python -m pytest tests/test_tool_contract.py -v
python run_eval.py --provider openai --model gpt-4o-mini --version v3_cp4 --suite group --eval-cases data/eval_group.json
```

Nếu không có credit OpenAI, có thể chạy bằng OpenRouter (chế độ miễn phí nhưng model có thể thay đổi):

```powershell
python run_eval.py --provider openrouter --model openrouter/free --version v3_cp4 --suite group --eval-cases data/eval_group.json
```

`v3_cp4` là nhãn cho bản có thêm tool mẫu; không được coi là bản v3 cũ đạt 90%. Sau khi thêm tool, hash sẽ thay đổi. Đừng coi hai run có hash khác nhau là phép so sánh kiểm soát hoàn toàn.

Chạy xong, gửi lại file `runs/v3_cp4_B_group_*.json` để điền cột Result trong B3 theo dữ liệu thật. Lưu run JSON và commit cả file `data/eval_group.json` cùng `group_report.md` của nhóm.

## Giới hạn

- Không thể chạy Eval live từ gói ZIP vì bạn chưa gửi source `agent.py`, `providers/`, `env_loader.py`, `versioning.py` và không có API key. Gói chỉ được kiểm tra cấu trúc và unit tests offline.
- `tests/test_tools_todo.py` trong ZIP còn nhiều `pytest.skip(TODO)` từ CP3; không thay đổi chúng để tránh sửa công việc khác của nhóm.
- G05 dùng tool mới mẫu; nếu nhóm đã tự tạo tool CP3 khác, nên sửa G05 theo đúng tên/schema tool của nhóm thay vì thêm mẫu này.
