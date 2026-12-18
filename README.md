# CHARACTER MANAGER
## TP5 – Character Manager Sprint #2

**Mata Kuliah:** Java Visual (SIH-6406)  
**Dosen Pengampu:** Dr. Evta Indra  
**Universitas:** Universitas Prima Indonesia (UNPRI)

---

## 1. Deskripsi Project

Character Manager merupakan aplikasi berbasis Java yang digunakan untuk mengelola data karakter. Pada TP5 ini, project dikembangkan dengan menambahkan pengelolaan karakter, pencarian, penghapusan, validasi nama duplikat, serta fitur analitik.

Tugas ini juga menerapkan konsep Object-Oriented Programming (OOP), khususnya Encapsulation, Reference, Static, dan Object Equality.

## 2. Implementasi Bagian A – Core

Fitur yang telah diterapkan:

1. `equals()` membandingkan nama karakter tanpa membedakan huruf besar dan kecil.
2. `addCharacter()` menambahkan karakter baru.
3. `findByName()` mencari karakter berdasarkan nama.
4. `removeCharacter()` menghapus karakter berdasarkan nama.
5. `getTotalCharacters()` menghitung jumlah karakter.
6. `getAllCharacters()` mengembalikan salinan daftar karakter menggunakan defensive copy.
7. Penambahan nama karakter duplikat ditolak.

## 3. Implementasi Bagian B – Mini-Challenge

Dua method tambahan yang diimplementasikan:

- `getAverageLevel()`: Menghitung rata-rata level seluruh karakter. Jika daftar kosong, method mengembalikan nilai 0.
- `findByType(CharacterType type)`: Mengembalikan daftar karakter berdasarkan jenis atau role yang dipilih.

Kedua method telah diuji melalui `Main.java`.

## 4. Implementasi Bagian C – Fitur Analitik

### countByType(CharacterType type)

Fitur ini digunakan untuk menghitung jumlah karakter berdasarkan jenis karakter, seperti WARRIOR, MAGE, ARCHER, dan HEALER.

**Alasan pembuatan fitur:**

Fitur ini memudahkan pengguna mengetahui jumlah karakter pada setiap role tanpa harus menghitungnya secara manual.

**Penerapan Encapsulation:**

Method `countByType()` hanya mengembalikan nilai integer berupa jumlah karakter. Dengan demikian, ArrayList asli tetap terlindungi dan tidak dapat diakses langsung dari luar CharacterManager.

**Javadoc:**

Method ini dilengkapi dokumentasi Javadoc yang menjelaskan parameter dan nilai yang dikembalikan.

## 5. Pengujian Program

Pengujian dilakukan melalui `Main.java`, meliputi:

1. Penambahan karakter.
2. Penolakan nama duplikat.
3. Pencarian karakter.
4. Perhitungan rata-rata level.
5. Pencarian berdasarkan tipe.
6. Penghitungan karakter berdasarkan tipe.
7. Pengujian defensive copy.
8. Pengujian equals().
9. Pengujian reference.
10. Pengujian static.
11. Penghapusan karakter.
12. Pengujian rata-rata pada daftar kosong.

## 6. Screenshot Hasil Pengujian

Screenshot hasil pengujian program TP5:

![Output Pengujian TP5](TP5.png)

## 7. Analisis Reference dan Rancangan

Dokumen analisis Bagian D dibuat menggunakan Google Docs dengan pembahasan lima pertanyaan sesuai instruksi tugas TP5.

**Link Google Docs:**

[ https://docs.google.com/document/d/1S60qNP8OS_x9-JDbXr7FKg7BFrEI1UnHa7W4CokkDWQ/edit?usp=sharing]

## 8. Kesimpulan

Melalui TP5 Character Manager Sprint #2, saya mempelajari penerapan pengelolaan objek menggunakan Java, penggunaan reference, perbedaan `equals()` dan operator `==`, penggunaan static, serta pentingnya encapsulation.

Saya juga memahami bahwa defensive copy diperlukan untuk melindungi data internal agar tidak dapat diubah secara langsung dari luar class.

---

**Character Manager Sprint #2**  
Java Visual (SIH-6406)  
Universitas Prima Indonesia (UNPRI)