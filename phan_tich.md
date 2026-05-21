# Phân tích vấn đề chặn luồng bằng ngoại lệ trong AOP

Việc chỉ in log (`System.out.println`) trong `@Before` Advice không thể ngăn chặn phương thức gốc thực thi vì bản chất cơ chế hoạt động của Spring AOP:

1. **Cơ chế luồng chạy tuần tự:** Trong Spring AOP, khi sử dụng `@Before`, đoạn code trong Advice sẽ được thực thi ngay trước khi phương thức gốc (JoinPoint) được gọi.
2. **Không có tính chất ngắt luồng (Interrupt):** Hàm `System.out.println` chỉ là một lệnh xuất dữ liệu ra console (side-effect) chứ không phải là lệnh can thiệp vào luồng điều khiển của JVM. Khi in xong, hàm `@Before` kết thúc thành công, và JVM theo mặc định sẽ tiếp tục gọi đến phương thức gốc.
3. **Cách duy nhất để chặn `@Before`:** Để ngăn không cho phương thức gốc chạy, `@Before` Advice bắt buộc phải ném ra một ngoại lệ (Exception). Khi một ngoại lệ được ném ra, luồng thực thi hiện tại bị phá vỡ ngay lập tức và phương thức đích sẽ không bao giờ được gọi.