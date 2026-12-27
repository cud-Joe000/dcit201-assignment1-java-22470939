# DCIT 201 Assignment 1 — Java

**Full name:** Cudjoe Elliot  
**Student ID:** 22470939  
**Public repository:** https://github.com/cud-Joe000/dcit201-assignment1-java-22470939

## Run the programs

From the repository root, open PowerShell and run:

```text
cd q1-encapsulation
javac *.java
java WalletTest

cd ../q2-inheritance
javac *.java
java VehicleTest

cd ../q3-polymorphism
javac *.java
java PayrollTest

cd ../q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 — Encapsulation output

```text
Valid deposit 1000: true
Invalid deposit -50: false
Wrong-PIN withdrawal: false
Successful withdrawal 300: true
Transfer 400: true
Withdrawal larger than balance: false
Withdrawal breaking daily limit: false
PIN change: true
Withdrawal with new PIN: true
Invalid phone caught: Invalid phone number: must be 10 digits starting with 0.
Final Ama: Ama Mensah (024****567): GHS 200.00
Final Kwame: Kwame Boateng (055****321): GHS 400.00
```

### In your README — Encapsulation

The class has no `setBalance()` because balance changes must follow the wallet rules in `deposit()`, `withdraw()` and `transfer()`. There is no `getPin()` because exposing the PIN would allow code outside the wallet to read it directly. If `balance` were public, any code could change it without validation, deposit or withdraw an invalid amount, create a negative or inconsistent balance, bypass the daily limit and transaction count, and make it much harder to enforce the wallet rules.

## Question 2 — Inheritance output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | Fare for 20 km: GHS 21.00
Reg: GT-2000-20 | Capacity: 4 | A/C: Yes | Fare for 20 km: GHS 45.60
Reg: AS-7788-22 | Capacity: 45 | Company: Metro Mass | Fare for 20 km: GHS 50.00
Reg: VR-9001-26 | Capacity: 30 | Company: VVIP Jeoun | Wi-Fi: Yes | Fare for 20 km: GHS 82.50
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Attempt to override `getRegistrationNumber()`

A compiler attempt in `Taxi` was:

```java
@Override
public String getRegistrationNumber() {
    return super.getRegistrationNumber();
}
```

The compiler error was:

```text
Taxi.java: ... getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

It happens because `getRegistrationNumber()` is declared `final` in `Vehicle`, so subclasses are prohibited from changing or replacing that method.

## Question 3 — Polymorphism output

```text
EMP001 | Ama Mensah | Role: Salaried | Pay: GHS 3500.00
EMP002 | Kofi Asare | Role: Hourly | Pay: GHS 5250.00
EMP003 | Abena Osei | Role: Commission | Pay: GHS 2400.00
INT001 | Yaw Boateng | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 12350.00
10% bonus for Ama: GHS 350.00
15% bonus for Ama: GHS 525.00
Ama Mensah is on a fixed amount.
Kofi Asare worked 170.0 hours.
Abena Osei sold GHS 5000.00.
Yaw Boateng is on a fixed amount.
```

### In your README — Polymorphism

Compile-time polymorphism appears in `Payroll.calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`, because the method call is selected by the Java compiler according to the number and types of arguments. It also appears in the overloaded payroll methods by name and signature.

Run-time polymorphism appears when `Employee[]` contains `HourlyEmployee`, `CommissionEmployee` and `Intern`. Calls to `calculatePay()` and `getRole()` are dispatched to the most specific override in the actual object. `Employee.toString()` calls these virtual methods and therefore returns the correct role and pay for each object even though the array variable type is `Employee[]`.

## Question 4 — Abstraction output

```text
SMS to 0241234567 | Examination timetable has been... | Cost: GHS 0.05
Email to student@ug.edu.gh | Please check the faculty notic... | Cost: GHS 0.00
Push to tok_device12345 | Your result is ready. | Cost: GHS 0.00
FAIL: Invalid SMS recipient: 123
SMS to 0557654321 | This notice is deliberately lo... | Cost: GHS 0.10
Total valid notification cost: GHS 0.15
SMS scheduled for 2026-12-30 09:00 to 0241234567
Email scheduled for 2026-12-30 09:00 to student@ug.edu.gh
SMS scheduled for 2026-12-30 09:00 to 0557654321
```

### In your README — Abstraction

An attempted test statement:

```java
new Notification("0241234567", "Test notice");
```

produces this compiler error:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is abstract because it represents a general notification and leaves channel-specific recipient validation, channel names and cost calculation to subclasses. It can still provide shared fields and a shared `send()` implementation.

`Schedulable` is an interface because scheduling is an optional capability rather than an identity or shared implementation. SMS and email implement scheduling; push notifications do not. The interface lets `NotificationService` ask whether each notification supports scheduling using `instanceof Schedulable`.

## AI tool statement

I used ChatGPT as a learning and support tool during this assignment. It helped me understand Java object-oriented programming concepts, review my code, identify potential errors, explain compiler messages, and verify calculations and program outputs. I reviewed the feedback and made decisions about the implementation myself. I am responsible for understanding the submitted code and explaining it during the demonstration.
