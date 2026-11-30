
# Character Manager - Java Visual

Aplikasi Character Manager dibuat menggunakan Java Swing untuk mengelola data karakter berdasarkan nama, role, dan level.

## Informasi Tugas

- Mata Kuliah: Java Visual
- Program Studi: Sistem Informasi
- Universitas: Universitas Prima Indonesia
- Mahasiswa: Hendra Lampita Purba
- NIM: 253303621272

---

# TP14 — Input & Validation (Sprint #6)

## A. Implementasi Validasi Input

Pada TP14, aplikasi Character Manager dikembangkan dengan menambahkan form input karakter dan validasi pada bagian View serta Model.

Komponen input yang digunakan:

- `JTextField` untuk memasukkan nama karakter.
- `JComboBox` untuk memilih role karakter.
- `JSpinner` untuk memasukkan level karakter dengan rentang 1–99.

Validasi yang diterapkan:

- Nama tidak boleh kosong.
- Nama harus terdiri dari 3–20 karakter.
- Nama hanya boleh berisi huruf dan spasi.
- Nama tidak boleh menggunakan spasi ganda.
- Nama tidak boleh sama dengan karakter yang sudah terdaftar.
- Nama pada Model tidak boleh diawali atau diakhiri spasi.
- Level harus berada pada rentang 1–99.
- MAGE memiliki batas maksimal level 60.

## B. Screenshot Pengujian

### 1. Error Nama Kosong

Pengujian dilakukan dengan membiarkan kolom nama kosong, kemudian menekan tombol Tambah Karakter.

![alt text](namawajibdiisi.png)

### 2. Error Nama Duplikat

Pengujian dilakukan dengan memasukkan nama Arjuna yang sudah terdaftar.

![alt text](namasudahdigunakan.png)

### 3. Berhasil Menambahkan Karakter

Pengujian dilakukan dengan menambahkan karakter Gatotkaca dengan role WARRIOR dan level 10.

![alt text](karakterberhasilditambahkan.png)

## C. Tabel Pengujian

| No. | Input Pengujian | Hasil yang Diharapkan | Hasil Aktual | Lapisan Pemeriksaan |
|---|---|---|---|---|
| 1 | Nama kosong | Nama wajib diisi | Muncul pesan "Nama wajib diisi" | View |
| 2 | Nama Arjuna | Nama sudah digunakan | Muncul pesan "Nama sudah digunakan" | View |
| 3 | Gatotkaca, WARRIOR, level 10 | Karakter berhasil ditambahkan | Berhasil ditambahkan dan kartu Gatotkaca muncul | View dan Model |
| 4 | Nama Ab | Nama harus 3–20 karakter | Muncul pesan "Nama harus 3–20 karakter" | View |
| 5 | Nama Arjuna123 | Nama hanya boleh huruf dan spasi | Muncul pesan "Nama hanya boleh huruf dan spasi" | View |
| 6 | Nama dengan spasi ganda | Nama tidak boleh menggunakan spasi ganda | Muncul pesan "Nama tidak boleh menggunakan spasi ganda" | View |
| 7 | MAGE level 61 | MAGE maksimal level 60 | Muncul pesan "MAGE maksimal level 60" dan karakter tidak ditambahkan | Model |
| 8 | Nama dengan spasi di awal atau akhir melalui Model | Nama tidak boleh diawali atau diakhiri spasi | Muncul pesan "Nama tidak boleh diawali atau diakhiri spasi" | Model |

**Catatan Pengujian:**

Pengujian dilakukan untuk memastikan validasi pada View dan Model berjalan sesuai aturan. Jika hasil aktual berbeda dari hasil yang diharapkan, dilakukan pemeriksaan dan perbaikan pada bagian kode yang menyebabkan kesalahan.

## D. Kompromi Sementara

Pada Sprint #6, penggunaan ActionListener masih dibuat secara minimal langsung pada tombol untuk menjalankan proses penambahan karakter. Selain itu, View masih memanggil `manager.addCharacter()` secara langsung sehingga tanggung jawab tampilan dan pengelolaan data belum sepenuhnya terpisah. Cara ini digunakan sementara agar fitur input dapat berjalan dengan baik. Pada Pertemuan 9, struktur program diharapkan dapat diperbaiki dengan pemisahan tanggung jawab yang lebih teratur.

## E. Google Docs — Analisis Input & Validasi

Dokumen analisis Bagian D:

https://docs.google.com/document/d/1XzFCSnXh8UJtHGZG3D5dBLEbZz4IVT1Ps1wQDpZ491I/edit?usp=sharing

---

## Teknologi yang Digunakan

- Java
- Java Swing
- Visual Studio Code
- Git dan GitHub
