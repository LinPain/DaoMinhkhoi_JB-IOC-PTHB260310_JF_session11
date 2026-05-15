package bai6.ra.entity;

import java.util.Date;
import java.util.Scanner;

public class Invoice {
    private String invoiceId;
    private String customerName;
    private Date invoiceDate;
    private InvoiceDetail[] invoiceDetails;
    private double totalAmount;

    public Invoice() {
        this.invoiceDate = new Date(); // Mặc định ngày hiện tại
    }

    public void calculateTotalAmount() {
        this.totalAmount = 0;
        for (InvoiceDetail detail : invoiceDetails) {
            this.totalAmount += detail.getSubTotal();
        }
    }

    public void inputData(Scanner scanner, Product[] arrProd, int prodIndex) {
        while (true) {
            System.out.print("Nhập mã hóa đơn (HDxxxx): ");
            this.invoiceId = scanner.nextLine();
            if (this.invoiceId.matches("^HD\\d{4}$")) break;
            else System.err.println("Mã hóa đơn phải bắt đầu bằng HD và có 6 ký tự!");
        }

        System.out.print("Nhập tên khách hàng: ");
        this.customerName = scanner.nextLine();

        System.out.print("Nhập số lượng mặt hàng trong hóa đơn: ");
        int n = Integer.parseInt(scanner.nextLine());
        this.invoiceDetails = new InvoiceDetail[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Nhập chi tiết mặt hàng thứ " + (i + 1) + ":");
            this.invoiceDetails[i] = new InvoiceDetail();
            this.invoiceDetails[i].inputData(scanner, arrProd, prodIndex);
        }
        calculateTotalAmount();
    }

    public void displayData() {
        System.out.println("\n-------------------------------------------");
        System.out.println("MÃ HÓA ĐƠN: " + invoiceId);
        System.out.println("Khách hàng: " + customerName);
        System.out.println("Ngày lập: " + invoiceDate);
        System.out.println("Chi tiết sản phẩm:");
        for (InvoiceDetail detail : invoiceDetails) {
            detail.displayData();
        }
        System.out.printf(">>> TỔNG CỘNG: %.2f VND\n", totalAmount);
        System.out.println("-------------------------------------------");
    }
}
