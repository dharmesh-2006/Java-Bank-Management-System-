# Java-Bank-Management-System-
A console-based banking application built in Java that simulates core banking operations — customer registration, account management, deposits, withdrawals, balance inquiries, and money transfers — through an interactive menu-driven interface.



# 📖 About
This project demonstrates fundamental Object-Oriented Programming (OOP) concepts in Java including encapsulation, class relationships, and modular design. It models a real-world banking workflow where a bank manages multiple customers and their accounts.
Built as a learning project to practice:

OOP principles (classes, objects, encapsulation)
Java Collections (ArrayList, List)
Console I/O with Scanner
Inter-class communication and method delegation

# Diagram, description, and features.
<img width="797" height="616" alt="Screenshot 2026-06-01 200720" src="https://github.com/user-attachments/assets/27cb4b85-350b-43c0-afad-53453678a509" />


# ✨ Features
<img width="780" height="459" alt="Screenshot 2026-06-01 201247" src="https://github.com/user-attachments/assets/dcce4e39-a703-438f-9e3f-43d15e9d262d" />

# Customer
Holds personal details of a bank customer. Provides getters for read access and setters to update email and phone number.
# Acount (Account)
Manages a single bank account. Linked to a Customer object. Provides deposite(), withdraw(), and cheakbalance() methods with input validation.
# Bank
The central class. Maintains separate lists of Customer and Acount objects. Handles lookup (findCustomer, findAcount) and orchestrates the transfermoney() operation between accounts.
# mainBank
The application entry point. Contains the interactive CLI menu loop and static helper methods for each banking operation (register, create, deposit, withdraw, transfer, etc.).


# sample output.
<img width="448" height="389" alt="Screenshot 2026-06-01 201646" src="https://github.com/user-attachments/assets/7c336f54-1a35-400b-b927-b08b73578141" />
