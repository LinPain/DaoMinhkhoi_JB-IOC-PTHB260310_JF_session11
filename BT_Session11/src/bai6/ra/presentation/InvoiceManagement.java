package bai6.ra.presentation;

import bai6.ra.entity.Product;
import bai6.ra.entity.Invoice;
import java.util.Scanner;

public class InvoiceManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Product[] arrProd = new Product[100];
        Invoice[] arrInvoice = new Invoice[100];
        int prodIndex = 0;
        int invIndex = 0;

        while (true) {
            System.out.println("\n********** QUẢN LÝ HÓA ĐƠN **********");
            System.out.println("1. Nhập thông tin sản phẩm");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Lập hóa đơn mới");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    arrProd[prodIndex] = new Product();
                    arrProd[prodIndex].inputData(scanner, arrProd, prodIndex);
                    prodIndex++;
                    break;
                case 2:
                    for (int i = 0; i < prodIndex; i++) arrProd[i].displayData();
                    break;
                case 3:
                    if (prodIndex == 0) {
                        System.err.println("Chưa có sản phẩm nào để bán!");
                    } else {
                        arrInvoice[invIndex] = new Invoice();
                        arrInvoice[invIndex].inputData(scanner, arrProd, prodIndex);
                        invIndex++;
                    }
                    break;
                case 4:
                    for (int i = 0; i < invIndex; i++) arrInvoice[i].displayData();
                    break;
                case 0:
                    System.exit(0);
            }
        }
    }
}
