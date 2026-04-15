# 🧑‍💼 Employee Department Management (Spring Core)

A simple **Spring Core (IoC Container)** based Java application that demonstrates **constructor-based dependency injection** between `Employee` and `Department` classes using an XML configuration.

---

## 🚀 Features

* ✅ Demonstrates **Spring IoC Container**
* ✅ Uses **constructor-based dependency injection**
* ✅ Clear separation of concerns using Java classes
* ✅ XML-based configuration (`applicationContext.xml`)
* ✅ Simple and beginner-friendly project

---

## 🛠️ Tech Stack

* Java
* Spring Core Framework
* Eclipse IDE (recommended)
* XML Configuration

---

## 📂 Project Structure

```
EmployeeDepartment/
│
├── src/
│   ├── com/nit/main/
│   │   └── TestEmployee.java
│   │
│   ├── com/nit/sbeans/
│   │   ├── Employee.java
│   │   └── Department.java
│   │
│   └── com/nit/config/
│       └── applicationContext.xml
```

---

## ⚙️ Configuration

Spring configuration is defined in:

📄 `applicationContext.xml` 

* Defines `Department` bean
* Injects it into `Employee` bean using constructor injection

---

## 🧩 Core Classes

### 🏢 Department Class

* Contains:

  * `deptId`
  * `deptName`

📄 Source: 

---

### 👨‍💻 Employee Class

* Contains:

  * `empId`
  * `empName`
  * `Department` object

📄 Source: 

---

### ▶️ Main Class

Runs the application using Spring container:

📄 `TestEmployee.java` 

* Loads XML configuration
* Retrieves `Employee` bean
* Prints employee details

---

## ▶️ How to Run

1. Clone the repository
2. Open in Eclipse (or any IDE)
3. Ensure Spring libraries are added
4. Update file path in:

   ```java
   FileSystemXmlApplicationContext
   ```
5. Run:

   ```
   TestEmployee.java
   ```

---

## 📌 Output Example

```
EmpID: 12
Emp Name: Satish
Department: Dept ID: 201
Dept Name: IT
```

---

## 💡 Concepts Covered

* Spring IoC Container
* Dependency Injection (DI)
* Constructor Injection
* Bean Configuration (XML)
* Loose Coupling

---

## 📈 Future Improvements

* Switch to **Annotation-based configuration**
* Add **Spring Boot version**
* Integrate with **database (JDBC / JPA)**
* Add REST API layer

---

## 🤝 Contributing

Feel free to fork this repo and improve it 🚀

---

## 📜 License

This project is open-source and free to use.

---

## ✨ Author

Made with 💻 using Spring Core
