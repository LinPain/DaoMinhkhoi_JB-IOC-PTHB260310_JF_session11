package bai4;

public class DeviceManager {
    public static void main(String[] args) {
        // Tạo danh sách Device[]
        Device[] devices = {
                new SmartPhone(1, "iPhone 15"),
                new Laptop(2, "MacBook Pro"),
                new Television(3, "Sony Bravia 4K")
        };

        System.out.println("=== HỆ THỐNG QUẢN LÝ THIẾT BỊ ===");

        for (Device d : devices) {
            System.out.println("\n--- Đang xử lý: " + d.getName() + " ---");

            // 1. Bật thiết bị
            d.turnOn();

            // 2. Kiểm tra nếu có hỗ trợ Wifi
            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }

            // 3. Kiểm tra nếu có hỗ trợ sạc
            if (d instanceof Chargeable) {
                ((Chargeable) d).charge();
            }

            // 4. Tắt thiết bị
            d.turnOff();
        }
    }
}
