# 📚 Library Management System

A comprehensive Java-based library management system that helps librarians manage books, members, and transactions efficiently with automated fine calculation.

## ✨ Features

### 📖 Book Management
- Add new books with details (ID, Title, Author, ISBN, Quantity)
- Remove existing books from inventory
- Search books by ID or Title
- Update book quantities
- View complete book catalog

### 👥 Member Management
- Register new members with contact details
- Remove members (only if no books borrowed)
- Search members by ID or Name
- View all registered members


### 🔄 Transaction Management
- Issue books with due date tracking (14 days default)
- Return books with automatic fine calculation (₹10/day)
- View all transactions
- Track member-wise borrowing history
- Identify overdue books automatically

### 📊 Reporting
- Real-time inventory status
- Overdue books report with fine calculation
- Member borrowing statistics

## 🚀 Technologies Used

- **Java 17** - Core programming language
- **IntelliJ IDEA** - IDE for development
- **Git & GitHub** - Version control
- **Collections Framework** - Data storage
- **Java.time API** - Date handling

## 💻 How to Run

### Prerequisites
- JDK 17 or higher installed
- Git installed (optional)

### Steps to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/Aryan/LibraryManagementSystem.git
   cd LibraryManagementSystem
