public class Stationery extends Product {
    private String material;
    private String color;
    private String brand;

    public Stationery() {
    }
    public Stationery(String id, String name, double price, int quantity, String material, String color, String brand) {
        super(id, name, price, quantity);
        this.material = material;
        this.color = color;
        this.brand = brand;
    }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    @Override
    public void displayInfo() {
        System.out.printf("| %-8s | %-20s | %-12.2f | %-8d | Chất liệu: %-13s | Màu sắc: %-11s | Thương hiệu: %-5s |\n",
                getId(), getName(), getPrice(), getQuantity(), material, color, brand);
    }
}
