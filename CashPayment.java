package kha2;

public class CashPayment {
    public CashPayment(double amount) {
        super(amount);
    }
    @Override
    public void pay(){
        System.out.println("thanh toán bằng tiền mặt:");
        printAmount();
        System.out.println("giao dịch hoàn tất");
    }
}
