# Car-Garage-Billing
# 🚗 Janta Car Service Center – Garage Billing System

## 📌 Project Overview
The **Janta Car Service Center – Garage Billing System** is a console-based Java application developed to manage customer details, car information, available garage services, and service billing.

The application allows users to register customers with their car details, select multiple services, and automatically generate an invoice with the total amount.

This project is developed using Core Java concepts and Java Collections Framework.

## ✨ Features
- Add new customers with their personal and car details.
- Store customer records using `HashMap`.
- Display available garage services.
- Select multiple services for a customer.
- Automatically calculate the total service amount.
- Generate and print customer invoices.
- Validate customer car numbers before generating invoices.
- Handle invalid menu and service selections.

## 🛠️ Technologies Used
- **Programming Language:** Java
- **Concepts:** OOP (Encapsulation, Constructors, Objects)
- **Collections Framework:** ArrayList, List, HashMap, Map
- **Input Handling:** Scanner
- **IDE:** Eclipse IDE
- **JDK:** Java

## 📂 Project Structure
```text
GarageBillingSystem/
│
├── src/
│   └── com/
│       └── tka/
│           └── project/
│               ├── Car.java
│               ├── Customer.java
│               ├── Service.java
│               ├── Invoice.java
│               ├── GarageService.java
│               └── GarageBillingApp.java
│
└── README.md
```

## ⚙️ Available Garage Services
| Service | Price |
|---|---:|
| Car Wash | ₹500 |
| Oil Change | ₹700 |
| Wheel Alignment | ₹300 |
| Tyre Replacement | ₹3000 |
| Puncture | ₹50 |

## ▶️ How to Run the Project
1. Clone or download this repository.
2. Open Eclipse IDE.
3. Import the project into Eclipse.
4. Make sure Java JDK is installed.
5. Open `GarageBillingApp.java`.
6. Run the application as a Java Application.

## 💻 Application Menu
```text
---------------Janta Car Service Center---------------

1. Add Customer
2. Display Services
3. Exit

Enter your Choice:
```

### Sample Invoice Output
```text
---------------Invoice---------------

Customer: Rahul | Phone: 9876543210 | Car: Swift | Number: MH12AB1234

Services:
1 Car Wash: ₹500.0
2 Oil Change: ₹700.0
3 Puncture: ₹50.0

Total Amount: ₹1250.0

---------------Thank You---------------
```

## 📚 Java Concepts Practiced
- Classes and Objects
- Encapsulation
- Constructors
- Object Composition (Has-A Relationship)
- ArrayList and List
- HashMap and Map
- Loops and Conditional Statements
- Switch Case
- Scanner Class
- Method Creation and Method Calling

## 🎯 Project Objective
The main objective of this project is to understand how Core Java and OOP concepts can be used to develop a real-world console-based application.
It provides practical experience in managing customer information, handling multiple services, and generating bills using Java Collections.

---

**Developed as a Java Full Stack Learning Project.**
