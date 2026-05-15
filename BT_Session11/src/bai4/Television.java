package bai4;

public class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Television " + name + " đã bật (Màn hình LED sáng).");
    }

    @Override
    public void turnOff() {
        System.out.println("Television " + name + " đã vào chế độ Standby.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đang kết nối Wifi để xem Youtube.");
    }
}
