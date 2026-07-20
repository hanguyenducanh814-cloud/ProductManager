// . Phân tích hướng đối tượng (UML Class Diagram)
//a. Xác định và phân cấp các lớp đối tượng
//Hệ thống quản lý hai nhóm sản phẩm chính là Sách (Book) và Văn phòng phẩm (Stationery). Do đó, chúng ta áp dụng tính kế thừa bằng cách tạo ra một lớp cha chung để chứa các thuộc tính tổng quát.
//
//Lớp cha (Lớp trừu tượng): Product
//
//Thuộc tính chung: id (Mã sản phẩm), name (Tên sản phẩm), price (Giá bán), quantity (Số lượng trong kho).
//
//Lớp con thứ nhất: Book (kế thừa từ Product)
//
//Thuộc tính riêng: author (Tác giả), genre (Thể loại), publisher (Nhà xuất bản).
//
//Lớp con thứ hai: Stationery (kế thừa từ Product)
//
//Thuộc tính riêng: material (Chất liệu), color (Màu sắc), brand (Thương hiệu).
//
//b. Lựa chọn giải pháp giữa Abstract Class và Interface
//Đối với yêu cầu định nghĩa hành vi dùng chung của sản phẩm, giải pháp tối ưu là sử dụng Abstract Class (Product) thay vì Interface.
//
//Tại sao?
//
//Mối quan hệ bản chất (Is-A): Cả Book và Stationery đều mang bản chất là một Product. Chúng chia sẻ cùng một trạng thái (các thuộc tính chung như id, name, price) và các hành vi (như hiển thị thông tin sản phẩm).
// Interface không thể chứa các thuộc tính thực thể (instance variables) mà chỉ chứa các hằng số.
//
//Tái sử dụng mã nguồn (Code Reusability): Định nghĩa các phương thức getter/setter hoặc một phương thức hiển thị thông tin chung tại Abstract Class giúp các lớp con kế thừa lại trực tiếp, tránh việc phải viết lặp đi lặp lại code (tuân thủ nguyên lý Clean Code).
//2. Thiết kế cấu trúc lưu trữ và dữ liệuLựa chọn cấu trúc dữ liệu:
// Để lưu trữ danh sách sản phẩm trong bộ nhớ (RAM), cấu trúc dữ liệu phù hợp nhất là ArrayList<Product>.
// Giải thích lý do lựa chọn:Quản lý đa hình: ArrayList<Product> cho phép lưu trữ đồng thời cả đối tượng Book và Stationery trong cùng một danh sách nhờ vào tính đa hình của lập trình hướng đối tượng.
// Thao tác CRUD linh hoạt: ArrayList hỗ trợ thêm mới (.add()) cực kỳ nhanh chóng. Việc duyệt qua danh sách để "Hiển thị danh sách", "Cập nhật thông tin", hay "Tìm kiếm sản phẩm theo tên/khoảng giá" diễn ra rất đơn giản và tường minh bằng vòng lặp.Xóa phần tử dễ dàng:
// Hỗ trợ phương thức .remove() bằng index hoặc theo đối tượng sau khi nhân viên đã xác nhận Y/N qua giao diện Console.