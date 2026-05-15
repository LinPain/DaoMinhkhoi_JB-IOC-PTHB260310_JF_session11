package bai1;

public class Main {
    public static void main(String[] args) {
        // Tạo mảng Shape
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle("HCN 01", 5.0, 10.0);
        shapes[1] = new Circle("Hình Tròn 01", 7.0);

        // Duyệt mảng và in thông tin
        for (Shape s : shapes) {
            s.displayInfo();
            System.out.printf(" - Diện tích: %.2f\n", s.getArea());
            System.out.printf(" - Chu vi: %.2f\n", s.getPerimeter());

            // Ép kiểu để gọi phương thức từ Interface Drawable
            if (s instanceof Drawable) {
                ((Drawable) s).draw();
            }
            System.out.println("-------------------------");
        }
    }
}
