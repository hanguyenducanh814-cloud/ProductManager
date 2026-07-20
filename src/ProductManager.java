import java.util.ArrayList;
public class ProductManager {
    private ArrayList<Product> products = new ArrayList<>();
    public boolean isIdExists(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Thêm sản phẩm thành công!");
    }
    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        System.out.println("========================= DANH SÁCH SẢN PHẨM ===============================");
        System.out.printf("| %-8s | %-20s | %-12s | %-8s | %-82s |\n", "Mã ID", "Tên sản phẩm", "Giá bán", "Số.Lượng", "Thông tin chi tiết riêng từng nhóm");
        System.out.println("----------------------------------------------------------------------------------------------");
        for (Product p : products) {
            p.displayInfo();
        }
        System.out.println("============================================================================================================================");
    }
    public Product findById(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
    public boolean removeProduct(String id) {
        Product p = findById(id);
        if (p != null) {
            products.remove(p);
            return true;
        }
        return false;
    }
    public void searchByName(String keyword) {
        boolean found = false;
        System.out.println("Kết quả tìm kiếm cho từ khóa '" + keyword + "':");
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                p.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy sản phẩm nào có tên chứa từ khóa trên.");
    }
    public void searchByPriceRange(double min, double max) {
        boolean found = false;
        System.out.println("Kết quả tìm kiếm trong khoảng giá từ " + min + " đến " + max + ":");
        for (Product p : products) {
            if (p.getPrice() >= min && p.getPrice() <= max) {
                p.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Không có sản phẩm nào nằm trong khoảng giá này.");
    }
}
