Phần 1: Phân tích & Đề xuất đa giải pháp
Để dữ liệu "sống sót" qua 3 màn hình trước khi lưu vào Database, chúng ta có 2 hướng tiếp cận chính:

Giải pháp 1: Dùng <input type="hidden"> (Client-side State)
Ở giải pháp này, sau mỗi bước, dữ liệu được Server gửi ngược lại trình duyệt và giấu vào các thẻ input ẩn.

Luồng chạy: Bước 1 gửi lên Server -> Server trả về trang Bước 2 kèm toàn bộ data Bước 1 trong các thẻ hidden -> Bước 2 gửi lên kèm data của cả 1 và 2.

Đặc điểm: Dữ liệu luôn nằm trên tay người dùng (Client), Server không phải lưu trữ gì giữa các bước.

Giải pháp 2: Dùng @SessionAttributes (Server-side State)
Spring Boot cung cấp Annotation này để đánh dấu một Model Object cần được giữ lại trong Session cho đến khi ta chủ động dọn dẹp nó.

Luồng chạy: Dữ liệu Bước 1 được lưu vào một đối tượng chung trên Session -> Bước 2 cập nhật tiếp vào đối tượng đó -> Bước 3 lấy đối tượng đầy đủ ra lưu DB.

Đặc điểm: Dữ liệu nằm an toàn tại RAM của Server.
Phần 2: So sánh & Lựa chọn Giải pháp
Để chọn ra phương án tối ưu cho form 50 trường của RikkeiMall, chúng ta xem xét các tiêu chí sau:
Khả năng bảo mật
   Hidden Input: Thấp. Dữ liệu được phơi bày dưới mã nguồn HTML. Người dùng am hiểu kỹ thuật có thể dùng phím F12 (Inspect Element) để thay đổi giá trị của các trường dữ liệu từ bước trước trước khi gửi lên Server (ví dụ: sửa mã giảm giá, sửa ID người dùng).

@SessionAttributes: Cao. Toàn bộ dữ liệu tạm thời được lưu trữ trực tiếp trong bộ nhớ RAM của Server. Client (trình duyệt) hoàn toàn không biết và không thể can thiệp vào các giá trị này giữa các bước.
Độ phức tạp khi triển khai (Coding Effort)
   Hidden Input: Phức tạp. Dev phải viết code Thymeleaf để render hàng chục thẻ <input type="hidden"> ở mỗi bước. Nếu form có 50 trường, việc quản lý và đảm bảo không thiếu trường nào qua 3 trang HTML là một cực hình và rất dễ sai sót.

@SessionAttributes: Đơn giản. Spring Boot tự động quản lý việc đồng bộ hóa dữ liệu. Bạn chỉ cần khai báo một đối tượng Java (DTO) duy nhất, các trường dữ liệu sẽ tự động được lấp đầy và duy trì xuyên suốt quy trình.
Rủi ro về bộ nhớ (Server RAM)
   Hidden Input: Không có rủi ro. Server không phải lưu trữ bất kỳ trạng thái nào (Stateless). Dữ liệu "đi du lịch" cùng người dùng trên trình duyệt.

@SessionAttributes: Có rủi ro. Mỗi người dùng bắt đầu đăng ký sẽ chiếm dụng một phần RAM. Nếu có hàng ngàn người dùng bỏ dở quy trình, RAM sẽ bị chiếm giữ cho đến khi Session hết hạn. Tuy nhiên, rủi ro này có thể kiểm soát hoàn toàn bằng code dọn dẹp (xem Phần 3).
Trải nghiệm người dùng (UX)
   Hidden Input: Cho phép người dùng để tab đó rất lâu hoặc quay lại sau nhiều giờ mà không mất dữ liệu (miễn là không tắt tab).

@SessionAttributes: Nếu người dùng treo máy quá lâu dẫn đến "Session Timeout", dữ liệu đang nhập dở sẽ bị xóa sạch, buộc họ phải nhập lại từ Bước 1.

=> Chốt giải pháp: Chọn @SessionAttributes