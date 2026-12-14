/**
 * Concrete payment method for cash transactions with change calculation.
 */
public class CashPayment extends PaymentMethod {
    private double cashReceived;

    /**
     * Creates a cash payment specifying the cash handed by the customer.
     *
     * @param paymentId    payment transaction ID
     * @param cashReceived cash tendered in THB
     */
    public CashPayment(String paymentId, double cashReceived) {
        super(paymentId);
        this.cashReceived = Math.max(0.0, cashReceived);
    }

    /**
     * Creates a cash payment with explicit payable amount and cash received.
     *
     * @param paymentId    payment transaction ID
     * @param amount       payable amount in THB
     * @param cashReceived cash tendered in THB
     */
    public CashPayment(String paymentId, double amount, double cashReceived) {
        super(paymentId, amount);
        this.cashReceived = Math.max(0.0, cashReceived);
    }

    public double getCashReceived() {
        return cashReceived;
    }

    public void setCashReceived(double cashReceived) {
        this.cashReceived = Math.max(0.0, cashReceived);
    }

    @Override
    public boolean processPayment() {
        System.out.printf("[CashPayment | %s] ยอดที่ต้องชำระ: %.2f บาท | รับเงินสด: %.2f บาท%n",
            paymentId, amount, cashReceived);

        if (amount <= 0) {
            System.out.println("-> ชำระเงินไม่สำเร็จ: ยอดที่ต้องชำระต้องมากกว่า 0 บาท");
            return false;
        }
        if (cashReceived < amount) {
            System.out.printf("-> ชำระเงินไม่สำเร็จ: เงินสดไม่พอ (ขาดอีก %.2f บาท)%n",
                amount - cashReceived);
            return false;
        }

        double change = cashReceived - amount;
        System.out.printf("-> ชำระเงินสดสำเร็จ! เงินทอน: %.2f บาท%n", change);
        return true;
    }
}
