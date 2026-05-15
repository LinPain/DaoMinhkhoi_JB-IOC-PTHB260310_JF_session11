package bai5.ra.presentation;

import bai5.ra.entity.Employees;
import bai5.ra.entity.Project;
import java.util.Scanner;

public class ProjectManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employees[] arrEmp = new Employees[100];
        Project[] arrProject = new Project[100];
        int empCount = 0;
        int proCount = 0;

        while (true) {
            System.out.println("\n********** MENU **********");
            System.out.println("1. Thêm mới nhân viên");
            System.out.println("2. Hiển thị danh sách nhân viên");
            System.out.println("3. Thêm mới dự án");
            System.out.println("4. Hiển thị danh sách dự án");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    arrEmp[empCount] = new Employees();
                    arrEmp[empCount].inputData(scanner, arrEmp, empCount);
                    empCount++;
                    break;
                case 2:
                    for (int i = 0; i < empCount; i++) arrEmp[i].displayData();
                    break;
                case 3:
                    if (empCount == 0) {
                        System.err.println("Cần có nhân viên trước khi tạo dự án!");
                        break;
                    }
                    arrProject[proCount] = new Project();
                    arrProject[proCount].inputData(scanner, arrProject, proCount, arrEmp, empCount);
                    proCount++;
                    break;
                case 4:
                    for (int i = 0; i < proCount; i++) arrProject[i].displayData();
                    break;
                case 0:
                    System.exit(0);
            }
        }
    }
}
