/**
 * Concrete payment method simulating PromptPay QR Code transfer verification.
 */
public class PromptPayPayment extends PaymentMethod {
    private final String promptPayId;
    private final double transferredAmount;

    /**
     * Creates a PromptPay QR payment with the customer's PromptPay ID and simulated transfer amount.
     *
     * @param paymentId         payment transaction ID
     * @param promptPayId       PromptPay phone number or national ID
     * @param transferredAmount amount detected from QR transfer in THB
     */
    public PromptPayPayment(String paymentId, String promptPayId, double transferredAmount) {
        super(paymentId);
        this.promptPayId = promptPayId;
        this.transferredAmount = Math.max(0.0, transferredAmount);
    }

    public String getPromptPayId() {
        return promptPayId;
    }

    public double getTransferredAmount() {
        return transferredAmount;
    }

    @Override
    public boolean processPayment() {
        System.out.printf("[PromptPay QR | %s] บัญชี: %s | ยอดที่ต้องโอน: %.2f บาท | ยอดโอนจาก QR: %.2f บาท%n",
            paymentId, promptPayId, amount, transferredAmount);

        if (amount <= 0) {
            System.out.println("-> ตรวจสอบ QR ไม่สำเร็จ: ยอดที่ต้องชำระต้องมากกว่า 0 บาท");
            return false;
        }
        if (transferredAmount < amount) {
            System.out.printf("-> ตรวจสอบ QR ไม่ผ่าน: ยอดโอนไม่ครบ (ขาดอีก %.2f บาท)%n",
                amount - transferredAmount);
            return false;
        }

        System.out.println("-> ตรวจสอบยอดโอน PromptPay QR สำเร็จ!");
        return true;
    }
}
