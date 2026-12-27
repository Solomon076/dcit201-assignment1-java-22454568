# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** Solomon Mawuli Otsyina
- **Student ID:** 22454568
- **Repository:** https://github.com/Solomon076/dcit201-assignment1-java-22454568

---

## How to Run Each Question

Each question is in its own folder and has no `package` statements. Compile and run each one from inside its own folder. The code requires Java 16 or later. I tested it with Java 25.

- **Question 1 (Encapsulation):**
  ```bash
  cd q1-encapsulation
  javac *.java
  java WalletTest
  ```
- **Question 2 (Inheritance):**
  ```bash
  cd q2-inheritance
  javac *.java
  java VehicleTest
  ```
- **Question 3 (Polymorphism):**
  ```bash
  cd q3-polymorphism
  javac *.java
  java PayrollTest
  ```
- **Question 4 (Abstraction):**
  ```bash
  cd q4-abstraction
  javac *.java
  java NotificationTest
  ```

---

## Question 1: Encapsulation (Mobile Money Wallet)

### Output
```text
Created: Ama Mensah (024****567): GHS 0.00
Created: Kofi Boateng (020****321): GHS 0.00

1. Valid deposit of 3000 to Ama: true
2. Invalid deposit of -50 to Ama: false
3. Withdraw 100 with wrong PIN: false
4. Withdraw 200 with correct PIN: true
5. Transfer 300 Ama -> Kofi: true
6. Transfer to the same wallet: false
7. Transfer to null: false
8. Withdraw 10000 (more than balance): false
9. Withdraw 4600 (breaks daily limit): false
10. Change PIN with wrong old PIN: false
11. Change PIN 1234 -> 5555: true
12. Withdraw 100 with old PIN: false
13. Withdraw 100 with new PIN: true
14. Caught: Phone number must be 10 digits starting with 0
15. Caught: PIN must be exactly 4 digits

Ama Mensah (024****567): GHS 8400.00 | transactions: 5
Kofi Boateng (020****321): GHS 800.00 | transactions: 2
```

### In Your README

**Why `MoMoWallet` has no `setBalance()` and no `getPin()`:**

- **No `setBalance()`:** The balance can only change through `deposit()`, `withdraw()` and `transfer()`. These methods enforce the business rules (positive amounts, correct PIN, sufficient funds and the daily withdrawal limit) and keep `transactionCount` accurate. A `setBalance()` method would let any code bypass all of these checks and set the balance to any value.
- **No `getPin()`:** The PIN is sensitive authentication data. If code outside the class could read it, the PIN could be exposed in logs, printed output or other parts of the application. The class only needs to check whether an entered PIN is correct, and it does this internally through the private helper method `pinMatches()`.

**What could go wrong if `balance` were `public`:**
If `balance` were public, any code outside `MoMoWallet` could write `wallet.balance = 1000000;` or `wallet.balance = -500;` directly. Users could create money from nothing, bypass the PIN check and the GHS 5,000 daily limit, and leave `withdrawnToday` and `transactionCount` out of step with the real activity. Bugs would also be very hard to trace, because any line in the program could change the balance.

---

## Question 2: Inheritance (Transport Fares)

### Output
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 21.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 45.60

Reg: GN-4321-22 | Capacity: 50 | Company: Metro Mass
  Fare for 20 km: GHS 50.00

Reg: GE-9999-25 | Capacity: 40 | Company: STC | Wi-Fi: Yes
  Fare for 20 km: GHS 90.00
```

### In Your README

**Class hierarchy:**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Compiler error when trying to override `getRegistrationNumber()` in `Taxi`:**
```text
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }}
                  ^
  overridden method is final
1 error
```

**Explanation:**
`getRegistrationNumber()` is declared `final` in `Vehicle`. In Java, a `final` method cannot be overridden by any subclass. This guarantees that a vehicle's registration number stays consistent across the whole hierarchy. Subclasses inherit the method and can call it, but they cannot change it to return a different or fake registration number.

---

## Question 3: Polymorphism (Staff Payroll)

### Output
```text
--- Staff ---
S001 | Kwame Asante | Salaried | GHS 4500.00
S002 | Efua Owusu | Hourly | GHS 4750.00
S003 | Yaw Darko | Commission | GHS 3500.00
S004 | Abena Sarpong | Intern | GHS 1200.00

Total payroll: GHS 13950.00
Default bonus (10%) for Kwame Asante: GHS 450.00
Bonus (20%) for Kwame Asante: GHS 900.00

--- Descriptions ---
Kwame Asante is on a fixed amount.
Efua Owusu worked 180.0 hours.
Yaw Darko sold GHS 30000.00 worth of goods.
Abena Sarpong is on a fixed amount.
```

### In Your README

**Compile-time polymorphism (method overloading):**
The two `calculateBonus` methods in `Payroll`, namely `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`, have the same name but different parameter lists. The compiler chooses which one to call from the number and types of the arguments, before the program runs.

**Run-time polymorphism (method overriding):**
- `calculatePay()` is overridden in `HourlyEmployee` and `CommissionEmployee`.
- `getRole()` is overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`.
- `toString()` is overridden in `Employee`.

Calls such as `e.calculatePay()` in `Payroll.totalPayroll()` and `e.toString()` in `PayrollTest` are resolved while the program runs, based on the actual object.

**Why each employee prints the correct role even though the array type is `Employee[]`:**
The array type `Employee[]` only tells the compiler which methods it may allow (`getRole()`, `calculatePay()`, `toString()`). At run time, the JVM uses **dynamic method dispatch** to look at the real object in memory (an `Employee`, `HourlyEmployee`, `CommissionEmployee` or `Intern`) and calls that class's version of the method. `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading the fields directly, so each object shows its own role and pay.

---

## Question 4: Abstraction (Student Notification Service)

### Output
```text
--- Sending ---
[SMS] To: 0241234567 | Message: Exam starts at 9am | Cost: GHS 0.05
[SMS] To: 0201112222 | Message: Registration closes on Friday.... | Cost: GHS 0.10
[Email] To: ama@st.ug.edu.gh | Message: Fee statement ready | Cost: GHS 0.00
[Push] To: tok_abcdef123456 | Message: New notice posted | Cost: GHS 0.00
FAILED [SMS]: invalid recipient '12345'
FAILED [Email]: invalid recipient 'kofi.example.com'

Total cost: GHS 0.15

--- Scheduling ---
SMS to 0241234567 scheduled for 2026-10-05 08:00
SMS to 0201112222 scheduled for 2026-10-05 08:00
Email to ama@st.ug.edu.gh scheduled for 2026-10-05 08:00
Skipped [Push] tok_abcdef123456
Skipped [SMS] 12345
Skipped [Email] kofi.example.com
```

### In Your README

**Compiler error when trying `new Notification(...)` in `main`:**
```text
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

**Explanation:**
`Notification` is declared `abstract` and has three abstract methods (`getChannel()`, `isValidRecipient()` and `getCost()`) with no bodies. Java cannot create an object whose behaviour is undefined, so it refuses to instantiate the class. Only concrete subclasses that implement all three methods (`SmsNotification`, `EmailNotification` and `PushNotification`) can be created.

**Why `Notification` is an abstract class while `Schedulable` is an interface:**
- **`Notification` (abstract class):** It describes what every notification *is*. All notifications share state (`private final recipient` and `message`), a constructor, getters and the template method `send()`. An interface cannot hold instance fields or a constructor, so an abstract class is the right tool.
- **`Schedulable` (interface):** It describes a capability that only *some* notifications have. SMS and email can be scheduled, but push cannot. A class can extend only one class but can implement many interfaces, so any class can opt in to scheduling without being forced into it. `NotificationService` uses `n instanceof Schedulable` to find the notifications that can be scheduled.

---

## AI Tool Usage Statement

I used an AI assistant (Claude,) during this assignment. I used it to  help me debug compiler errors and Git problems. I created each file myself, compiled and ran every program, and made the corrections needed to get the outputs above. I have read through the code and understand how it works.