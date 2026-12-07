# Kamus Mini

**Tugas Kuliah Struktur Data — Implementasi HashMap**  
Program Studi Informatika, Universitas Muhammadiyah Malang

Aplikasi kamus **Bahasa Inggris → Bahasa Indonesia** berbasis desktop yang dikembangkan menggunakan Java Swing. Data kosakata disimpan menggunakan struktur data `java.util.HashMap` dengan total **364 kosakata**.

Proses pencarian menggunakan method `get(k)` pada HashMap, yang memiliki kompleksitas waktu rata-rata **O(1)**.

## Anggota Kelompok

| No. | Nama | NIM |
|---|---|---|
| 1 | Atha Syahputra Rosidi | 140 |
| 2 | Noval Syawal Riyadi | 130 |

## Daftar Isi

1. [Fitur Aplikasi](#fitur-aplikasi)
2. [Tampilan Aplikasi](#tampilan-aplikasi)
3. [Struktur Project](#struktur-project)
4. [Peran Tiap Kelas](#peran-tiap-kelas)
5. [Implementasi HashMap](#implementasi-hashmap)
6. [Cara Menjalankan](#cara-menjalankan)
7. [Cara Menambah Kosakata](#cara-menambah-kosakata)
8. [Teknologi](#teknologi-yang-digunakan)

---

## Fitur Aplikasi

| No. | Fitur | Penjelasan |
|---|---|---|
| 1 | Terjemahan Inggris → Indonesia | Menerjemahkan kata Bahasa Inggris ke Bahasa Indonesia. |
| 2 | Autocomplete | Menampilkan maksimal 8 saran kata berdasarkan awalan yang diketik pengguna. |
| 3 | Pencarian | Pencarian dapat dilakukan melalui tombol **Cari Arti** atau tombol Enter. |
| 4 | Pencarian tanpa membedakan huruf besar dan kecil | Input seperti `Apple`, `APPLE`, dan `apple` diproses sebagai kata yang sama. |
| 5 | Tombol Bersihkan | Menghapus input dan mengembalikan panel hasil ke tampilan awal. |
| 6 | Validasi input kosong | Menampilkan peringatan jika pengguna melakukan pencarian tanpa memasukkan kata. |
| 7 | Penanganan kata tidak ditemukan | Jika `HashMap.get(k)` menghasilkan `null`, aplikasi menampilkan pesan **"Kata tidak ada di kamus"**. |
| 8 | Penghitung kosakata | Menampilkan jumlah kosakata yang tersedia, yaitu 364 kata. |

---

## Tampilan Aplikasi

### 1. Tampilan Awal

Tampilan utama aplikasi ketika pertama kali dibuka. Terdapat judul aplikasi, kolom input kata, tombol pencarian, daftar saran, panel hasil terjemahan, dan jumlah kosakata.

![Tampilan Awal](screenshots/Tampilan%20Awal.png)

### 2. Autocomplete

Ketika pengguna mengetik awalan kata, misalnya `ap`, aplikasi menampilkan daftar saran kosakata yang sesuai. Pengguna dapat memilih salah satu saran untuk mengisi kolom input.

![Autocomplete](screenshots/AutoComplete.png)

### 3. Hasil Terjemahan Ditemukan

Jika kata tersedia di dalam kamus, aplikasi menampilkan kata beserta arti Bahasa Indonesianya. Contohnya, kata `apple` akan menghasilkan terjemahan `apel`.

![Hasil Ditemukan](screenshots/Ditemukan.png)

### 4. Kata Tidak Ditemukan

Jika kata tidak tersedia di dalam kamus, misalnya `xyzabc`, method `get(k)` menghasilkan `null`. Aplikasi kemudian menampilkan dialog peringatan **"Kata tidak ada di kamus"** dan pesan pada panel hasil.

![Kata Tidak Ditemukan](<screenshots/Tidak di temukan.png>)

### 5. Input Kosong

Jika pengguna menekan tombol **Cari Arti** ketika kolom input masih kosong, aplikasi menampilkan peringatan **"Silakan masukkan kata terlebih dahulu."**

![Input Kosong](<screenshots/Input kosong.png>)

---

## Struktur Project

Berikut adalah struktur folder dan file pada proyek Kamus Mini:

```text
KamusMini/
│
├── screenshots/
│   ├── AutoComplete.png
│   ├── Ditemukan.png
│   ├── Input kosong.png
│   ├── Tampilan Awal.png
│   └── Tidak di temukan.png
│
├── src/
│   ├── KamusData.java
│   ├── KamusFrame.java
│   └── KamusMini.java
│
├── .gitignore
└── README.md
```

Folder `screenshots/` berisi dokumentasi tampilan dan hasil pengujian aplikasi. Folder `src/` berisi seluruh kode sumber Java.

## Peran Tiap Kelas

### 1. KamusMini.java

Merupakan titik awal program (*entry point*) yang memiliki method `main()`. Kelas ini menjalankan tampilan aplikasi menggunakan `SwingUtilities.invokeLater()`.

### 2. KamusFrame.java

Mengatur antarmuka pengguna menggunakan Java Swing, termasuk:
- Kolom input kata.
- Tombol pencarian dan tombol bersihkan.
- Daftar saran kata (*autocomplete*).
- Panel hasil terjemahan.
- Dialog peringatan untuk input kosong dan kata yang tidak ditemukan.

### 3. KamusData.java

Mengelola data kosakata menggunakan `HashMap<String, String>`. Kelas ini bertanggung jawab untuk menyimpan kosakata, mencari arti kata, menyediakan saran kata, dan menghitung jumlah kosakata.

### Method Utama pada KamusData

| Method | Fungsi |
|---|---|
| `cariArti(String kata)` | Mencari arti kata menggunakan `HashMap.get()`. Mengembalikan `null` jika kata tidak ditemukan. |
| `getSaran(String awalan)` | Mengambil maksimal 8 kosakata yang diawali teks masukan, kemudian mengurutkannya berdasarkan abjad. |
| `jumlahKosakata()` | Mengembalikan jumlah kosakata yang tersimpan di dalam kamus. |
| `getSemuaData()` | Mengembalikan salinan seluruh data kamus. |

---

## Implementasi HashMap

Data kamus disimpan dalam bentuk pasangan **kata Bahasa Inggris sebagai key** dan **arti Bahasa Indonesia sebagai value**.

Contoh deklarasi HashMap:

```java
private final HashMap<String, String> dataKamus = new HashMap<>();
```

Proses pencarian dilakukan dengan mengambil value berdasarkan key menggunakan method `get()`:

```java
String arti = dataKamus.get(kata.trim().toLowerCase());

if (arti == null) {
    // Kata tidak tersedia di dalam kamus
}
```

Jika kata ditemukan, HashMap mengembalikan arti kata yang sesuai. Sebaliknya, jika kata tidak ditemukan, `HashMap.get()` mengembalikan `null`.

Program kemudian memeriksa kondisi tersebut dan menampilkan peringatan kepada pengguna.

**Catatan:** Pemeriksaan nilai `null` merupakan penanganan kondisi data tidak ditemukan, bukan penggunaan blok `try-catch`.

---

## Cara Menjalankan

### Prasyarat

- JDK 8 atau lebih baru.
- Visual Studio Code atau IDE Java lainnya (opsional).

### Menjalankan melalui Terminal

Buka terminal pada direktori utama `KamusMini`, kemudian jalankan perintah berikut.

**Windows PowerShell:**

```powershell
# 1. Kompilasi seluruh file Java
javac -encoding UTF-8 -d out src/*.java

# 2. Jalankan aplikasi
java -cp out Kamus
