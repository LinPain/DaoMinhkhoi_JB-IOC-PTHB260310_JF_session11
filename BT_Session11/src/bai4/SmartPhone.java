package bai4;

public class SmartPhone extends Device implements Connectable, Chargeable {
    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("SmartPhone " + name + " đang khởi động màn hình cảm ứng...");
    }

    @Override
    public void turnOff() {
        System.out.println("SmartPhone " + name + " đang tắt nguồn.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đang kết nối vào Wifi 5G.");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang sạc pin (Sạc nhanh 30W).");
    }
}
