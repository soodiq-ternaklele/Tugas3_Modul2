# ParfumLokal - Sistem Manajemen Parfum

## Deskripsi Proyek
ParfumLokal adalah sistem manajemen penjualan parfum yang dikembangkan dalam Java. Sistem ini menyediakan fungsionalitas untuk mengelola informasi produk parfum, stok, kategori, dan perhitungan harga.

## Struktur Project

### Package: `ParfumLokal`

#### 1. Class `Parfum` (extends `Product`, implements `ProductOperasi`)
Kelas utama yang merepresentasikan produk parfum dengan berbagai atribut dan operasi.

**Atribut:**
- `TAX_RATE` (final double): Pajak tetap 10%
- `rating` (double): Rating parfum (0-5)
- `jenis` (String): Jenis parfum (Eau de Parfum, Eau de Toilette, dll)

**Konstruktor:**
- `Parfum(PerfumeInfo perfumeInfo)`: Membuat objek parfum dari data PerfumeInfo

**Method:**
- `displayInfo()`: Menampilkan informasi dasar parfum
- `calculateFinal()`: Menghitung harga akhir setelah pajak
- `checkStock()`: Memeriksa status stok
- `updateStock(int jumlah)`: Memperbarui stok
- `displayFullinfo()`: Menampilkan informasi lengkap
- `getCategory()`: Mendapatkan kategori berdasarkan rating
- `getStatus()`: Mendapatkan status ketersediaan
- `applyDiscount()`: Menerapkan diskon 5%

#### 2. Class `MainApp`
Kelas utama yang berisi method main untuk menjalankan aplikasi.

**Method:**
- `main(String[] args)`: Method utama untuk testing functionality

## Cara Menjalankan

1. **Pastikan struktur package sudah benar:**