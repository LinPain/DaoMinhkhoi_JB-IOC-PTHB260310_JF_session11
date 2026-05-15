package bai6.ra.entity;

import java.util.Scanner;

public class InvoiceDetail {
    private Product product;
    private int quantity;
    private double subTotal;

    public InvoiceDetail() {}

    // Getter & Setter
    public double getSubTotal() { return subTotal; }

    public void inputData(Scanner scanner, Product[] arrProd, int prodIndex) {
        System.out.println("--- Danh sách sản phẩm hiện có ---");
        for (int i = 0; i < prodIndex; i++) {
            System.out.print((i + 1) + ". ");
            arrProd[i].displayData();
        }
        System.out.print("Chọn sản phẩm (nhập số thứ tự): ");
        int choice = Integer.parseInt(scanner.nextLine());
        this.product = arrProd[choice - 1];

        while (true) {
            System.out.print("Nhập số lượng mua: ");
            this.quantity = Integer.parseInt(scanner.nextLine());
            if (this.quantity > 0) break;
            else System.err.println("Số lượng phải lớn hơn 0!");
        }
        this.subTotal = this.quantity * this.product.getPrice();
    }

    public void displayData() {
        System.out.printf("   + SP: %-15s | SL: %-3d | Thành tiền: %.2f\n",
                product.getProductName(), quantity, subTotal);
    }
}
