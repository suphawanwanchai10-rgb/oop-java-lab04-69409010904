/**
 * Handles order checkout using Polymorphism (Discountable interface and PaymentMethod abstract class).
 * Follows the Open-Closed Principle: new discounts or payment channels work without modifying this class.
 */
public class CheckoutService {
    /**
     * Applies the given discount strategy and processes payment through the given payment method.
     *
     * @param totalAmount original order total in THB
     * @param discount    discount strategy implementing Discountable (optional, may be null)
     * @param payment     payment channel extending PaymentMethod
     * @return true if checkout payment succeeded, false otherwise
     */
    public boolean checkout(double totalAmount, Discountable discount, PaymentMethod payment) {
        System.out.println("--------------------------------------------------");
        System.out.printf("ยอดรวมก่อนหักส่วนลด: %.2f บาท%n", totalAmount);

        if (totalAmount <= 0) {
            System.out.println("ไม่สามารถชำระเงินได้: ยอดสั่งซื้อต้องมากกว่า 0 บาท");
            System.out.println("--------------------------------------------------");
            return false;
        }
        if (payment == null) {
            System.out.println("ไม่สามารถชำระเงินได้: ยังไม่ได้เลือกวิธีการชำระเงิน");
            System.out.println("--------------------------------------------------");
            return false;
        }

        double netTotal = (discount != null) ? discount.applyDiscount(totalAmount) : totalAmount;
        System.out.printf("ยอดสุทธิที่ต้องชำระ: %.2f บาท%n", netTotal);

        payment.setAmount(netTotal);
        boolean success = payment.processPayment();
        System.out.println("สถานะคำสั่งซื้อ: " + (success ? "ชำระเงินเสร็จสมบูรณ์" : "ชำระเงินล้มเหลว"));
        System.out.println("--------------------------------------------------");
        return success;
    }
}
