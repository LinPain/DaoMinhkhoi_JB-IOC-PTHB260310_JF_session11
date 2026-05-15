package bai4;

public class Laptop extends Device implements Connectable, Chargeable {
    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Laptop " + name + " đang mở nắp và khởi động OS...");
    }

    @Override
    public void turnOff() {
        System.out.println("Laptop " + name + " đang Shutdown.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đã kết nối mạng LAN/Wifi.");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang sạc pin qua cổng Type-C.");
    }
}
