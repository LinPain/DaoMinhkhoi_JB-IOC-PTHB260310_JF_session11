package bai2;

public class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán qua Ví điện tử (Quét mã QR).");
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn tiền về tài khoản Ví điện tử.");
    }
}
