# Phân tích: Vì sao không dùng System.out.println() trên Production?

- Không lưu được lịch sử log lâu dài:
  `System.out.println()` chỉ in ra console, khi server restart hoặc deploy lại thì mất hết dữ liệu, khó truy vết lỗi Production.

- Khó phân loại và quản lý log:
  Không có mức độ log như INFO, WARN, ERROR nên khó lọc lỗi hoặc theo dõi hành vi hệ thống khi ứng dụng lớn.

- Không hỗ trợ stack trace và monitoring tốt:
  `e.printStackTrace()` chỉ in lỗi ra màn hình, không tích hợp với file log, hệ thống giám sát hoặc công cụ phân tích log như ELK, Grafana, Splunk.