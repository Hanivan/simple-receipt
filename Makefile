# Makefile untuk Tugas Praktik 1 - Aplikasi Restoran
# Java Compiler
JAVAC = javac
JAVA = java

# Directories
SRC_DIR = src
BIN_DIR = bin

# Package and Main class
PACKAGE = com.restoran.app
MAIN_CLASS = $(PACKAGE).Main

# Executable name
EXEC_NAME = restoran

# Source files (using find to get all .java files in src)
SOURCES = $(shell find $(SRC_DIR) -name "*.java")

# Default target (help)
.DEFAULT_GOAL := help

# Phony targets
.PHONY: help build start run exec clean

# Help target - menampilkan daftar perintah yang tersedia
help:
	@echo "=========================================="
	@echo "  Makefile - Aplikasi Restoran"
	@echo "=========================================="
	@echo ""
	@echo "Perintah yang tersedia:"
	@echo "  make build    - Compile semua file Java dari src/ ke bin/"
	@echo "  make exec     - Compile dan buat executable wrapper (./restoran)"
	@echo "  make start    - Jalankan program (binary harus sudah di-compile)"
	@echo "  make run      - Compile dan jalankan program"
	@echo "  make clean    - Hapus direktori bin/, executable, dan file .class"
	@echo "  make help     - Tampilkan bantuan ini"
	@echo ""
	@echo "Struktur Proyek:"
	@echo "  src/com/restoran/app/  - Source code dengan package"
	@echo "  bin/                   - Compiled .class files"
	@echo "  ./restoran             - Executable wrapper (setelah make exec)"
	@echo ""
	@echo "Mode Program:"
	@echo "  1. Input Manual  - Masukkan pesanan secara interaktif"
	@echo "  2. Demo Skenario - Lihat 4 skenario demo otomatis"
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

# Clean target - hapus file .class, direktori bin, dan executable
clean:
	@echo ">>> Membersihkan direktori $(BIN_DIR)/ dan executable..."
	@rm -rf $(BIN_DIR)
	@rm -f $(EXEC_NAME)
	@echo ">>> Selesai!"
