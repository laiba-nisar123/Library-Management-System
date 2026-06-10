# 📚 Library Management System

![Java](https://img.shields.io/badge/Java-OOP-orange?style=for-the-badge&logo=java)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

> A fully functional **Library Management System** built in **Java**, demonstrating core Object-Oriented Programming concepts including Inheritance, Polymorphism, Abstraction, File Handling, and CRUD Operations.

---

## 📖 Project Overview

This project simulates a real-world library environment where librarians and users can manage books, members, and borrowing records efficiently. The system is designed with a strong focus on **OOP principles**, making the codebase modular, maintainable, and scalable.

Whether you are a student learning Java OOP or exploring how real-world applications are structured, this project serves as a practical and well-organized reference.

---

## ✨ Key Features

- 📌 **Add, Update, Delete, and Search** books and members (Full CRUD)
- 📁 **Persistent Data Storage** using File Handling (`.txt` / `.dat` file extensions)
- 🔄 **Issue and Return** books with proper record tracking
- 👤 **Member Management** — register and manage library members
- 🧱 **Clean OOP Architecture** — easy to extend and maintain
- 💻 **Console-based UI** — simple and interactive menu-driven interface

---

## 🧠 OOP Concepts Used

This project is a hands-on demonstration of the **four pillars of Object-Oriented Programming** in Java:

### 1. 🔗 Inheritance
- A base class (e.g., `Person`) is created with common properties like `name`, `id`, and `contact`.
- Subclasses like `Member` and `Librarian` **inherit** from `Person`, reusing and extending its functionality.
- This avoids code duplication and creates a natural class hierarchy.

```
Person (Base Class)
   ├── Member
   └── Librarian
```

### 2. 🔀 Polymorphism
- Method **overriding** is used so that subclasses provide their own specific implementations of common methods (e.g., `displayInfo()`).
- This allows the program to call the correct method at **runtime** based on the actual object type, making the code flexible and extensible.

### 3. 🔒 Abstraction
- **Abstract classes** and/or **interfaces** are used to define a blueprint for entities like `LibraryEntity`.
- Implementation details are hidden from the user — only the relevant operations are exposed.
- This ensures a clean separation between *what* an object does and *how* it does it.

### 4. 📦 Encapsulation
- All class fields are declared **private**, and accessed via **getters and setters**.
- This protects data integrity and hides internal implementation from outside classes.

---

## 🗂️ File Handling

- All library data (books, members, borrow records) is **saved and loaded** from files using Java's `FileWriter`, `FileReader`, `BufferedWriter`, and `BufferedReader` classes.
- Files are saved with proper extensions (e.g., `books.txt`, `members.dat`) to organize different types of data.
- On every program launch, data is **automatically loaded** from files, ensuring **persistence between sessions**.

---

## ⚙️ CRUD Operations

The system supports full **Create, Read, Update, Delete** operations:

| Operation | Description |
|-----------|-------------|
| ➕ **Create** | Add new books and register new members |
| 📋 **Read** | View all books, members, and borrow records |
| ✏️ **Update** | Edit book details or member information |
| 🗑️ **Delete** | Remove books or members from the system |

---

## 🏗️ Project Structure

```
LibraryManagementSystem/
│
├── src/
│   ├── Main.java                  # Entry point of the application
│   ├── models/
│   │   ├── Person.java            # Abstract base class
│   │   ├── Member.java            # Inherits from Person
│   │   ├── Librarian.java         # Inherits from Person
│   │   └── Book.java              # Book entity class
│   ├── operations/
│   │   ├── BookManager.java       # CRUD for books
│   │   ├── MemberManager.java     # CRUD for members
│   │   └── BorrowManager.java     # Issue/Return logic
│   └── filehandler/
│       └── FileHandler.java       # File read/write operations
│
├── data/
│   ├── books.txt                  # Stored book records
│   └── members.txt                # Stored member records
│
└── README.md
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or above installed
- Any IDE (IntelliJ IDEA, Eclipse, VS Code) or command line

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/your-username/LibraryManagementSystem.git

# 2. Navigate to the project directory
cd LibraryManagementSystem

# 3. Compile the Java files
javac src/*.java src/models/*.java src/operations/*.java src/filehandler/*.java

# 4. Run the application
java -cp src Main
```

---

## 📸 Screenshots

<img width="1126" height="488" alt="image" src="https://github.com/user-attachments/assets/5c23b73a-4f38-4635-9448-746862fbc891" />
<img width="1157" height="775" alt="image" src="https://github.com/user-attachments/assets/55a8d593-9545-406d-8b55-45d8fd8d5202" />


```
===== LIBRARY MANAGEMENT SYSTEM =====
1. Add Book
2. View All Books
3. Search Book
4. Update Book
5. Delete Book
6. Issue Book to Member
7. Return Book
8. Manage Members
9. Exit
======================================
Enter your choice: _
```

---

## 📚 Concepts & Technologies

| Technology / Concept | Details |
|----------------------|---------|
| **Language** | Java |
| **OOP Concepts** | Inheritance, Polymorphism, Abstraction, Encapsulation |
| **File Handling** | FileReader, FileWriter, BufferedReader, BufferedWriter |
| **File Extensions** | `.txt`, `.dat` |
| **Operations** | Full CRUD (Create, Read, Update, Delete) |
| **Design Pattern** | Layered Architecture (Models → Operations → FileHandler) |

---

## 🎯 Learning Outcomes

By building this project, the following skills were strengthened:

- Applying **OOP principles** in a real-world scenario
- Managing **data persistence** without a database using file I/O
- Designing a **structured and modular** Java application
- Implementing a **menu-driven console application** in Java
- Understanding how **inheritance hierarchies** improve code reuse

---

## 🙋‍♂️ Author

**[Laiba Nisar]**
- 🎓 Student | Java Developer
- 📧 75312@students.riphah.edu.pk
- 🔗 [LinkedIn](https://www.linkedin.com/in/laiba-nisar-69a739382/)
- 💻 [GitHub](https://github.com/laiba-nisar123)

---

## 📄 License

This project is licensed under the **Apache netbean** — feel free to use, modify, and distribute it for educational purposes.

---

> ⭐ If you found this project helpful, please consider giving it a **star** on GitHub!
