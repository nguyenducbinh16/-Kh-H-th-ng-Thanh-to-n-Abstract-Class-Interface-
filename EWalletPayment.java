package kha2;

public class EWalletPayment extends Payment implements Refundable {

    private String walletId;

    public EWalletPayment(double amount, String walletId) {
        super(amount);
        this.walletId = walletId;
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng VÍ ĐIỆN TỬ");
        System.out.println("ID Ví: " + walletId);
        printAmount();
        System.out.println("Giao dịch ví điện tử thành công!\n");
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền vào ví điện tử: " + walletId);
        System.out.printf("Số tiền hoàn: %.2f VNĐ\n\n", amount);
    }
}