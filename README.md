# oop-java-lab04-69409010904

**[Lab 04] Polymorphism, Abstract Class และ Interface: ระบบส่วนลดและชำระเงิน**  
รหัสนักศึกษา: `69409010904`

## โครงสร้างโปรเจกต์

```text
oop-java-lab04-69409010904/
├── .gitignore
├── README.md
├── assets/
│   └── output.png
└── src/
    ├── Discountable.java
    ├── MemberDiscount.java
    ├── CouponDiscount.java
    ├── PaymentMethod.java
    ├── CashPayment.java
    ├── PromptPayPayment.java
    ├── CheckoutService.java
    └── Main.java
```

## การทำงานของ Polymorphism และ Open-Closed Principle

ในโปรเจกต์นี้คลาส `CheckoutService` ถูกออกแบบให้รับพารามิเตอร์เป็น **Abstraction** คือ Interface `Discountable` และ Abstract Class `PaymentMethod` แทนการผูกติดกับคลาสลูกโดยตรง:

1. **Polymorphism ฝั่งส่วนลด (`Discountable`)**:
   - `CheckoutService` เรียกเพียง `discount.applyDiscount(totalAmount)`
   - ขณะรันจริง (Runtime / Dynamic Binding) Java จะเลือกเมธอดของคลาสที่ส่งเข้ามา เช่น `MemberDiscount` (ลดเป็นเปอร์เซ็นต์) หรือ `CouponDiscount` (ลดจำนวนเงินคงที่เมื่อยอดถึงขั้นต่ำ)
2. **Polymorphism ฝั่งชำระเงิน (`PaymentMethod`)**:
   - `CheckoutService` กำหนดยอดผ่าน `payment.setAmount(netTotal)` และเรียก `payment.processPayment()`
   - ระบบจะทำงานตามคลาสลูกจริง ได้แก่ `CashPayment` (คำนวณเงินทอน) หรือ `PromptPayPayment` (ตรวจสอบยอดโอนผ่าน QR Code)
3. **Open-Closed Principle (OCP)**:
   - หากมีโปรโมชันส่วนลดใหม่หรือช่องทางชำระเงินใหม่ในอนาคต เพียงสร้างคลาสใหม่ที่ `implements Discountable` หรือ `extends PaymentMethod` โดย**ไม่ต้องแก้ไขโค้ดภายใน `CheckoutService` เลย**

## วิธีคอมไพล์และรันโปรแกรม

```bash
javac -encoding UTF-8 -d out src/*.java
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out Main
```

## ภาพผลลัพธ์การรันโปรแกรม (Output)

![Checkout Output](assets/output.png)
