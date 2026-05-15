package bai6.ra.entity;

import java.util.Scanner;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private Status status;

    public Product() {}

    public Product(String productId, String productName, double price, Status status) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.status = status;
    }

    // Getter & Setter
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }

    public void inputData(Scanner scanner, Product[] arrProd, int index) {
        while (true) {
            System.out.print("Nhập mã sản phẩm (Cxxx/Sxxx/Axxx): ");
            this.productId = scanner.nextLine();
            if (this.productId.matches("^[CSA]\\d{3}$")) break;
            else System.err.println("Mã SP phải bắt đầu bằng C, S, A và có 4 ký tự!");
        }

        while (true) {
            System.out.print("Nhập tên sản phẩm (10-50 ký tự): ");
            this.productName = scanner.nextLine();
            boolean isExist = false;
            for (int i = 0; i < index; i++) {
                if (arrProd[i].getProductName().equalsIgnoreCase(this.productName)) {
                    isExist = true; break;
                }
            }
            if (!isExist && this.productName.length() >= 10 && this.productName.length() <= 50) break;
            else System.err.println("Tên không hợp lệ hoặc đã tồn tại!");
        }

        while (true) {
            System.out.print("Nhập giá bán: ");
            this.price = Double.parseDouble(scanner.nextLine());
            if (this.price > 0) break;
            else System.err.println("Giá phải lớn hơn 0!");
        }

        System.out.print("Chọn trạng thái (1.AVAILABLE, 2.OUT_OF_STOCK, 3.STOP_SELLING): ");
        int st = Integer.parseInt(scanner.nextLine());
        this.status = (st == 1) ? Status.AVAILABLE : (st == 2) ? Status.OUT_OF_STOCK : Status.STOP_SELLING;
    }

    public void displayData() {
        System.out.printf("[Mã: %s | Tên: %-15s | Giá: %.2f | Trạng thái: %s]\n",
                productId, productName, price, status);
    }
}
