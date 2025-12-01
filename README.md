# 🍽️ Restaurant Ordering Application - OOP Edition (Tugas 3)

A comprehensive Java console-based restaurant ordering application with complete Object-Oriented Programming implementation, featuring inheritance, polymorphism, ArrayList, file I/O operations, and exception handling.

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![OOP](https://img.shields.io/badge/OOP-Full_Implementation-green.svg)](https://en.wikipedia.org/wiki/Object-oriented_programming)
[![File I/O](https://img.shields.io/badge/File_I%2FO-TXT%2FCSV%2FJSON-blue.svg)](https://docs.oracle.com/javase/tutorial/essential/io/)

---

## 📋 Description

This is a **complete OOP rewrite** of the restaurant ordering system, developed as **Assignment 3 (Tugas 3)** for Desktop-Based Programming course. Building upon Tugas 2, this version implements:

- **Abstract classes and inheritance** (MenuItem → Makanan, Minuman)
- **ArrayList-based data structures** (replacing static arrays)
- **File I/O operations** (save/load menus in TXT, CSV, JSON formats)
- **Comprehensive exception handling** (custom + standard exceptions)
- **Service pattern architecture** (maintained from Tugas 2)
- **All previous features** (BOGO promo, order editing, billing)

---

## ✨ New Features (Tugas 3)

### 🆕 Owner Mode - File Operations
1. **Save Menu to File**
   - Choose format: TXT (plain text), CSV (Excel), or JSON
   - Auto-saves to `data/` directory
   - Preserves all menu item details

2. **Load Menu from File**
   - Auto-detects format from file extension
   - Replaces current menu (with confirmation)
   - Validates file format

### 🆕 Automatic Receipt Saving
- Every order automatically saved to `receipts/struk_YYYYMMDD_HHmmss.txt`
- Timestamped filenames (no overwrite)
- Full receipt with all calculations

### 🆕 OOP Structure
- **Abstract MenuItem class** with polymorphic hierarchy
- **ArrayList** instead of manual array expansion
- **Encapsulation** with private fields and getters/setters
- **Inheritance** (Makanan, Minuman extend MenuItem)
- **Polymorphism** throughout the application

---

## ✨ Features (from Tugas 2)

### 🎯 Operation Modes

#### 1. Customer Mode (Mode Pelanggan)
- Interactive ordering with unlimited items
- Order review and editing
- BOGO promo for beverages (>Rp 50,000)
- Automatic receipt generation and saving

#### 2. Owner Mode (Mode Pemilik)
- **Add new menu** items (Makanan/Minuman)
- **Edit menu** prices
- **Delete menu** items
- **View all menu** with statistics
- **💾 Save menu** to file (TXT/CSV/JSON) ✨ NEW
- **📂 Load menu** from file ✨ NEW

### 💰 Automatic Calculations
- 10% tax from subtotal
- Service charge Rp 20,000
- 10% discount for purchases > Rp 100,000
- BOGO promo for beverages > Rp 50,000

---

## 📦 Restaurant Menu

### Food 🍛
| No. | Item | Price | Type |
|-----|------|-------|------|
| 1 | Nasi Goreng Spesial | Rp 25,000 | Nasi |
| 2 | Nasi Padang | Rp 30,000 | Nasi |
| 3 | Mie Goreng Seafood | Rp 28,000 | Mie |
| 4 | Ayam Bakar Madu | Rp 35,000 | Ayam |
| 5 | Sate Ayam (10 tusuk) | Rp 32,000 | Sate |
| 6 | Gado-Gado | Rp 20,000 | Sayuran |

### Beverages 🥤
| No. | Item | Price | Type |
|-----|------|-------|------|
| 7 | Es Teh Manis | Rp 5,000 | Dingin |
| 8 | Es Jeruk | Rp 7,000 | Dingin |
| 9 | Jus Alpukat | Rp 15,000 | Jus |
| 10 | Kopi Susu | Rp 12,000 | Panas |
| 11 | Cappuccino | Rp 18,000 | Panas |
| 12 | Thai Tea | Rp 10,000 | Dingin |

---

## 🛠️ Technology

- **Language**: Java 11+
- **Build Tool**: Make
- **Architecture**: Service Pattern with OOP
- **Data Structures**: ArrayList (replacing manual arrays)
- **File I/O**: FileReader, FileWriter, BufferedReader, PrintWriter
- **Packages**:
  - `com.restoran.app` - Application layer
  - `com.restoran.model` - Data models (OOP classes) ✨ NEW
  - `com.restoran.service` - Service layer (business logic)
  - `com.restoran.util` - Utility layer
  - `com.restoran.exception` - Custom exceptions ✨ NEW

---

## 📁 Project Structure

```
tugas-3/
│
├── src/
│   └── com/
│       └── restoran/
│           ├── app/
│           │   ├── Main.java                    # REWRITTEN - OOP integration
│           │   ├── Main.java.tugas2             # Backup of Tugas 2 version
│           │   └── Menu.java                    # OLD - kept for reference
│           │
│           ├── model/                            # ✨ NEW - OOP Data Models
│           │   ├── MenuItem.java                # Abstract base class
│           │   ├── Makanan.java                 # Food items
│           │   ├── Minuman.java                 # Beverage items
│           │   ├── MenuManager.java             # Menu management (ArrayList)
│           │   ├── Pesanan.java                 # Order management (ArrayList)
│           │   ├── TestPhase2.java              # Phase 2 tests
│           │   ├── TestPhase3.java              # Phase 3 tests
│           │   └── TestPhase4Integration.java   # Integration tests
│           │
│           ├── service/                          # Service Layer
│           │   ├── MenuService.java             # UPDATED - uses MenuManager
│           │   ├── OrderService.java            # UPDATED - uses Pesanan
│           │   └── DemoService.java             # UPDATED - OOP structure
│           │
│           ├── util/                             # Utility Layer
│           │   ├── FileIOUtil.java              # ✨ NEW - File I/O operations
│           │   ├── BillingUtil.java             # UPDATED - MenuItem/Pesanan
│           │   ├── UIUtil.java                  # UI/Display utilities
│           │   ├── InputUtil.java               # Input parsing
│           │   ├── OrderUtil.java               # Order helpers (legacy)
│           │   ├── ScenarioUtil.java            # Demo scenarios
│           │   └── ArrayUtil.java               # Array operations (legacy)
│           │
│           └── exception/                        # ✨ NEW - Custom Exceptions
│               ├── MenuTidakDitemukanException.java
│               ├── PesananKosongException.java
│               └── FileFormatException.java
│
├── data/                                        # ✨ NEW - Saved menu files
│   ├── menu.txt
│   ├── menu.csv
│   └── menu.json
│
├── receipts/                                    # ✨ NEW - Auto-saved receipts
│   └── struk_YYYYMMDD_HHmmss.txt
│
├── bin/                                         # Compiled files
├── Makefile                                     # Build automation
├── README.md                                    # This documentation
├── TODO.md                                      # Development tracking
├── PHASE1_COMPLETE.md                           # Phase 1 documentation
├── PHASE2_COMPLETE.md                           # Phase 2 documentation
├── PHASE3_COMPLETE.md                           # Phase 3 documentation
└── PHASE4_COMPLETE.md                           # Phase 4 documentation
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 11 or higher
- Make (optional, for easy build management)

### Quick Start

#### Using Makefile (Recommended)

```bash
# 1. Navigate to project directory
cd tugas-3

# 2. Compile and run
make run

# Or build executable
make exec
./restoran
```

#### Other Make Commands

```bash
make help      # Show help
make build     # Compile to bin/
make start     # Run (without recompiling)
make run       # Compile and run
make clean     # Clean build artifacts
make exec      # Build executable
```

### Manual Compilation

```bash
# Compile all source files
javac -d bin src/com/restoran/model/*.java \
              src/com/restoran/exception/*.java \
              src/com/restoran/util/*.java \
              src/com/restoran/service/*.java \
              src/com/restoran/app/Main.java

# Run
java -cp bin com.restoran.app.Main
```

---

## 💻 Usage

### Main Menu

```
=================================================================
                 SELAMAT DATANG DI RESTORAN KAMI
=================================================================
                 Sistem Pemesanan OOP - Tugas 3


=================================================================
                           MENU UTAMA
=================================================================
1. Mode Pelanggan (Pesan Menu)
2. Mode Pemilik (Kelola Menu)
3. Keluar

Pilihan Anda (1-3):
```

### Owner Mode: Save Menu to File

```
=================================================================
                     SIMPAN MENU KE FILE
=================================================================
Nama file (tanpa ekstensi): my_menu

Pilih format:
1. TXT (Plain Text)
2. CSV (Excel-compatible)
3. JSON

Pilihan Anda (1-3): 1

✓ Menu berhasil disimpan ke: data/my_menu.txt
```

### Owner Mode: Load Menu from File

```
=================================================================
                    MUAT MENU DARI FILE
=================================================================
Nama file (dengan ekstensi, misal: menu.txt): my_menu.txt

Format terdeteksi: TXT
! PERINGATAN: Data menu saat ini akan digantikan!

Lanjutkan memuat menu? (y/n): y

✓ Menu berhasil dimuat dari: data/my_menu.txt
✓ Total item: 12
```

### Customer Mode: Order with Auto-Save Receipt

```
>> MEMPROSES PESANAN...

=================================================================
                          STRUK PESANAN
=================================================================

1. Nasi Goreng Spesial  x2  @Rp     25,000 = Rp     50,000
2. Es Teh Manis         x3  @Rp      5,000 = Rp     15,000
-----------------------------------------------------------------
Subtotal:                             Rp     65,000
Pajak (10%):                          Rp      6,500
Biaya Pelayanan:                      Rp     20,000
-----------------------------------------------------------------
Total Sebelum Diskon:                 Rp     91,500
=================================================================
TOTAL PEMBAYARAN:                     Rp     91,500
=================================================================
                Terima kasih atas kunjungan Anda!
=================================================================

✓ Struk berhasil disimpan: receipts/struk_20251129_104816.txt
```

---

## 🎓 OOP Concepts Implemented

### 1. Abstraction
```java
public abstract class MenuItem {
    protected String nama;
    protected double harga;
    protected String kategori;

    public abstract void tampilMenu();
}
```

### 2. Inheritance
```java
public class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenis) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenis;
    }
}
```

### 3. Polymorphism
```java
ArrayList<MenuItem> daftarMenu = new ArrayList<>();
daftarMenu.add(new Makanan("Nasi Goreng", 25000, "Nasi"));
daftarMenu.add(new Minuman("Es Teh", 5000, "Dingin"));

for (MenuItem item : daftarMenu) {
    item.tampilMenu();  // Polymorphic call
}
```

### 4. Encapsulation
```java
public class MenuItem {
    private String nama;  // Private field

    public String getNama() {  // Public getter
        return nama;
    }

    public void setNama(String nama) {  // Public setter
        this.nama = nama;
    }
}
```

### 5. ArrayList Usage
```java
// MenuManager using ArrayList
private ArrayList<MenuItem> daftarMenu;

public void tambahMenuItem(MenuItem item) {
    daftarMenu.add(item);  // Dynamic sizing
}

// Pesanan using parallel ArrayLists
private ArrayList<MenuItem> items;
private ArrayList<Integer> quantities;
```

### 6. Exception Handling
```java
// Custom exception
public class PesananKosongException extends Exception {
    public PesananKosongException(String message) {
        super(message);
    }
}

// Usage
try {
    FileIOUtil.simpanStruk(pesanan, menuManager);
} catch (PesananKosongException e) {
    System.out.println("! Pesanan kosong: " + e.getMessage());
} catch (IOException e) {
    System.out.println("! Error I/O: " + e.getMessage());
}
```

### 7. File I/O
```java
// Save to file
try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
    for (MenuItem item : menuManager.getDaftarMenu()) {
        writer.println(item.getNama() + "|" + item.getHarga());
    }
}

// Load from file
try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
    String line;
    while ((line = reader.readLine()) != null) {
        String[] parts = line.split("\\|");
        // Parse and create objects
    }
}
```

---

## 📊 File Formats

### TXT Format (Plain Text with Pipe Delimiter)
```
# Restaurant Menu Data - TXT Format
MAKANAN|Nasi Goreng Spesial|25000|Makanan|Nasi
MINUMAN|Es Teh Manis|5000|Minuman|Dingin
```

### CSV Format (Excel-Compatible)
```csv
TYPE,NAMA,HARGA,KATEGORI,EXTRA1,EXTRA2,EXTRA3
MAKANAN,Nasi Goreng Spesial,25000,Makanan,Nasi,,
MINUMAN,Es Teh Manis,5000,Minuman,Dingin,,
```

### JSON Format
```json
{
  "restaurant": "Restoran Kami",
  "menu": [
    {
      "type": "MAKANAN",
      "nama": "Nasi Goreng Spesial",
      "harga": 25000,
      "kategori": "Makanan",
      "jenisMakanan": "Nasi"
    },
    {
      "type": "MINUMAN",
      "nama": "Es Teh Manis",
      "harga": 5000,
      "kategori": "Minuman",
      "jenisMinuman": "Dingin"
    }
  ]
}
```

---

## 🧪 Testing

### Run Integration Tests

```bash
# Compile and run Phase 4 integration tests
javac -d bin -cp src src/com/restoran/model/TestPhase4Integration.java
java -cp bin com.restoran.model.TestPhase4Integration
```

### Test Results
```
✓ TEST 1 : MenuManager initialization
✓ TEST 2 : Create order with Pesanan
✓ TEST 3 : OrderService integration
✓ TEST 4 : Duplicate item merging
✓ TEST 5 : BillingUtil integration
✓ TEST 6 : BOGO promo integration
✓ TEST 7 : Save/Load menu TXT integration
✓ TEST 8 : Save receipt integration
✓ TEST 9 : Polymorphism - MenuItem hierarchy
✓ TEST 10: Complete order workflow

Tests Passed: 10 / 10
Success Rate: 100%
```

---

## 🎯 Learning Indicators (Tugas 3)

This project fulfills **all Tugas 3 requirements**:

### ✅ Indicator 1: OOP Concepts
- Abstract class (MenuItem)
- Inheritance (Makanan, Minuman extend MenuItem)
- Polymorphism (ArrayList<MenuItem> stores all types)
- Encapsulation (private fields, public getters/setters)
- Constructor chaining (super())

### ✅ Indicator 2: Advanced Concepts
- **Encapsulation**: All model classes use private fields
- **Polymorphism**: MenuItem hierarchy with polymorphic methods
- **Exception Handling**: Custom exceptions + IOException
- **I/O Operations**: FileReader, FileWriter, BufferedReader, PrintWriter
- **File Operations**: Save/load in 3 formats, directory creation

### ✅ Indicator 3: ArrayList
- MenuManager uses `ArrayList<MenuItem>`
- Pesanan uses parallel `ArrayList<MenuItem>` and `ArrayList<Integer>`
- Dynamic sizing (no manual expansion needed)
- All CRUD operations use ArrayList methods

### ✅ Indicator 4: Decision & Loop Structures (from Tugas 2)
- if, if-else, if-else if-else, switch-case
- for loop, for-each loop, while loop, do-while loop
- Nested structures

---

## 🏗️ Architecture

### OOP Class Hierarchy

```
MenuItem (abstract)
├── Makanan
└── Minuman

MenuManager
└── ArrayList<MenuItem>  // Polymorphic storage

Pesanan
├── ArrayList<MenuItem>   // Order items
└── ArrayList<Integer>    // Quantities
```

### Service Pattern (Enhanced)

```
┌─────────────────────────────────────────────┐
│    Presentation Layer (Main.java)           │
│    - User interaction                        │
│    - MenuManager instance management         │
└────────────────┬────────────────────────────┘
                 │
┌────────────────▼────────────────────────────┐
│    Service Layer (service/)                  │
│    - MenuService: CRUD with MenuManager      │
│    - OrderService: Orders with Pesanan       │
│    - DemoService: Demo scenarios             │
└────────────────┬────────────────────────────┘
                 │
┌────────────────▼────────────────────────────┐
│    Utility Layer (util/)                     │
│    - FileIOUtil: File I/O operations         │
│    - BillingUtil: Billing with MenuItem      │
│    - UIUtil, InputUtil, etc.                 │
└────────────────┬────────────────────────────┘
                 │
┌────────────────▼────────────────────────────┐
│    Model Layer (model/)                      │
│    - MenuItem (abstract)                     │
│    - Makanan, Minuman                        │
│    - MenuManager, Pesanan                    │
└──────────────────────────────────────────────┘
```

---

## 🔄 Migration from Tugas 2

### Before (Tugas 2)
```java
// Static arrays
Menu[] daftarMenu = new Menu[100];
Menu[] pesanan = new Menu[10];
int[] jumlah = new int[10];

// Static methods
Menu.tambahMenu(nama, harga, kategori);
Menu menu = Menu.cariMenu(nama);
```

### After (Tugas 3)
```java
// ArrayList with OOP
MenuManager menuManager = new MenuManager();
Pesanan pesanan = new Pesanan();

// Instance methods
menuManager.tambahMenuItem(new Makanan(nama, harga, jenis));
MenuItem item = menuManager.cariMenuItem(nama);
pesanan.tambahItem(item, qty);
```

---

## 🎨 Design Highlights

### 1. No External Libraries
- Manual JSON generation and parsing
- Custom CSV quote handling
- Pure Java implementation

### 2. Three Format Support
- TXT for human readability
- CSV for Excel compatibility
- JSON for API/data exchange

### 3. Automatic Directory Creation
- `data/` for menu files
- `receipts/` for saved receipts
- Created automatically if missing

### 4. Exception Propagation
```java
public static void simpanMenu(...) throws IOException {
    // Method signature declares exception
}

// Caller handles exception
try {
    FileIOUtil.simpanMenu(...);
} catch (IOException e) {
    // User-friendly error message
}
```

---

## 📈 Code Metrics

### Phases Completed
- ✅ Phase 1: OOP Foundation (Inheritance hierarchy)
- ✅ Phase 2: ArrayList Implementation (MenuManager, Pesanan)
- ✅ Phase 3: File I/O Operations (3 formats)
- ✅ Phase 4: Full Integration (All components working together)
- 🔄 Phase 5: Documentation & Polish (Current)

### Test Coverage
- Phase 1: 7/7 tests (100%)
- Phase 2: 11/11 tests (100%)
- Phase 3: 15/15 tests (100%)
- Phase 4: 10/10 tests (100%)
- **Overall: 43/43 tests passed (100%)**

### Lines of Code
- Model classes: ~800 lines
- Service layer: ~400 lines
- Utility layer: ~1200 lines (including FileIOUtil)
- Main application: ~450 lines
- Tests: ~500 lines
- **Total: ~3350+ lines**

---

## 🚀 Performance

### Time Complexity
- Add menu item: O(1) amortized (ArrayList)
- Search menu: O(n)
- Delete menu item: O(n)
- Add to order: O(n) (duplicate check)
- File save: O(n)
- File load: O(n)

### Space Complexity
- MenuManager: O(n) for n menu items
- Pesanan: O(m) for m order items
- File I/O: O(n) temporary storage

---

## 🤝 Contributing

This project is an individual assignment for learning purposes. However, suggestions and feedback are always welcome.

---

## 📝 License

This project was created for Desktop-Based Programming course (Assignment 3) learning purposes.

---

## 🎓 Course Information

- **Course**: Pemrograman Berbasis Desktop
- **Assignment**: Tugas Praktik 3
- **Focus**: Object-Oriented Programming, File I/O, Exception Handling
- **Build**: Phases 1-4 Complete, Phase 5 In Progress

---

## 📚 Documentation

Detailed phase documentation available:
- `PHASE1_COMPLETE.md` - OOP Foundation
- `PHASE2_COMPLETE.md` - ArrayList Implementation
- `PHASE3_COMPLETE.md` - File I/O Operations
- `PHASE4_COMPLETE.md` - Full Integration
- `TODO.md` - Development tracking

---

**Made with ☕ and OOP principles for Desktop-Based Programming Course - Assignment 3**
