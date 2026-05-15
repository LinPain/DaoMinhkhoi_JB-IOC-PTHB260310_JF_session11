package bai3;

public class MainApp {
    public static void main(String[] args) {
        // Tạo mảng Employee chứa các loại nhân viên khác nhau
        Employee[] employees = {
                new FullTimeEmployee(101, "Nguyễn Văn A", 15000000),
                new PartTimeEmployee(201, "Trần Thị B", 80, 50000),
                new FullTimeEmployee(102, "Lê Văn C", 20000000)
        };

        System.out.println("--- DANH SÁCH LƯƠNG NHÂN VIÊN ---");
        for (Employee e : employees) {
            e.showInfo();
            double salary = e.calculateSalary();
            System.out.println("Lương: " + String.format("%,.0f", salary) + " VND");

            // Kiểm tra xem nhân viên có thuộc diện được thưởng hay không
            if (e instanceof BonusEligible) {
                double bonus = ((BonusEligible) e).calculateBonus();
                System.out.println("Tiền thưởng: " + String.format("%,.0f", bonus) + " VND");
            } else {
                System.out.println("Tiền thưởng: Không có");
            }
            System.out.println("---------------------------------");
        }
    }
}
