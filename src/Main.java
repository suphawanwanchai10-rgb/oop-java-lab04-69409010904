/**
 * Demonstrates Polymorphism and the Open-Closed Principle using
 * Discountable implementations, PaymentMethod subclasses, and CheckoutService.
 */
public class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService();

        // Case 1: MemberDiscount (10%) + CashPayment
        System.out.println("=== Case 1: MemberDiscount (10%) + CashPayment ===");
        Discountable memberDiscount = new MemberDiscount();
        PaymentMethod cashPay = new CashPayment("PAY-001", 500.0);
        checkoutService.checkout(200.0, memberDiscount, cashPay);

        // Case 2: CouponDiscount (20 THB off >= 100 THB) + PromptPayPayment
        System.out.println();
        System.out.println("=== Case 2: CouponDiscount (20 บาท) + PromptPayPayment ===");
        Discountable couponDiscount = new CouponDiscount("COFFEE20", 20.0, 100.0);
        PaymentMethod promptPay = new PromptPayPayment("PAY-002", "089-xxx-1234", 130.0);
        checkoutService.checkout(150.0, couponDiscount, promptPay);

        // Case 3: Minimum spend not met + insufficient cash (validation test)
        System.out.println();
        System.out.println("=== Case 3: ยอดไม่ถึงขั้นต่ำคูปอง + เงินสดไม่พอ ===");
        PaymentMethod insufficientCash = new CashPayment("PAY-003", 50.0);
        checkoutService.checkout(80.0, couponDiscount, insufficientCash);

        // Case 4: Open-Closed Principle - new promotion without changing CheckoutService
        System.out.println();
        System.out.println("=== Case 4: โปรโมชันใหม่ (VIP 20%) โดยไม่ต้องแก้ CheckoutService ===");
        Discountable vipPromo = new MemberDiscount("VIP", 0.20);
        PaymentMethod promptPayVip = new PromptPayPayment("PAY-004", "089-xxx-1234", 200.0);
        checkoutService.checkout(250.0, vipPromo, promptPayVip);
    }
}
