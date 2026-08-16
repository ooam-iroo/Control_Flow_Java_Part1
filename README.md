<div align="center">

# 🔢 Number Sign Checker

### Check Whether a Number Is Positive, Negative, or Zero

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Console-Application-222222?style=for-the-badge" alt="Console Application">
</p>

</div>

---

## 📌 About

**Number Sign Checker** is a simple Java console program that reads a number and determines whether it is:

* 🟢 Positive
* 🔴 Negative
* ⚪ Zero

The program continuously accepts numbers and checks their sign using conditional statements.

---

## ⚙️ How It Works

The program asks the user to enter a number:

```text
Enter a Number: 25
Positive
-----------------
```

For a negative number:

```text
Enter a Number: -10
Negative
-----------------
```

For zero:

```text
Enter a Number: 0
Zero
-----------------
```

---

## 🧠 Logic

The program uses `if`, `else if`, and `else` to determine the result:

```java
if (number > 0)
    System.out.println("Positive");
else if (number < 0)
    System.out.println("Negative");
else
    System.out.println("Zero");
```

The input process runs continuously inside a `while (true)` loop.

---

## 🛠️ Concepts

* ☕ Java
* `Scanner`
* `long`
* `while` loop
* `if / else if / else`
* Comparison operators
* Console input/output

---

## 📂 Project Structure

```text
Number-Sign-Checker-Java
│
├── src/
│   └── ControlFlow.java
│
├── .idea/
├── .gitignore
└── ControlFlowPart1.iml
```

---

## ▶️ Run

Compile:

```bash
javac src/ControlFlow.java
```

Run:

```bash
java -cp src ControlFlow
```

---

<div align="center">

### 🔢 Positive. Negative. Zero.

</div>
