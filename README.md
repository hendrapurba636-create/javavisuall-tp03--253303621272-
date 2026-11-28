## TP10 — AppTheme dan Tampilan Character Manager

### Screenshot Sebelum

![alt text](image.png)

### Screenshot Sesudah

![alt text](image-1.png)

### Penjelasan AppTheme

Warna disimpan di dalam class `AppTheme` agar pengaturan tampilan aplikasi lebih terpusat dan mudah dikelola. Dengan cara ini, warna tidak perlu ditulis berulang kali pada setiap komponen di `MainWindow`. Selain itu, class `Character` bertugas menyimpan dan mengelola data karakter, bukan mengatur tampilan visual aplikasi. Pemisahan ini membuat kode lebih rapi, terstruktur, dan mudah dikembangkan.

### Dua Properti Tambahan

1. **Hit Points (HP):** Digunakan untuk menunjukkan jumlah kesehatan setiap karakter sehingga pengguna dapat mengetahui kondisi karakter.
2. **Attack Power:** Digunakan untuk menunjukkan kekuatan serangan karakter sehingga setiap karakter memiliki informasi kemampuan yang lebih lengkap.

### Google Docs — Bagian D

https://docs.google.com/document/d/15vX5OjsXgsOJJd_dakHPVbyGZffWl3C9t381OXTAyDk/edit?usp=sharing