import java.util.Scanner;
public class MainProduct {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner scanner = new Scanner(String.valueOf(System.in));
        manager.addProduct(new Book("B01", "Dac Nhan Tam", 85000, 20, "Dale Carnegie", "Kỹ năng", "Trí Việt"));
        manager.addProduct(new Stationery("S01", "But Bi Thien Long", 5000, 150, "Nhựa", "Xanh", "Thiên Long"));
        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ SẢN PHẨM NHÀ SÁCH =====");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Tìm kiếm sản phẩm theo khoảng giá");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng (0-6): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên từ 0 đến 6!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Chọn loại sản phẩm muốn thêm (1. Sách | 2. Văn phòng phẩm): ");
                    int type = Integer.parseInt(scanner.nextLine());

                    String id;
                    while (true) {
                        System.out.print("Nhập mã ID: ");
                        id = scanner.nextLine().trim();
                        if (id.isEmpty()) {
                            System.out.println("Mã ID không được để trống!");
                        } else if (manager.isIdExists(id)) {
                            System.out.println("Mã ID đã tồn tại! Vui lòng nhập mã khác.");
                        } else {
                            break;
                        }
                    }

                    System.out.print("Nhập tên sản phẩm: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập giá bán: ");
                    double price = Double.parseDouble(scanner.nextLine());
                    System.out.print("Nhập số lượng trong kho: ");
                    int quantity = Integer.parseInt(scanner.nextLine());

                    if (type == 1) {
                        System.out.print("Nhập tác giả: ");
                        String author = scanner.nextLine();
                        System.out.print("Nhập thể loại: ");
                        String genre = scanner.nextLine();
                        System.out.print("Nhập nhà xuất bản: ");
                        String publisher = scanner.nextLine();
                        manager.addProduct(new Book(id, name, price, quantity, author, genre, publisher));
                    } else if (type == 2) {
                        System.out.print("Nhập chất liệu: ");
                        String material = scanner.nextLine();
                        System.out.print("Nhập màu sắc: ");
                        String color = scanner.nextLine();
                        System.out.print("Nhập thương hiệu: ");
                        String brand = scanner.nextLine();
                        manager.addProduct(new Stationery(id, name, price, quantity, material, color, brand));
                    } else {
                        System.out.println("Lựa chọn loại sản phẩm không hợp lệ.");
                    }
                    break;

                case 2:
                    manager.displayAllProducts();
                    break;

                case 3:
                    System.out.print("Nhập mã ID sản phẩm cần cập nhật: ");
                    String updateId = scanner.nextLine();
                    Product pUpdate = manager.findById(updateId);
                    if (pUpdate == null) {
                        System.out.println("Không tìm thấy sản phẩm có ID: " + updateId);
                    } else {
                        System.out.print("Nhập tên mới (Tên hiện tại: " + pUpdate.getName() + "): ");
                        pUpdate.setName(scanner.nextLine());
                        System.out.print("Nhập giá bán mới (Giá hiện tại: " + pUpdate.getPrice() + "): ");
                        pUpdate.setPrice(Double.parseDouble(scanner.nextLine()));
                        System.out.print("Nhập số lượng kho mới (Hiện tại: " + pUpdate.getQuantity() + "): ");
                        pUpdate.setQuantity(Integer.parseInt(scanner.nextLine()));
                        System.out.println("Cập nhật thông tin cơ bản thành công!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã ID sản phẩm cần xóa: ");
                    String deleteId = scanner.nextLine();
                    Product pDelete = manager.findById(deleteId);
                    if (pDelete == null) {
                        System.out.println("Không tìm thấy sản phẩm có ID: " + deleteId);
                    } else {
                        System.out.print("Bạn có chắc chắn muốn xóa sản phẩm này không? (Y/N): ");
                        String confirm = scanner.nextLine();
                        if (confirm.equalsIgnoreCase("Y")) {
                            manager.removeProduct(deleteId);
                            System.out.println("Đã xóa sản phẩm thành công.");
                        } else {
                            System.out.println("Hủy bỏ thao tác xóa.");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Nhập từ khóa tên cần tìm: ");
                    String keyword = scanner.nextLine();
                    manager.searchByName(keyword);
                    break;

                case 6:
                    System.out.print("Nhập giá tối thiểu (Min): ");
                    double min = Double.parseDouble(scanner.nextLine());
                    System.out.print("Nhập giá tối đa (Max): ");
                    double max = Double.parseDouble(scanner.nextLine());
                    manager.searchByPriceRange(min, max);
                    break;

                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống!");
                    System.exit(0);

                default:
                    System.out.println("Chức năng không hợp lệ, vui lòng chọn lại!");
            }
        }
    }
}
