# Phân tích lỗi Web Service 'getHotProducts'

## 1. Nguyên nhân gốc rễ của vấn đề
Trong đoạn mã ban đầu, phương thức `getHotProducts()` được khai báo với kiểu trả về là `String` và câu lệnh return hiện tại là `return products.toString();`.

Lỗi logic nằm ở đây: Phương thức `toString()` của danh sách (`ArrayList`) trong Java không tạo ra dữ liệu chuẩn JSON. Thay vào đó, nó tạo ra một chuỗi đại diện (string representation) mặc định của ngôn ngữ Java, thường có dạng như `[ProductController$Product@12345, ...]` hoặc liệt kê các thuộc tính thành một chuỗi thuần túy không có cấu trúc chuẩn hóa.

Bên cạnh đó, vì kiểu trả về của hàm là `String`, Spring Boot sẽ gắn `Content-Type: text/plain;charset=UTF-8` (văn bản thuần túy) vào HTTP Response thay vì `application/json`. Do đó, phía các ứng dụng client nhận được một chuỗi ký tự không đúng định dạng JSON nên việc phân tích cú pháp (parse) dữ liệu bị lỗi.

## 2. Cách khắc phục
Framework Spring Boot (với `@RestController`) đã được tích hợp sẵn thư viện **Jackson** giúp tự động chuyển đổi (serialize/marshal) các đối tượng Java (như `List`, đối tượng cụ thể) thành dữ liệu JSON.

Để kích hoạt cơ chế tự động này, chúng ta cần:
1. Đổi kiểu trả về của phương thức từ `String` sang **`List<Product>`**.
2. **Trả về trực tiếp đối tượng `products`** (`return products;`) thay vì gọi hàm chuyển đổi chuỗi `.toString()`.

Lúc này, Spring Boot sẽ hiểu rằng bạn đang trả về một danh sách các đối tượng và tự động chuyển đổi toàn bộ danh sách này thành một mảng JSON chuẩn (JSON array), đồng thời gán header `Content-Type: application/json` trước khi gửi cho client.
