# UAS Pemrograman Berorientasi Objek (PBO) — Sistem Kasir Al-Kafe

Repositori ini berisi proyek Ujian Akhir Semester (UAS) mata kuliah **Pemrograman Berorientasi Objek (OOP)** Semester 3 berupa aplikasi CLI **Sistem Kasir Al-Kafe** menggunakan bahasa pemrograman **Java**.

---

## 🎥 Video Presentasi & Demo


[![Video Demo Sistem Kasir Al-Kafe](https://img.youtube.com/vi/gdeHFTQ_BAU/0.jpg)](https://youtu.be/gdeHFTQ_BAU)

🔗 **Link YouTube:** https://youtu.be/gdeHFTQ_BAU

---

## 📁 Struktur Repositori

```text
.
├── Al - Kafe/              # Source code utama Sistem Kasir Al-Kafe
│   ├── Main.java           # Entry point & menu interaktif CLI
│   ├── Kafe.java           # Manajemen daftar menu & informasi kafe
│   ├── MenuItem.java       # Abstract class / superclass item menu
│   ├── Makanan.java        # Subclass MenuItem untuk makanan
│   ├── Minuman.java        # Subclass MenuItem untuk minuman
│   ├── Pelanggan.java      # Data pelanggan
│   ├── Pesanan.java        # Manajemen pesanan & transaksi
│   ├── DetailPesanan.java  # Detail item dalam pesanan
│   ├── Payable.java        # Interface untuk perhitungan pembayaran
│   ├── DiscountStrategy.java # Interface strategi diskon
│   ├── MemberDiscount.java # Implementasi diskon member
│   └── NoDiscount.java     # Implementasi tanpa diskon
├── coding challenge/       # Latihan / coding challenge terkait OOP
│   ├── Main.java
│   ├── Menu.java
│   ├── Pesanan.java
│   └── DetailPesanan.java
└── DOCS/                   # Dokumentasi proyek
    ├── UML.jpeg
    └── Laporan UAS PBO - AlKafe.pdf
```

---

## ✨ Fitur Utama

1. **Lihat Daftar Menu & Stok** — Menampilkan daftar menu makanan dan minuman beserta harga dan sisa stok.
2. **Tambah Stok Menu** — Melakukan restock pada item menu yang tersedia.
3. **Buat Pesanan & Pembayaran Kasir** — Memproses pesanan pelanggan, menghitung total harga, serta menerapkan strategi diskon (member / non-member).
4. **Laporan Riwayat Transaksi & Omzet** — Menampilkan riwayat transaksi yang telah dilakukan beserta total omzet.

---

## 🧩 Konsep OOP yang Diterapkan

- **Encapsulation**: Pembatasan akses atribut menggunakan modifier `private` dengan getter/setter.
- **Inheritance**: `Makanan` dan `Minuman` mewarisi kelas `MenuItem`.
- **Polymorphism & Strategy Pattern**: Penggunaan interface `DiscountStrategy` (`MemberDiscount`, `NoDiscount`) dan `Payable`.
- **Exception Handling**: Penanganan input dan kondisi error pada alur kasir.

---

## 🚀 Cara Menjalankan Program

Pastikan **Java Development Kit (JDK)** sudah terinstal di sistem Anda.

1. Masuk ke direktori `Al - Kafe`:
   ```bash
   cd "Al - Kafe"
   ```
2. Compile seluruh file Java:
   ```bash
   javac *.java
   ```
3. Jalankan program:
   ```bash
   java Main
   ```

---

## 📄 Dokumentasi

- **Diagram UML**: [`DOCS/UML.jpeg`](DOCS/UML.jpeg)
- **Laporan UAS**: [`DOCS/Laporan UAS PBO - AlKafe.pdf`](DOCS/Laporan%20UAS%20PBO%20-%20AlKafe.pdf)
