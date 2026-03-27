package kha2;

public class Main {
    public static void main(String[] args) {
        // Tạo mảng Payment[] - Polymorphism
        Payment[] payments = new Payment[5];

        payments[0] = new CashPayment(1250000);
        payments[1] = new CreditCardPayment(3500000, "1234567890123456");
        payments[2] = new EWalletPayment(890000, "ewallet_user123");
        payments[3] = new CashPayment(450000);
        payments[4] = new CreditCardPayment(2750000, "9876543210987654");

        System.out.println("=== HỆ THỐNG THANH TOÁN WEBSITE BÁN HÀNG ===\n");

        // Duyệt mảng và thực hiện thanh toán
        for (Payment p : payments) {
            p.pay();                    // Gọi pay() - polymorphism

            // Nếu là Refundable thì gọi refund()
            if (p instanceof Refundable) {
                System.out.println("→ Đối tượng này hỗ trợ hoàn tiền.");
                ((Refundable) p).refund();
            } else {
                System.out.println("→ Thanh toán bằng tiền mặt không hỗ trợ hoàn tiền trực tiếp.\n");
            }

            System.out.println("-----------------------------------");
        }

        System.out.println("Hoàn thành tất cả giao dịch!");
    }
}