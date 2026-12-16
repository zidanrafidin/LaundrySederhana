# LaundrySederhana

Aplikasi kasir dan manajemen operasional usaha laundry berbasis konsol (CLI) dalam bahasa Java untuk memenuhi proyek UAS Praktikum Pemrograman Berorientasi Objek (PBO).

## Fitur & Alur Bisnis Utama

1. **Kelola Data Master (Pelanggan & Layanan):** Menampilkan daftar layanan dan pelanggan, serta menambahkan pelanggan baru dengan ID otomatis (`P1`, `P2`, dst.).
2. **Pembuatan Order & Perhitungan Biaya:** Membuat transaksi order (`ORD-1`, dst.), menambahkan satu atau lebih item layanan (`LayananKiloan` atau `LayananSatuan`), menghitung total biaya otomatis, dan mencetak struk.
3. **Update Status, Notifikasi, & Pembayaran:** Memperbarui status cucian (otomatis mengirim notifikasi saat `SIAP_DIAMBIL`) serta memproses pembayaran **Tunai** atau **QRIS** hingga status `SELESAI` dan `LUNAS`.

## Struktur Kelas & Penerapan OOP

Aplikasi terdiri dari **11 class** dan **2 interface**:

| Komponen | Jenis | Peran & Konsep OOP |
| :--- | :--- | :--- |
| `Main` | Class | Entry point aplikasi dan menu konsol interaktif (`Dependency` ke `LaundryManager`). |
| `LaundryManager` | Class | Pengelola `ArrayList` pelanggan, layanan, order, dan 3 alur bisnis (`Aggregation`, `Association` ke `Notifikasi`). |
| `Pelanggan` | Class | Data pelanggan dengan **Encapsulation** (`private` field + validasi `setNama`, `setNoHp`). |
| `Layanan` | Abstract Class | Induk layanan dengan abstract method `hitungBiaya()` dan `getSatuan()`. |
| `LayananKiloan`, `LayananSatuan` | Class | **Inheritance** (`extends Layanan`) dan **Polymorphism** (aturan minimal 1 kg & `biayaLipatKhusus`). |
| `ItemOrder` | Class | Detail item dalam order; menerapkan **Dynamic Dispatch** pada `layanan.hitungBiaya()`. |
| `OrderLaundry` | Class | Transaksi order (**Composition** ke `ItemOrder`, **Aggregation** ke `Pelanggan`, **Association** ke `MetodePembayaran`). |
| `MetodePembayaran` | Interface | Kontrak pembayaran (**Strategy Pattern**). |
| `BayarTunai`, `BayarQRIS` | Class | **Realization** `MetodePembayaran` dengan mekanisme bayar berbeda (**Dynamic Dispatch**). |
| `Notifikasi` | Interface | Kontrak pengiriman notifikasi ke `Pelanggan` (`Dependency`). |
| `NotifikasiKonsol` | Class | **Realization** `Notifikasi` untuk menampilkan notifikasi ke konsol. |

## Cara Kompilasi & Menjalankan

Masuk ke folder `LaundrySederhana`, lalu jalankan perintah berikut di terminal:

```bash
javac *.java
java Main
```

## Contoh Output Program

```text
=== LAUNDRY SEDERHANA ===
1. Lihat Layanan & Pelanggan
2. Tambah Pelanggan
3. Buat Order Laundry
4. Update Status Cucian
5. Bayar & Cetak Struk
0. Keluar
Pilih menu: 5

Kode Order yang dibayar: ORD-1
Total: Rp 14000
Metode (1. Tunai, 2. QRIS): 1
Uang tunai: 20000
Pembayaran Tunai berhasil. Kembalian: Rp 6000

=== STRUK LAUNDRY (ORD-1) ===
Pelanggan : Andi (08123456789)
Status    : SELESAI
- Cuci Komplit Kiloan (2.0 kg) = Rp 14000
Total     : Rp 14000
Bayar     : LUNAS (Tunai)
=================================
[NOTIFIKASI ke Andi - 08123456789]: Pembayaran ORD-1 sudah LUNAS.
```

---

**Disusun oleh:**
* **Nama:** Zidan Rafidin Akhmad
* **NRP:** 3125600020
* **Kelas:** 2 D4 Teknik Informatika A
