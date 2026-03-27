package kha2;

public class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }
    public  abstract void pay();
    public void printAmount() {
        System.out.printf("số tiền: %.2f vnđ\n",  amount );
    }
    public  double getAmount() {
        return amount;
    }
}
