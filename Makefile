# Makefile untuk Tugas Praktik 1 - Aplikasi Restoran
# Java Compiler
JAVAC = javac
JAVA = java

# Directories
SRC_DIR = src
BIN_DIR = bin
TEST_DIR = test

# Package and Main class
PACKAGE = com.restoran.app
MAIN_CLASS = $(PACKAGE).Main
TEST_PACKAGE = com.restoran.model

# Executable name
EXEC_NAME = restoran

# Source files (using find to get all .java files in src)
SOURCES = $(shell find $(SRC_DIR) -name "*.java")

# Test files
TEST_SOURCES = $(shell find $(TEST_DIR) -name "*.java" 2>/dev/null || true)

# Default target (help)
.DEFAULT_GOAL := help

# Phony targets
.PHONY: help build start run exec clean test test-all test-model test-menu test-fileio test-integration test-receipts test-loading

# Help target - menampilkan daftar perintah yang tersedia
help:
	@echo "=========================================="
	@echo "  Makefile - Aplikasi Restoran"
	@echo "=========================================="
	@echo ""
	@echo "Perintah yang tersedia:"
	@echo ""
	@echo "Build & Run:"
	@echo "  make build         - Compile semua file Java dari src/ ke bin/"
	@echo "  make exec          - Compile dan buat executable wrapper (./restoran)"
	@echo "  make start         - Jalankan program (binary harus sudah di-compile)"
	@echo "  make run           - Compile dan jalankan program"
	@echo "  make clean         - Hapus bin/, executable, receipts/, dan file .class"
	@echo ""
	@echo "Testing:"
	@echo "  make test-all      - Jalankan semua test"
	@echo "  make test-model    - Test MenuItem hierarchy (Makanan/Minuman)"
	@echo "  make test-menu     - Test MenuManager & Pesanan (ArrayList)"
	@echo "  make test-fileio   - Test File I/O (TXT/CSV/JSON)"
	@echo "  make test-integration - Test OOP Integration"
	@echo "  make test-receipts - Test Receipt Consistency"
	@echo "  make test-loading  - Test Smart Menu Loading"
	@echo ""
	@echo "Struktur Proyek:"
	@echo "  src/com/restoran/  - Source code dengan package"
	@echo "  test/              - Test files"
	@echo "  bin/               - Compiled .class files"
	@echo "  data/              - Menu files (TXT/CSV/JSON)"
	@echo "  receipts/          - Saved receipts"
	@echo ""
	@echo "=========================================="

# Build target - compile Java files
build:
	@echo ">>> Membuat direktori $(BIN_DIR)..."
	@mkdir -p $(BIN_DIR)
	@echo ">>> Kompilasi file Java ke $(BIN_DIR)/..."
	$(JAVAC) -d $(BIN_DIR) $(SOURCES)
	@echo ">>> Kompilasi berhasil!"

# Exec target - compile dan buat executable wrapper
exec: build
	@echo ">>> Membuat executable wrapper: $(EXEC_NAME)"
	@echo '#!/bin/bash' > $(EXEC_NAME)
	@echo 'DIR="$$(cd "$$(dirname "$${BASH_SOURCE[0]}")" && pwd)"' >> $(EXEC_NAME)
	@echo 'java -cp "$$DIR/$(BIN_DIR)" $(MAIN_CLASS) "$$@"' >> $(EXEC_NAME)
	@chmod +x $(EXEC_NAME)
	@echo ">>> Executable dibuat: ./$(EXEC_NAME)"
	@echo ">>> Jalankan dengan: ./$(EXEC_NAME)"

# Start target - jalankan program saja (tanpa compile)
start:
	@echo ">>> Menjalankan program..."
	@echo ""
	$(JAVA) -cp $(BIN_DIR) $(MAIN_CLASS)

# Run target - build dan jalankan program
run: build start

# Clean target - hapus file .class, direktori bin, executable, dan receipts
clean:
	@echo ">>> Membersihkan direktori $(BIN_DIR)/, executable, dan receipts..."
	@rm -rf $(BIN_DIR)
	@rm -f $(EXEC_NAME)
	@rm -rf receipts
	@echo ">>> Selesai!"

# ==================== TEST TARGETS ====================

# Compile tests
build-tests: build
	@echo ">>> Kompilasi test files..."
	@$(JAVAC) -d $(BIN_DIR) -cp $(BIN_DIR) $(TEST_SOURCES)
	@echo ">>> Test files berhasil dikompilasi!"

# Run all tests
test-all: build-tests
	@echo ""
	@echo "=========================================="
	@echo "  RUNNING ALL TESTS"
	@echo "=========================================="
	@echo ""
	@$(MAKE) -s test-model
	@echo ""
	@$(MAKE) -s test-menu
	@echo ""
	@$(MAKE) -s test-fileio
	@echo ""
	@$(MAKE) -s test-integration
	@echo ""
	@$(MAKE) -s test-receipts
	@echo ""
	@$(MAKE) -s test-loading
	@echo ""
	@echo "=========================================="
	@echo "  ALL TESTS COMPLETED"
	@echo "=========================================="

# Individual test targets
test-model: build-tests
	@echo ">>> Running TestModel..."
	@$(JAVA) -cp $(BIN_DIR) $(TEST_PACKAGE).TestModel

test-menu: build-tests
	@echo ">>> Running TestMenuManagerAndPesanan..."
	@$(JAVA) -cp $(BIN_DIR) $(TEST_PACKAGE).TestMenuManagerAndPesanan

test-fileio: build-tests
	@echo ">>> Running TestFileIO..."
	@$(JAVA) -cp $(BIN_DIR) $(TEST_PACKAGE).TestFileIO

test-integration: build-tests
	@echo ">>> Running TestOOPIntegration..."
	@$(JAVA) -cp $(BIN_DIR) $(TEST_PACKAGE).TestOOPIntegration

test-receipts: build-tests
	@echo ">>> Running TestReceiptConsistency..."
	@$(JAVA) -cp $(BIN_DIR) $(TEST_PACKAGE).TestReceiptConsistency

test-loading: build-tests
	@echo ">>> Running TestSmartMenuLoading..."
	@$(JAVA) -cp $(BIN_DIR) $(TEST_PACKAGE).TestSmartMenuLoading

# Alias 'test' points to test-all
test: test-all
