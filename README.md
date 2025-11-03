# 🍽️ Restaurant Ordering Application

A simple Java console-based restaurant ordering application that implements OOP concepts, Arrays, Strings, and Decision Structures.

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

---

## 📋 Description

This is a food and beverage ordering system for restaurants built using Java. Developed as Assignment 1 for Desktop-Based Programming course, this application demonstrates the implementation of fundamental Java programming concepts.

---

## ✨ Features

### 🎯 Operation Modes
- **Manual Input**: Users can enter orders interactively
- **Demo Scenarios**: 4 pre-configured scenarios for demonstration

### 💰 Automatic Calculations
- 10% tax from subtotal
- Service charge Rp 20,000
- 10% discount for purchases > Rp 100,000
- Buy 1 get 1 free promo for beverages when purchase > Rp 50,000

### 🔄 Special Features
- **Merge Duplicate**: Automatically combines duplicate item orders
- **Case-Insensitive Search**: Menu search is case-insensitive
- **Formatted Receipt**: Well-formatted payment receipt

---

## 📦 Restaurant Menu

### Food 🍛
| Item | Price |
|------|-------|
| Special Fried Rice | Rp 25,000 |
| Nasi Padang | Rp 30,000 |
| Seafood Fried Noodles | Rp 28,000 |
| Honey Grilled Chicken | Rp 35,000 |
| Chicken Satay (10 sticks) | Rp 32,000 |
| Gado-Gado | Rp 20,000 |

### Beverages 🥤
| Item | Price |
|------|-------|
| Sweet Iced Tea | Rp 5,000 |
| Orange Juice | Rp 7,000 |
| Avocado Juice | Rp 15,000 |
| Milk Coffee | Rp 12,000 |
| Cappuccino | Rp 18,000 |
| Thai Tea | Rp 10,000 |

---

## 🛠️ Technology

- **Language**: Java 11+ (Tested: Java 25.0.1)
- **Build Tool**: Make
- **Packages**: `com.restoran.app`, `com.restoran.util`
- **IDE**: Any Java IDE (VS Code, IntelliJ IDEA, Eclipse)

---

## 📁 Project Structure

```
tugas-1/
│
├── src/
│   └── com/
│       └── restoran/
│           ├── app/
│           │   ├── Main.java              # Application entry point & orchestration
│           │   └── Menu.java              # Menu item model & menu operations
│           └── util/
│               ├── UIUtil.java            # UI/Display utilities
│               ├── BillingUtil.java       # Billing/Calculation utilities
│               ├── OrderUtil.java         # Order management utilities
│               ├── InputUtil.java         # Input parsing utilities
│               └── ScenarioUtil.java      # Demo scenario utilities
│
├── bin/                                   # Compiled files
├── Makefile                               # Build automation
├── restoran                               # Executable
├── .gitignore                            # Git ignore
├── README.md                              # This documentation
└── PRESENTASI.md                         # Presentation documentation (Indonesian)
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 11 or higher (any version up to Java 25+)
- Make (optional, for easy build management)

### Quick Start

#### Using Makefile (Recommended)

```bash
# 1. Clone or download project
cd tugas-1

# 2. Build and create executable
make exec

# 3. Run the application
./restoran
```

#### Other Make Commands

```bash
make help      # Show help
make build     # Compile to bin/
make start     # Run (without recompiling)
make run       # Compile and run
make clean     # Clean build artifacts
```

### Manual Compilation

```bash
# Compile all source files (app package + util package)
javac -d bin src/com/restoran/app/*.java src/com/restoran/util/*.java

# Run
java -cp bin com.restoran.app.Main

# Verify compilation
ls -la bin/com/restoran/app/
ls -la bin/com/restoran/util/
```

---

## 💻 Usage

### Mode 1: Manual Input

```
Your choice (1/2) [Enter for demo]: 1

>> ORDER FORM
Enter your order (maximum 4 items)
Format: Menu Name = Quantity
Example: Nasi Padang = 2

Order 1 (or press Enter to finish): Special Fried Rice = 2
Order 2 (or press Enter to finish): Sweet Iced Tea = 3
Order 3 (or press Enter to finish):
```

### Mode 2: Demo Scenarios

```
Your choice (1/2) [Enter for demo]: 2

Or press Enter for demo
```

---

## 📊 Sample Output

```
=================================================================
                          STRUK PESANAN
=================================================================

1. Nasi Goreng Spesial x2  @Rp     25,000 = Rp     50,000
2. Es Teh Manis          x3  @Rp      5,000 = Rp     15,000
-----------------------------------------------------------------
Subtotal:                             Rp     65,000
Pajak (10%):                          Rp      6,500
Biaya Pelayanan:                      Rp     20,000
-----------------------------------------------------------------
Total Sebelum Diskon:                 Rp     91,500

SELAMAT! Anda mendapat BELI 1 GRATIS 1 untuk minuman
Promo: Es Teh Manis GRATIS!
Potongan Promo Minuman:               Rp      5,000
-----------------------------------------------------------------
=================================================================
TOTAL PEMBAYARAN:                     Rp     86,500
=================================================================
                Terima kasih atas kunjungan Anda!
=================================================================
```

---

## 🎓 Implemented Concepts

### 1. OOP (Object-Oriented Programming)
- **Encapsulation**: Private attributes, public getters
- **Class & Object**: Menu class, Main class
- **Constructor**: Object initialization
- **Method**: Static methods, instance methods

### 2. Data Types & Variables
- **Primitive**: `int`, `double`, `boolean`
- **Reference**: `String`, `Menu`, `Scanner`
- **Array**: `Menu[]`, `String[]`, `int[]`
- **Constants**: `final` keyword

### 3. Array & String
- Array of objects and primitives
- Parallel arrays pattern
- String operations: `equals()`, `split()`, `format()`, `trim()`
- Array as method parameter

### 4. Decision Structures
- `if` statement
- `if-else`
- `if-else if-else`
- Nested `if` (3 levels)
- Sequential `if` (without loops)

---

## 📖 Documentation

### Full Presentation Guide

For detailed documentation and presentation guide, see:
- [PRESENTASI.md](PRESENTASI.md) (Indonesian)

The presentation documentation includes:
- Project overview and features
- Technology stack
- Menu details
- Implemented concepts
- Execution instructions
- Project structure
- Learning indicators summary

---

## 🏗️ Design Decisions

### Why Arrays?
- ✅ Fixed data size (max 4 orders, 12 menu items)
- ✅ Meets requirements (without loops)
- ✅ Simple and easy to understand
- ✅ Efficient for small data

### Why Sequential If?
- ✅ Requirement: no loops
- ✅ Focus on learning decision structures
- ✅ Easy to understand for beginners

### Parallel Arrays Pattern
- ✅ Simple, no need for wrapper class
- ✅ `pesanan[i]` and `jumlah[i]` are related
- ✅ Sufficient for application needs

---

## 🎯 Architecture & Package Organization

### Separation of Concerns

The application is organized into two main packages with specialized utility classes for clean architecture and maximum maintainability:

#### 1. **com.restoran.app** - Application Logic
- `Main.java` (166 lines) - Entry point and orchestration logic only
- `Menu.java` - Menu item model and menu operations (static data, search, display)

#### 2. **com.restoran.util** - Utility Classes (Specialized)
- `UIUtil.java` - UI/Display operations (headers, separators, main menu, text centering)
- `BillingUtil.java` - Billing/calculation operations (tax, discount, promo, receipt printing)
- `OrderUtil.java` - Order management (finding menu by name, checking duplicates, finding empty slots)
- `InputUtil.java` - Input parsing (format validation, reusable input handler with inner class)
- `ScenarioUtil.java` - Demo scenario management (scenario data storage, formatted headers)

### Benefits

- **Maintainability**: Each class has a single, clear responsibility
- **Reusability**: Utility classes can be imported and used in other projects
- **Testability**: Utility functions are independent and easy to unit test
- **Readability**: Clear separation between orchestration and utility logic
- **Scalability**: Easy to add new utilities without modifying existing code
- **Code Quality**: Reduced duplication (~114 lines of duplicate code eliminated from Main.java)

### Code Metrics
- **Total Lines**: 648 lines across 7 classes
- **Main.java**: 166 lines (down from 280, 41% reduction)
- **Average Class Size**: 93 lines (well-balanced organization)

---

## 🎯 Learning Indicators

This project fulfills 3 learning indicators:

✅ **Indicator 1**: Implementation of data types, variables, identifiers, keywords, classes, objects, and methods

✅ **Indicator 2**: Implementation of Arrays and Strings in methods

✅ **Indicator 3**: Implementation of decision structures (if, if-else, if-else if, nested if)

---

## 🤝 Contributing

This project is an individual assignment for learning purposes. However, suggestions and feedback are always welcome for improvement.

---

## 📝 License

This project was created for Desktop-Based Programming course learning purposes.
