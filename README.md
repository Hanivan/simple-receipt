# 🍽️ Restaurant Ordering Application

A comprehensive Java console-based restaurant ordering application that implements OOP concepts, Arrays, Strings, Decision Structures, and Loop Structures with Service Pattern architecture.

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

---

## 📋 Description

This is a comprehensive food and beverage ordering system for restaurants built using Java. Developed as **Assignment 2 (Tugas 2)** for Desktop-Based Programming course, this application demonstrates the implementation of fundamental and advanced Java programming concepts including loops, dynamic arrays, CRUD operations, service pattern architecture, and interactive order management.

---

## ✨ Features

### 🎯 Operation Modes

#### 1. Customer Mode (Mode Pelanggan)
- **Interactive Ordering**: Unlimited order input with dynamic array expansion
- **Flexible Input Format**:
  - New format: Enter menu, then quantity separately
  - Legacy format: `Menu = Quantity` (still supported as fallback)
- **Menu Code Toggle**: Type `--kode` to show/hide menu codes during ordering
- **Order Review & Edit**:
  - View order summary before processing
  - Edit quantities, add items, or remove items
  - Confirmation prompt before final processing
- **Smart Search**: Search menu by number, name, or code (case-insensitive)

#### 2. Owner Mode (Mode Pemilik)
Complete CRUD operations for menu management:
- **Add New Menu**: Category-first input flow (Food/Beverage → Name → Price)
- **Edit Menu Price**: Update prices with validation
- **Delete Menu**: Remove menu items with confirmation
- **View Menu**: Display all menu items with codes

#### 3. Demo Mode
- 4 pre-configured scenarios for demonstration
- Automatic BOGO selection in demo mode

### 💰 Automatic Calculations
- **10% tax** from subtotal
- **Service charge** Rp 20,000
- **10% discount** for purchases > Rp 100,000
- **Buy 1 Get 1 (BOGO)** promo for beverages when purchase > Rp 50,000
  - User selects which beverage to get for free
  - Correct beverage name shown in receipt

### 🔄 Special Features
- **Merge Duplicate Orders**: Automatically combines duplicate item orders
- **Dynamic Array Expansion**: Unlimited orders with automatic capacity doubling
- **Order Confirmation**: Review and edit orders before processing
- **Continuous Menu Numbering**: Menu numbers run 1-12 continuously (not reset per category)
- **Case-Insensitive Search**: Menu search works regardless of case
- **Formatted Receipt**: Professional payment receipt with all calculations
- **Service Pattern Architecture**: Clean separation of concerns with service layer

---

## 📦 Restaurant Menu

### Food 🍛
| No. | Item | Price |
|-----|------|-------|
| 1 | Nasi Goreng Spesial | Rp 25,000 |
| 2 | Nasi Padang | Rp 30,000 |
| 3 | Mie Goreng Seafood | Rp 28,000 |
| 4 | Ayam Bakar Madu | Rp 35,000 |
| 5 | Sate Ayam (10 tusuk) | Rp 32,000 |
| 6 | Gado-Gado | Rp 20,000 |

### Beverages 🥤
| No. | Item | Price |
|-----|------|-------|
| 7 | Es Teh Manis | Rp 5,000 |
| 8 | Es Jeruk | Rp 7,000 |
| 9 | Jus Alpukat | Rp 15,000 |
| 10 | Kopi Susu | Rp 12,000 |
| 11 | Cappuccino | Rp 18,000 |
| 12 | Thai Tea | Rp 10,000 |

---

## 🛠️ Technology

- **Language**: Java 11+ (Tested: Java 25.0.1)
- **Build Tool**: Make
- **Architecture**: Service Pattern with layered architecture
- **Packages**:
  - `com.restoran.app` - Application layer
  - `com.restoran.service` - Service layer (business logic)
  - `com.restoran.util` - Utility layer
- **IDE**: Any Java IDE (VS Code, IntelliJ IDEA, Eclipse)

---

## 📁 Project Structure

```
tugas-2/
│
├── src/
│   └── com/
│       └── restoran/
│           ├── app/
│           │   ├── Main.java              # Application entry point & orchestration
│           │   └── Menu.java              # Menu item model & operations
│           │
│           ├── service/                   # Service Layer (Business Logic)
│           │   ├── MenuService.java       # Menu CRUD service
│           │   ├── OrderService.java      # Order processing service
│           │   └── DemoService.java       # Demo scenario service
│           │
│           └── util/                      # Utility Layer
│               ├── UIUtil.java            # UI/Display utilities
│               ├── BillingUtil.java       # Billing/Calculation utilities
│               ├── OrderUtil.java         # Order management utilities
│               ├── InputUtil.java         # Input parsing utilities
│               ├── ScenarioUtil.java      # Demo scenario utilities
│               └── ArrayUtil.java         # Array manipulation utilities
│
├── bin/                                   # Compiled files
├── Makefile                               # Build automation
├── restoran                               # Executable
├── .gitignore                             # Git ignore
└── README.md                              # This documentation
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 11 or higher (any version up to Java 25+)
- Make (optional, for easy build management)

### Quick Start

#### Using Makefile (Recommended)

```bash
# 1. Clone the repository
git clone https://github.com/Hanivan/simple-receipt.git
cd simple-receipt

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
# Compile all source files
javac -d bin src/com/restoran/util/*.java src/com/restoran/service/*.java src/com/restoran/app/*.java

# Run
java -cp bin com.restoran.app.Main
```

---

## 💻 Usage

### Main Menu

```
=================================================================
                           MENU UTAMA
=================================================================
1. Mode Pelanggan (Pesan Menu)
2. Mode Pemilik (Kelola Menu)
3. Lihat Demo Skenario
4. Keluar

Pilihan Anda (1-4):
```

### Customer Mode: Ordering Flow

**Step 1: Select menu items**
```
Pesanan 1 (nomor/nama) atau ketik 'selesai' / '--kode': 9
Jumlah: 5
Pesanan 2 (nomor/nama) atau ketik 'selesai' / '--kode': selesai
```

**Step 2: Review order summary**
```
=================================================================
                    RINGKASAN PESANAN ANDA
=================================================================

1. Jus Alpukat            x5   @Rp     15,000 = Rp     75,000

=================================================================

Apakah pesanan sudah benar?
1. Ya, Proses Pesanan
2. Tidak, Edit Pesanan

Pilihan Anda (1-2):
```

**Step 3: Edit orders (if needed)**
```
=================================================================
                          EDIT PESANAN
=================================================================

1. Ubah Jumlah Item
2. Tambah Item Baru
3. Hapus Item
4. Selesai Edit

Pilihan Anda (1-4):
```

**Step 4: BOGO selection (if qualified)**
```
=== PROMO BOGO ===
Selamat! Total minuman Anda melebihi Rp 50,000
Anda berhak mendapat 1 minuman GRATIS!

Pilih minuman gratis Anda:
1. Es Teh Manis (Rp 5,000)
2. Es Jeruk (Rp 7,000)
3. Jus Alpukat (Rp 15,000)
4. Kopi Susu (Rp 12,000)
5. Cappuccino (Rp 18,000)
6. Thai Tea (Rp 10,000)

Pilih nomor minuman gratis (1-6):
```

### Owner Mode: Menu Management

```
=================================================================
                        MODE PEMILIK
=================================================================

1. Tambah Menu Baru       - Menambahkan item menu baru
2. Ubah Harga Menu        - Mengubah harga menu yang ada
3. Hapus Menu             - Menghapus menu dari daftar
4. Lihat Semua Menu       - Menampilkan semua menu
5. Kembali ke Menu Utama  - Kembali ke menu utama

Pilihan Anda (1-5):
```

---

## 📊 Sample Output

```
=================================================================
                          STRUK PESANAN
=================================================================

1. Jus Alpukat          x5  @Rp     15,000 = Rp     75,000
2. Thai Tea             x1  @Rp     10,000 = Rp     10,000
-----------------------------------------------------------------
Subtotal:                             Rp     85,000
Pajak (10%):                          Rp      8,500
Biaya Pelayanan:                      Rp     20,000
-----------------------------------------------------------------
Total Sebelum Diskon:                 Rp    113,500

SELAMAT! Anda mendapat BELI 1 GRATIS 1 untuk minuman
Promo: Thai Tea GRATIS!
Potongan Promo Minuman:               Rp     10,000
-----------------------------------------------------------------
=================================================================
TOTAL PEMBAYARAN:                     Rp    103,500
=================================================================
                Terima kasih atas kunjungan Anda!
=================================================================
```

---

## 🎓 Implemented Concepts

### 1. OOP (Object-Oriented Programming)
- **Encapsulation**: Private attributes, public getters/setters
- **Class & Object**: Menu, Main, Service classes
- **Constructor**: Object initialization
- **Method Overloading**: Multiple method signatures
- **Inner Class**: `EditResult` class for returning multiple values
- **Service Pattern**: Separation of business logic into service layer

### 2. Data Types & Variables
- **Primitive**: `int`, `double`, `boolean`
- **Reference**: `String`, `Menu`, `Scanner`
- **Array**: `Menu[]`, `String[]`, `int[]`
- **Constants**: `final` keyword for immutable values

### 3. Array & String Operations
- **Dynamic Arrays**: Manual expansion with capacity doubling strategy
- **Array Manipulation**:
  - Copy and expand arrays
  - Shift elements (delete operation)
  - Search and find operations
- **Parallel Arrays**: `pesanan[]` and `jumlah[]` pattern
- **String Operations**:
  - `equals()`, `equalsIgnoreCase()`
  - `split()`, `trim()`, `toLowerCase()`
  - `contains()`, `format()`, `printf()`

### 4. Decision Structures
- **if**: Simple conditions
- **if-else**: Binary decisions
- **if-else if-else**: Multiple conditions
- **switch-case**: Menu selections, category choices
- **nested if**: Complex conditional logic (up to 3 levels)

### 5. Loop Structures
- **for loop**: Array iteration, processing items
- **for-each loop**: Simplified array traversal
- **while loop**: Input validation, retry logic
- **do-while loop**: Menu navigation, confirmation loops

---

## 🏗️ Architecture & Design Patterns

### Service Pattern Architecture

The application follows a **three-layer architecture**:

```
┌─────────────────────────────────────────────────┐
│         Presentation Layer (Main.java)          │
│         - User interaction                       │
│         - Menu navigation                        │
│         - Input/Output orchestration             │
└────────────────┬────────────────────────────────┘
                 │
┌────────────────▼────────────────────────────────┐
│           Service Layer (service/)               │
│         - MenuService: CRUD operations           │
│         - OrderService: Order processing         │
│         - DemoService: Demo scenarios            │
│         - Business logic                         │
└────────────────┬────────────────────────────────┘
                 │
┌────────────────▼────────────────────────────────┐
│         Utility Layer (util/)                    │
│         - UIUtil: Display utilities              │
│         - BillingUtil: Calculations              │
│         - InputUtil: Input parsing               │
│         - OrderUtil: Order helpers               │
│         - ArrayUtil: Array operations            │
└──────────────────────────────────────────────────┘
```

### Benefits of This Architecture

- **Separation of Concerns**: Each layer has distinct responsibility
- **Maintainability**: Easy to modify without affecting other layers
- **Reusability**: Service classes can be used independently
- **Testability**: Business logic isolated from UI
- **Scalability**: Easy to add new features
- **Clean Code**: Follows SOLID principles

### Code Organization

| Package | Purpose | Classes |
|---------|---------|---------|
| `app` | Application entry & models | Main, Menu |
| `service` | Business logic | MenuService, OrderService, DemoService |
| `util` | Helper functions | UIUtil, BillingUtil, InputUtil, OrderUtil, ArrayUtil, ScenarioUtil |

---

## 🎯 Key Features Implementation

### 1. Dynamic Array Management
- **Initial capacity**: 10 items
- **Expansion strategy**: Capacity doubling (10 → 20 → 40 → 80...)
- **Amortized complexity**: O(1) for append operations
- **Used in**: Order collection, menu management

### 2. Order Confirmation & Editing
- **Review before processing**: View order summary
- **Edit operations**:
  - Change item quantities
  - Add new items
  - Remove items
  - Cancel and return to summary
- **Loop structures**: do-while for menu, for for array shifting

### 3. BOGO Promo System
- **Threshold**: Beverages total > Rp 50,000
- **User selection**: Choose which beverage for free
- **Correct tracking**: Selected beverage shown in receipt
- **Demo mode**: Auto-select first beverage

### 4. Flexible Input Format
- **New format**: Menu then quantity (separate prompts)
- **Legacy format**: `Menu = Quantity` (still works)
- **Fallback pattern**: Automatic format detection

### 5. Menu Code Toggle
- **Command**: Type `--kode` during ordering
- **Function**: Show/hide menu codes (e.g., [NGS], [MIN])
- **Persistent**: Toggle state maintained during session

---

## 🎯 Learning Indicators

This project fulfills **4 learning indicators** for Assignment 2:

**Indicator 1**: Implementation of data types, variables, identifiers, keywords, classes, objects, and methods
- Primitive types, reference types, arrays, constants
- Multiple classes with proper encapsulation
- Static and instance methods

**Indicator 2**: Implementation of Arrays and/or Strings in methods
- Dynamic array expansion with doubling strategy
- Array manipulation (copy, shift, search)
- Parallel arrays pattern
- String operations (split, trim, equals, format)

**Indicator 3**: Implementation of decision structures
- if, if-else, if-else if-else statements
- switch-case for menu selections
- nested if (up to 3 levels)
- Complex conditional logic

**Indicator 4**: Implementation of loop structures
- for loop: Array iteration, sequential processing
- for-each loop: Simplified traversal
- while loop: Input validation, retry logic
- do-while loop: Menu navigation, confirmation

---

## 🎨 Design Decisions

### Why Manual Dynamic Arrays?
- **Educational value**: Demonstrates understanding of array mechanics
- **Assignment requirement**: Must show array manipulation
- **Algorithm knowledge**: Implements doubling strategy (used by ArrayList internally)
- **Better than ArrayList**: Shows actual implementation, not just using library

### Why Service Pattern?
- **Clean architecture**: Separation of concerns
- **Maintainability**: Easy to modify business logic
- **Testability**: Services can be tested independently
- **Scalability**: Easy to add new services
- **Professional**: Industry-standard pattern

### Why Order Confirmation?
- **User experience**: Prevent mistakes before processing
- **Flexibility**: Edit orders without restarting
- **Loop practice**: Demonstrates do-while and nested loops
- **Real-world**: Mimics actual POS systems

---

## 🔧 Technical Highlights

### 1. Array Expansion Algorithm
```java
if (totalItem >= capacity) {
    capacity = capacity * 2;  // Doubling strategy
    array = ArrayUtil.expand(array, capacity);
}
```
- **Time Complexity**: O(1) amortized
- **Space Complexity**: O(n) for new array
- **Strategy**: Same as ArrayList implementation

### 2. Array Shift for Deletion
```java
// Remove item by shifting left
for (int i = index; i < size - 1; i++) {
    array[i] = array[i + 1];
}
size--;
```
- **Time Complexity**: O(n)
- **Operation**: Remove element and fill gap

### 3. BOGO Tracking
- Returns selected Menu object from service
- Passes to billing for correct display
- No more "most expensive" auto-selection

---

## 🤝 Contributing

This project is an individual assignment for learning purposes. However, suggestions and feedback are always welcome for improvement.

### To Contribute
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

---

## 📝 License

This project was created for Desktop-Based Programming course (Assignment 2) learning purposes.

---

**Made with ☕ for Desktop-Based Programming Course - Assignment 2**
