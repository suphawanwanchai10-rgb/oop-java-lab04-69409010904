/**
 * Abstract superclass representing a payment method.
 * Subclasses must implement processPayment() for their specific payment channel.
 */
public abstract class PaymentMethod {
    protected String paymentId;
    protected double amount;

    /**
     * Initializes a payment method with an ID and zero initial amount.
     *
     * @param paymentId unique transaction or payment reference ID
     */
    public PaymentMethod(String paymentId) {
        this(paymentId, 0.0);
    }

    /**
     * Initializes a payment method with an ID and payment amount.
     *
     * @param paymentId unique transaction or payment reference ID
     * @param amount    payable amount in THB
     */
    public PaymentMethod(String paymentId, double amount) {
        this.paymentId = paymentId;
        setAmount(amount);
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount < 0) {
            System.out.println("[Warning] ยอดชำระเงินต้องไม่ติดลบ จึงตั้งค่าเป็น 0.00 บาท");
            this.amount = 0.0;
            return;
        }
        this.amount = amount;
    }

    /**
     * Processes the payment for the configured amount.
     *
     * @return true if the payment succeeded, false otherwise
     */
    public abstract boolean processPayment();
}
