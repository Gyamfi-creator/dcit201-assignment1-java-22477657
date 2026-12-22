# DCIT 201 — Programming I

## Assignment 1: Object-Oriented Programming Principles in Java

**University:** University of Ghana  
**Department:** Department of Computer Science  
**Academic Year:** 2026/2027  
**Semester:** First Semester  
**Student Name:** Gyamfi Justice Yeboah  
**Student ID:** 22477657  
**Course Code:** DCIT 201  

**GitHub Repository:** [https://github.com/Gyamfi-creator/dcit201-assignment1-java-22477657]

## Project Overview

This assignment demonstrates the four fundamental principles of object-oriented programming in Java:

1. Encapsulation — Mobile Money Wallet
2. Inheritance — Transport Fares
3. Polymorphism — Staff Payroll
4. Abstraction — Student Notification Service

Each question is organized into a separate folder and contains the relevant Java classes and a test program.

## Requirements

- Java Development Kit (JDK) 17 or later
- Git
- Visual Studio Code or another Java-compatible editor

## Project Structure

```text
dcit201-assignment1-java-22477657/
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
├── q4-abstraction/
│   ├── Notification.java
│   ├── Schedulable.java
│   ├── SmsNotification.java
│   ├── EmailNotification.java
│   ├── PushNotification.java
│   ├── NotificationService.java
│   └── NotificationTest.java
├── .vscode/
│   └── settings.json
├── .gitignore
└── README.md
```

---

## Question 1: Encapsulation — Mobile Money Wallet

### Description

The MoMoWallet class demonstrates encapsulation by protecting wallet information using private fields and allowing controlled access through public methods.

The system supports deposits, withdrawals, transfers, PIN changes, transaction counting, phone number masking and daily withdrawal limits.

### How to Run

From the main project directory:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Program Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Valid withdrawal: true
Valid transfer: true
Insufficient balance: false
Daily limit exceeded: false
Self transfer: false
Null receiver: false
Zero withdrawal: false
Invalid new PIN: false
Wrong old PIN: false
PIN changed: true
Old PIN after change: false
New PIN at daily limit: true
Above daily limit: false
Caught: Invalid phone number
Caught: Invalid PIN

Final wallets:
Ama Mensah (024****567): GHS 3000.00
Kofi Asare (055****543): GHS 500.00
Ama's transactions: 4
Kofi's transactions: 1
```

### Answers to Theoretical Questions

**Why does the class have no setBalance() method?**

The class does not provide a setBalance() method because the wallet balance should only be modified through controlled operations such as deposits, withdrawals and transfers. Providing a setter would allow external code to bypass the validation rules and modify the balance directly.

**Why does the class have no getPin() method?**

The PIN is confidential information used to authorize wallet transactions. Providing a getPin() method would expose this information to external classes and compromise the security of the wallet.

**What could go wrong if the balance were public?**

If the balance were public, external code could modify it without authorization. This could result in unauthorized funds, negative balances, incorrect transaction records and violations of the daily withdrawal limit.

Encapsulation protects the wallet's internal state and ensures that transactions follow the established rules.

---

## Question 2: Inheritance — Transport Fares

### Description

This program demonstrates inheritance through a transport fare calculation system. The Vehicle superclass contains common attributes and methods, while its subclasses provide specialized functionality.

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Trotro, Taxi and IntercityBus inherit directly from Vehicle. VipBus inherits from IntercityBus, demonstrating multilevel inheritance.

### How to Run

From the main project directory:

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GT-2345-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-3456-24 | Capacity: 45 | Company: Intercity Express
Fare for 20 km: GHS 50.00

Reg: GR-4567-24 | Capacity: 40 | Company: VIP Express | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

### Final Method Compiler Experiment

The following method was temporarily added to the Taxi class:

```java
@Override
public String getRegistrationNumber() {
    return "TEST";
}
```

### Actual Compiler Error

```text
Taxi.java:42: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

### Explanation

The compilation failed because getRegistrationNumber() was declared final in the Vehicle superclass.

A final method can be inherited and called by subclasses but cannot be overridden. This protects the original implementation from being replaced by subclasses.

The temporary method was removed after the experiment, and the program was successfully recompiled and executed.

### Importance of Inheritance

Inheritance allows the subclasses to reuse common attributes and methods from Vehicle instead of duplicating the same code.

Method overriding enables each vehicle type to provide its own fare calculation while preserving the shared structure of the superclass.

---

## Question 3: Polymorphism — Staff Payroll

### Description

The payroll system demonstrates compile-time and runtime polymorphism by managing different employee types through a common Employee superclass.

The system supports salaried employees, hourly employees, commission employees and interns.

### How to Run

From the main project directory:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Program Output

```text
EMP001 | Ama Mensah | Salaried | GHS 3500.00
EMP002 | Kofi Asare | Hourly | GHS 4750.00
EMP003 | Akosua Boateng | Commission | GHS 2800.00
EMP004 | Kwame Owusu | Intern | GHS 1200.00

Total payroll: GHS 12250.00
Default bonus (10%): GHS 350.00
Custom bonus (15%): GHS 525.00

Staff descriptions:
Ama Mensah is paid a fixed amount.
Kofi Asare worked 180.0 hours.
Akosua Boateng sold GHS 10000.00.
Kwame Owusu is paid a fixed amount.
```

### Answers to Theoretical Questions

**Which parts demonstrate compile-time polymorphism?**

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

```java
calculateBonus(Employee e)
calculateBonus(Employee e, double percent)
```

Both methods have the same name but different parameter lists. The compiler determines which method to execute based on the arguments provided.

**Which parts demonstrate runtime polymorphism?**

Runtime polymorphism is demonstrated through method overriding in the employee subclasses.

The calculatePay() method is overridden in HourlyEmployee and CommissionEmployee to provide different salary calculations.

The getRole() method is overridden in HourlyEmployee, CommissionEmployee and Intern to return their respective roles.

Java determines which implementation to execute based on the actual object at runtime.

**Why does each employee print the correct role even though the array type is Employee[]?**

Although the array is declared as Employee[], each object retains its actual runtime type.

When getRole() and calculatePay() are called, Java selects the appropriate method implementation based on the actual object.

This process is known as dynamic binding or dynamic method dispatch. It allows different employee types to respond differently to the same method call.

---

## Question 4: Abstraction — Student Notification Service

### Description

The notification service demonstrates abstraction through an abstract class and an interface.

The system supports SMS, email and push notifications, with different recipient validation rules, costs and scheduling capabilities.

### How to Run

From the main project directory:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Program Output

```text
Sending notifications:
SMS | To: 0241234567 | Message: Lecture starts at 8 AM. | Cost: GHS 0.05
Email | To: student@example.com | Message: Assignment reminder. | Cost: GHS 0.00
Push | To: tok_12345678 | Message: New course announcement. | Cost: GHS 0.00
Failed SMS: invalid recipient 12345
Failed Email: invalid recipient student@example
Failed Push: invalid recipient tok_123
SMS | To: 0559876543 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10

Total cost: GHS 0.15

Scheduling notifications:
SMS to 0241234567 scheduled for 2026-12-22 08:00
Email to student@example.com scheduled for 2026-12-22 08:00
SMS to 0559876543 scheduled for 2026-12-22 08:00
```

### Abstract Class Compiler Experiment

The following statement was temporarily added to the main method of NotificationTest:

```java
Notification n = new Notification("test", "Hello");
```

### Actual Compiler Error

```text
NotificationTest.java:12: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("test", "Hello");
                         ^
1 error
```

### Explanation

The compilation failed because Notification is an abstract class. Java does not allow abstract classes to be instantiated directly.

Objects must instead be created from concrete subclasses that provide implementations for the required abstract methods.

The temporary statement must be removed from the final source code.

### Why is Notification an abstract class?

Notification is an abstract class because all notification types share common attributes and behavior, including the recipient, message, constructor, getters and send() method.

However, each notification type has different validation rules, channel names and costs. The abstract methods allow each subclass to provide its own implementation.

### Why is Schedulable an interface?

Schedulable is an interface because scheduling is an additional capability that is not required by every notification type.

SMS and email notifications support scheduling and therefore implement the Schedulable interface. Push notifications do not implement the interface because they are not required to support scheduling.

The interface defines a common contract for classes that provide scheduling functionality.

### Importance of Abstraction

Abstraction allows NotificationService to interact with the general Notification type without depending directly on the internal implementation of each notification channel.

This reduces unnecessary complexity and makes the system easier to maintain and extend.

The notification service simulates sending and scheduling notifications rather than delivering actual messages.

---

## AI Usage Declaration

I carried out this work on my own. ChatGPT was only used to assist me in correcting errors in the Java implementation code and example test programs, and to explain some object-oriented programming concepts. I compiled and executed the programs in Visual Studio Code, verified their outputs, corrected the errors, and performed the required compiler experiments.
---

## Conclusion

This assignment demonstrates the practical application of the four fundamental principles of object-oriented programming in Java.

Encapsulation protects an object's internal data, inheritance promotes code reuse, polymorphism allows objects to provide different implementations of common methods, and abstraction separates essential functionality from implementation details.

Together, these principles support the development of modular, reusable and maintainable software.