# Lý Do JSON Log Vượt Trội Hơn Text Log

- **Dễ phân tích và lọc**: JSON có cấu trúc định hình với các trường rõ ràng (requestId, timestamp, level, message), cho phép các hệ thống như ELK và Datadog dễ dàng trích xuất, lọc và tìm kiếm dữ liệu log mà không cần parse chuỗi văn bản phức tạp.

- **Hỗ trợ aggregation và visualization tốt hơn**: Nhờ có cấu trúc JSON với các trường metadata (requestId, timestamp, level), các hệ thống monitor có thể nhóm log theo các tiêu chí khác nhau, tạo dashboard, biểu đồ thống kê và cảnh báo tự động một cách hiệu quả, giúp đẩy nhanh việc phát hiện và xử lý sự cố.

