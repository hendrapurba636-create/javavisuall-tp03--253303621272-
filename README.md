## TP5 - Character Manager Sprint #2

**Mata kuliah:** Java Visual (SIH-6406) | **Dosen:** Dr. Evta Indra
**Tema:** CharacterManager, Analytics & Object Reference

### Fitur baru

| Bagian | Fitur | Keterangan |
|---|---|---|
| A | `Character.equals()` / `hashCode()` | Membandingkan berdasarkan **nama** (tidak peka huruf besar/kecil) |
| A | `addCharacter()` | Menolak `null` dan nama duplikat, mengembalikan `boolean` |
| A | `findByName()`, `removeCharacter()`, `getTotalCharacters()` | Operasi CRUD dasar |
| A | `getAllCharacters()` | Mengembalikan **salinan** list (defensive copy) |
| B | `getAverageLevel()` | Rata-rata level, mengembalikan `0` jika list kosong |
| B | `findByType(CharacterType)` | Mengembalikan `ArrayList` karakter dengan tipe tersebut |
| C | `renameCharacter(old, new)` | Mengganti nama dengan validasi bentrok nama |

### Struktur project

```
CharacterManager/
├── src/
│   ├── Main.java
│   └── com/unpri/charactermanager/model/
│       ├── Character.java
│       ├── CharacterManager.java
│       └── CharacterType.java
└── screenshot/output_tp5.png
```

### Cara menjalankan

Jalankan `src/Main.java` dari VS Code (Run Java), atau lewat terminal:

```
javac -d bin src/com/unpri/charactermanager/model/*.java src/Main.java
java -cp bin Main
```

### Screenshot output (CRUD + eksperimen reference)

![alt text](screenshot/updatetp5.png)

Ringkasan output yang membuktikan fitur:

- **Duplikat ditolak:** `Tambah Arthur lagi (duplikat), hasil: false -> DITOLAK`
- **Defensive copy terbukti:** salinan di-`clear()` menjadi 0, sedangkan manager tetap berisi 2 karakter
- **Eksperimen reference:** `a.getLevel() = 8` dan `a == b = true`; setelah `new Character(a)`, mengubah `c` tidak memengaruhi `a`
- **Edge case list kosong:** `getAverageLevel()` mengembalikan `0.0` tanpa error
- **Counter static:** `Total Character dibuat (static) : 7`

### Penjelasan fitur Bagian C: `renameCharacter(oldName, newName)`

Method ini mengganti nama karakter dengan tiga validasi:

1. Nama baru tidak boleh `null` atau kosong.
2. Karakter dengan nama lama harus ada.
3. Nama baru tidak boleh dipakai karakter lain (cek bentrok).

**Rasional:** aturan "nama harus unik" sudah dijaga saat `addCharacter()`, tetapi aturan itu bisa bocor kalau nama boleh diubah tanpa pemeriksaan. `renameCharacter()` menutup celah itu sehingga data tetap konsisten setelah diubah.

**Encapsulation terjaga:** `ArrayList` tetap `private` di dalam `CharacterManager`. Pemanggil hanya mengirim dua `String` dan menerima `boolean`, tanpa pernah memegang reference ke list aslinya. Pencarian target dilakukan di dalam class, bukan oleh pemanggil.

**Javadoc** tersedia di atas method (parameter dan nilai kembalian dijelaskan).

### Analisis Bagian D (Google Docs)

Link: <https://docs.google.com/document/d/1S60qNP8OS_x9-JDbXr7FKg7BFrEI1UnHa7W4CokkDWQ/edit?usp=sharing>
