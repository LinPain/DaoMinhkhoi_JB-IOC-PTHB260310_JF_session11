package bai2;

public class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng thẻ tín dụng (Đang xác thực...).");
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn tiền vào thẻ tín dụng của khách hàng.");
    }
}
