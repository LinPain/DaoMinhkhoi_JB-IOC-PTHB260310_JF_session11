package bai5.ra.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Project {
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employees[] employees;
    private Status status;

    public Project() {}

    public void inputData(Scanner scanner, Project[] arrProject, int index, Employees[] arrEmp, int empIndex) {
        // Nhập Project ID
        while (true) {
            System.out.print("Nhập mã dự án (P0001): ");
            this.projectId = scanner.nextLine();
            if (this.projectId.matches("^P\\d{4}$")) break;
            else System.err.println("Mã dự án không đúng định dạng!");
        }

        // Nhập Project Name
        while (true) {
            System.out.print("Nhập tên dự án (10-50 ký tự): ");
            this.projectName = scanner.nextLine();
            boolean isExit = false;
            for (int i = 0; i < index; i++) {
                if (arrProject[i].projectName.equals(this.projectName)) {
                    isExit = true; break;
                }
            }
            if (!isExit && this.projectName.length() >= 10 && this.projectName.length() <= 50) break;
            else System.err.println("Tên dự án không hợp lệ hoặc đã tồn tại!");
        }

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.print("Nhập ngày bắt đầu (dd/MM/yyyy): ");
        this.startDate = LocalDate.parse(scanner.nextLine(), dtf);

        while (true) {
            System.out.print("Nhập ngày kết thúc (dd/MM/yyyy): ");
            this.endDate = LocalDate.parse(scanner.nextLine(), dtf);
            if (!this.endDate.isBefore(this.startDate)) break;
            else System.err.println("Ngày kết thúc phải >= ngày bắt đầu!");
        }

        // Gán nhân viên
        System.out.print("Nhập số lượng nhân viên tham gia: ");
        int count = Integer.parseInt(scanner.nextLine());
        this.employees = new Employees[count];
        for (int i = 0; i < count; i++) {
            System.out.println("Danh sách nhân viên hiện có:");
            for (int j = 0; j < empIndex; j++) {
                System.out.println((j+1) + ". " + arrEmp[j].getEmployeeName());
            }
            System.out.print("Chọn nhân viên thứ " + (i+1) + " (nhập số thứ tự): ");
            int empChoice = Integer.parseInt(scanner.nextLine());
            this.employees[i] = arrEmp[empChoice - 1];
        }

        System.out.print("Chọn trạng thái (PLANNING, RUNNING, FINISHED): ");
        this.status = Status.valueOf(scanner.nextLine().toUpperCase());
    }

    public void displayData() {
        System.out.println("==========================================");
        System.out.println("Dự án: " + projectName + " [" + projectId + "]");
        System.out.println("Thời gian: " + startDate + " đến " + endDate);
        System.out.println("Trạng thái: " + status);
        System.out.println("Thành viên tham gia:");
        for (Employees e : employees) {
            System.out.print("   - "); e.displayData();
        }
    }
}