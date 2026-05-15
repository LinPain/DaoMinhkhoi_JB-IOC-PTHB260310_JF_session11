package bai5.ra.entity;

import java.util.Scanner;

public class Employees {
    private String employeeId;
    private String employeeName;
    private Role role;
    private double salary;

    public Employees() {}

    public Employees(String employeeId, String employeeName, Role role, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

    // Getter và Setter
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getEmployeeName() { return employeeName; }

    public void inputData(Scanner scanner, Employees[] arrEmp, int index) {
        // Nhập ID nhân viên
        while (true) {
            System.out.print("Nhập mã nhân viên (E0001): ");
            this.employeeId = scanner.nextLine();
            if (this.employeeId.matches("^E\\d{4}$")) {
                boolean isExit = false;
                for (int i = 0; i < index; i++) {
                    if (arrEmp[i].getEmployeeId().equals(this.employeeId)) {
                        isExit = true;
                        break;
                    }
                }
                if (!isExit) break;
                else System.err.println("Mã nhân viên đã tồn tại!");
            } else System.err.println("Mã nhân viên không đúng định dạng!");
        }

        // Nhập tên nhân viên
        while (true) {
            System.out.print("Nhập tên nhân viên (6-30 ký tự): ");
            this.employeeName = scanner.nextLine();
            if (this.employeeName.length() >= 6 && this.employeeName.length() <= 30) break;
            else System.err.println("Tên nhân viên phải từ 6-30 ký tự!");
        }

        // Nhập Role
        while (true) {
            try {
                System.out.print("Chọn Role (DEV, TESTER, PM, BA): ");
                this.role = Role.valueOf(scanner.nextLine().toUpperCase());
                break;
            } catch (Exception e) { System.err.println("Role không hợp lệ!"); }
        }

        // Nhập lương
        while (true) {
            System.out.print("Nhập lương: ");
            try {
                this.salary = Double.parseDouble(scanner.nextLine());
                if (this.salary > 0) break;
                else System.err.println("Lương phải lớn hơn 0!");
            } catch (Exception e) { System.err.println("Vui lòng nhập số!"); }
        }
    }

    public void displayData() {
        System.out.printf("[ID: %s | Tên: %-15s | Role: %-7s | Lương: %.2f]\n",
                employeeId, employeeName, role, salary);
    }
}
