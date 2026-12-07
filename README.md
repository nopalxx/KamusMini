# Kamus Mini

Tugas kuliah Struktur Data, implementasi HashMap.
Informatika, Universitas Muhammadiyah Malang.

Kamus Inggris ke Indonesia berbentuk aplikasi desktop, dibuat dengan Java Swing. Kosakata (369 kata) disimpan di `java.util.HashMap`. Pencarian memakai `get(k)`, rata-rata O(1).

## Anggota

| No. | Nama | NIM |
|---|---|---|
| 1 | Noval Syawal Riyadi | 130 |
| 2 | Atha Syahputra Rosidi | 140 |

## Daftar Isi

1. [Fitur](#fitur)
2. [Tampilan](#tampilan)
3. [Struktur Project](#struktur-project)
4. [Kelas dan Method](#kelas-dan-method)
5. [HashMap di Kamus Ini](#hashmap-di-kamus-ini)
6. [Cara Menjalankan](#cara-menjalankan)
7. [Cara Menambah Kosakata](#cara-menambah-kosakata)

---

## Fitur

| No. | Fitur | Keterangan |
|---|---|---|
| 1 | Terjemahan Inggris ke Indonesia | Ketik kata Inggris, dapat arti Indonesia. |
| 2 | Autocomplete | Muncul maksimal 8 saran berdasarkan awalan yang diketik. |
| 3 | Cari lewat tombol atau Enter | Tombol **Cari Arti** atau tombol Enter sama-sama bisa dipakai. |
| 4 | Tidak peka huruf besar-kecil | `Apple`, `APPLE`, dan `apple` dianggap sama. |
| 5 | Tombol Bersihkan | Kosongkan input dan kembalikan panel hasil ke tampilan awal. |
| 6 | Validasi input kosong | Muncul peringatan kalau kolom masih kosong saat mencari. |
| 7 | Kata tidak ditemukan | Kalau `get(k)` mengembalikan `null`, muncul pesan "Kata tidak ada di kamus". |
| 8 | Jumlah kosakata | Jumlah kata di kamus ditampilkan di jendela (369 kata). |

---

## Tampilan

### Tampilan awal

Judul, kolom input, tombol cari, daftar saran, panel hasil, dan jumlah kosakata.

![Tampilan Awal](screenshots/Tampilan%20Awal.png)

### Autocomplete

Ketik awalan, misalnya `ap`, lalu daftar saran muncul. Klik salah satu saran untuk mengisi kolom input.

![Autocomplete](screenshots/AutoComplete.png)

### Kata ditemukan

Mencari `apple` menghasilkan `apel`.

![Hasil Ditemukan](screenshots/Ditemukan.png)

### Kata tidak ditemukan

Mencari `xyzabc` membuat `get(k)` mengembalikan `null`. Aplikasi menampilkan dialog "Kata tidak ada di kamus" dan pesan yang sama di panel hasil.

![Kata Tidak Ditemukan](<screenshots/Tidak di temukan.png>)

### Input kosong

Tekan **Cari Arti** dengan kolom kosong, maka muncul peringatan "Silakan masukkan kata terlebih dahulu."

![Input Kosong](<screenshots/Input kosong.png>)

---

## Struktur Project

```text
KamusMini/
├── screenshots/
│   ├── AutoComplete.png
│   ├── Ditemukan.png
│   ├── Input kosong.png
│   ├── Tampilan Awal.png
│   └── Tidak di temukan.png
├── src/
│   ├── KamusData.java
│   ├── KamusFrame.java
│   └── KamusMini.java
├── .gitignore
└── README.md
```

`screenshots/` berisi gambar tampilan dan hasil uji. `src/` berisi kode Java.

## Kelas dan Method

**KamusMini.java** adalah entry point. Method `main()` membuka jendela lewat `SwingUtilities.invokeLater()`.

**KamusFrame.java** mengurus tampilan Swing: kolom input, tombol cari dan bersihkan, daftar saran, panel hasil, dan dialog peringatan.

**KamusData.java** menyimpan kosakata dalam `HashMap<String, String>` dan menyediakan method berikut.

| Method | Fungsi |
|---|---|
| `cariArti(String kata)` | Mencari arti lewat `HashMap.get()`. Hasilnya `null` kalau kata tidak ada. |
| `getSaran(String awalan)` | Mengambil maksimal 8 kata yang diawali teks input, diurutkan berdasarkan abjad. |
| `jumlahKosakata()` | Mengembalikan jumlah kosakata. |
| `getSemuaData()` | Mengembalikan salinan seluruh data kamus. |

---

## HashMap di Kamus Ini

Key berisi kata Inggris, value berisi arti Indonesia.

```java
private final HashMap<String, String> dataKamus = new HashMap<>();
```

Pencarian mengambil value dari key dengan `get()`:

```java
String arti = dataKamus.get(kata.trim().toLowerCase());

if (arti == null) {
    // kata tidak ada di kamus
}
```

Kata yang ada mengembalikan artinya. Kata yang tidak ada mengembalikan `null`, dan program memeriksanya dengan `if`. Kami tidak memakai `try-catch` untuk kasus ini.

---

## Cara Menjalankan

Butuh JDK 8 atau lebih baru. Dari folder `KamusMini`:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out KamusMini
```

Perintah yang sama jalan di PowerShell, Command Prompt, dan terminal Linux atau macOS. Bisa juga dibuka dan dijalankan lewat IDE Java seperti VS Code atau IntelliJ.

## Cara Menambah Kosakata

1. Buka `src/KamusData.java`.
2. Tambah satu baris di array `kosakata` dalam method `isiKamus()`, format `{"inggris", "indonesia"},`.
3. Usahakan urutan abjad, contoh:
   ```java
   {"moon", "bulan"},
   ```
4. Cek dulu kata belum ada di kamus. Key yang sama menimpa arti sebelumnya.
5. Naikkan angka jumlah kosakata di README ini (dua tempat).
6. Kompilasi ulang, lalu cari kata barunya di aplikasi.
