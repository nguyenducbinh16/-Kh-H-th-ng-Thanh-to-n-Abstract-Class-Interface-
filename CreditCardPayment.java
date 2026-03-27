package kha2;

public class CreditCardPayment extends Payment implements Refundable {

    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng THẺ TÍN DỤNG");
        System.out.println("Số thẻ: **** **** **** " + cardNumber.substring(Math.max(0, cardNumber.length() - 4)));
        printAmount();
        System.out.println("Giao dịch thẻ tín dụng thành công!\n");
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền cho thẻ tín dụng: " + cardNumber.substring(Math.max(0, cardNumber.length() - 4)));
        System.out.printf("Số tiền hoàn: %.2f VNĐ\n\n", amount);
    }
}