# DCIT 201 – Java Programming Assignment 1

**Student Name:** Christian Amponsah  
**Student ID:** 22483838
**GitHub Repository:** To be added after creating the GitHub repository.

## Project Overview

This project contains solutions to four questions covering important Object-Oriented Programming concepts in Java:

1. **Question 1:** Encapsulation
2. **Question 2:** Inheritance
3. **Question 3:** Polymorphism
4. **Question 4:** Abstraction

Each question is organized in its own folder and includes Java source files and the necessary test class.
## How to Run the Project

Make sure Java JDK is installed on your computer.

Open the terminal in the project folder and follow these instructions.

### Question 1 – Encapsulation

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 – Inheritance

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 – Polymorphism

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 – Abstraction

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

**Note:** Run each question separately. If you want to run another question, return to the main project folder first.
## Question 1: Encapsulation (Mobile Money Wallet)

### 1. Why does the class have no `setBalance()` and no `getPin()`?

The `MoMoWallet` class does not provide a `setBalance()` method because the balance should not be changed directly from outside the class. All balance changes must happen through methods such as `deposit()`, `withdraw()`, and `transfer()`. These methods check the transaction rules before updating the balance.

The class does not provide a `getPin()` method because the PIN is private and confidential. Exposing the PIN could allow other parts of the program to access sensitive information and compromise the security of the wallet.
### 2. What could go wrong if the balance were public?

If the balance were public, other classes could change it directly without following the wallet's rules. For example, someone could increase or decrease the balance without making a valid deposit or withdrawal.

This could lead to incorrect balances, unauthorized transactions, and violation of the daily transaction limit.

Therefore, keeping the balance private protects the data and ensures that all transactions pass through the appropriate methods.
### 3. Program Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0.

--- FINAL WALLET DETAILS ---
Ama Mensah (024****567): GHS 5500.00
Kwame Asare (055****543): GHS 500.00

Wallet 1 transactions: 3
Wallet 2 transactions: 1
```
## Question 2: Inheritance and Polymorphism

### 1. Class Hierarchy

```text
                 Vehicle
              /     |      \
          Trotro   Taxi   IntercityBus
                              |
                            VipBus
```

- `Trotro`, `Taxi`, and `IntercityBus` inherit from `Vehicle`.
- `VipBus` inherits from `IntercityBus`.

### 2. Experiment with the final Method

The `getRegistrationNumber()` method in the `Vehicle` class is declared as `final`.

I attempted to override this method in the `Taxi` class.

**Code Attempted:**

```java
@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}
```

**Compiler Error:**

The compiler reports an error because a final method cannot be overridden by a subclass.

**Explanation:**

In Java, the `final` keyword prevents a method from being overridden by subclasses. Since `getRegistrationNumber()` is declared as final in the `Vehicle` class, the `Taxi` class cannot provide its own implementation of that method.
### 3. Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
Fare for 20 km: GHS 21.0
--------------------------------
Reg: GR-5678-24 | Capacity: 4 | Air-conditioned: true
Fare for 20 km: GHS 66.0
--------------------------------
Reg: GR-9012-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GHS 70.0
--------------------------------
Reg: GR-3456-24 | Capacity: 40 | Company: STC | Wi-Fi: true
Fare for 20 km: GHS 135.0
--------------------------------
```
## Question 3: Polymorphism

### 1. Which parts demonstrate compile-time and runtime polymorphism?

**Compile-time polymorphism:**

The overloaded `calculateBonus()` methods in the `Payroll` class demonstrate compile-time polymorphism.

One method accepts an `Employee` object, while the other accepts an `Employee` object and a percentage. Java determines which method to call based on the arguments supplied.

**Runtime polymorphism:**

Runtime polymorphism is demonstrated when subclasses such as `HourlyEmployee`, `CommissionEmployee`, and `Intern` override methods inherited from the `Employee` class, such as `calculateSalary()` and `getDescription()`.

When these methods are called through an `Employee` reference, Java executes the version belonging to the actual object at runtime.

### 2. Why does the Employee[] array work?

The `Employee[]` array works because `HourlyEmployee`, `CommissionEmployee`, and `Intern` inherit from the `Employee` class.

This means each subclass object can be stored in an array of type `Employee`.

Java then uses runtime polymorphism to execute the correct overridden methods for each object.
### 3. Program Output

```text
Kofi 10% Bonus: GHS 500.0
Kofi 15% Bonus: GHS 750.0

===== TOTAL PAYROLL =====
GHS 14950.0

===== EMPLOYEE BONUSES =====
Kofi Bonus: GHS 500.0
Ama Bonus: GHS 525.0
Yaw Bonus: GHS 350.0
Abena Bonus: GHS 120.0

===== EMPLOYEE DESCRIPTIONS =====
Kofi is a salaried employee.
Ama is an hourly employee.
Yaw is a commission employee.
Abena is an intern.
```
## Question 4: Abstraction

### 1. What happens when you try `new Notification(...)`?

The compiler produces an error because `Notification` is an abstract class.

In Java, an abstract class cannot be instantiated directly. It is designed to serve as a parent class for other classes.

Instead, we create objects from concrete subclasses such as `SmsNotification`, `EmailNotification`, and `PushNotification`.

### 2. Why is Schedulable an interface?

`Schedulable` is an interface because it defines a capability that certain notification types can implement.

Both `SmsNotification` and `EmailNotification` implement the `Schedulable` interface because they support scheduling.

However, `PushNotification` does not implement it because it is not required to support scheduling.

This allows different notification classes to share the scheduling capability without forcing every notification type to implement it.
### 3. Program Output

```text
===== SENDING NOTIFICATIONS =====
Channel: SMS | Recipient: 0241234567 | Message: Your MoMo transaction was succ... | Cost: GHS 0.05
Channel: SMS | Recipient: 0551234567 | Message: This is a very long SMS messag... | Cost: GHS 0.1
Failed: Invalid recipient.
Channel: Email | Recipient: student@example.com | Message: Your registration was successf... | Cost: GHS 0.0
Failed: Invalid recipient.
Channel: Push | Recipient: tok_123456789 | Message: You have received a new notifi... | Cost: GHS 0.0
Failed: Invalid recipient.
Total cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2026-12-26 09:00
SMS scheduled for 2026-12-26 09:00
Email scheduled for 2026-12-26 09:00
```