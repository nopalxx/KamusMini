Kamus Mini
Tugas Kuliah Struktur Data — Implementasi HashMap
Program Studi Informatika, Universitas Muhammadiyah Malang

Aplikasi kamus Bahasa Inggris → Bahasa Indonesia berbasis desktop yang dibuat menggunakan Java Swing. Data kosakata disimpan menggunakan kelas java.util.HashMap dengan 364 kosakata. Proses pencarian menggunakan method get(k) pada HashMap, yang memiliki kompleksitas waktu rata-rata O(1).
Anggota Kelompok Tugas
No.	Nama	NIM


1	Noval Syawal Riyadi	130

2	Atha Syahputra Rosidi	140


Daftar Isi
- Anggota Kelompok Tugas
- Fitur
- Tampilan Aplikasi
- Struktur Project
- Peran Tiap Kelas
- Cara Menjalankan
- Cara Menambah Kosakata
- Teknologi
Fitur
No.	Fitur	Penjelasan
1	Terjemahan Inggris → Indonesia	Pengguna memasukkan kata Bahasa Inggris, kemudian aplikasi menampilkan terjemahannya dalam Bahasa Indonesia.
2	Autocomplete / saran kata	Saat pengguna mengetik, aplikasi menampilkan maksimal 8 saran kata yang diawali teks yang dimasukkan. Saran diurutkan berdasarkan abjad dan dapat dipilih untuk mengisi kolom pencarian.
3	Pencarian dengan tombol atau Enter	Pencarian dapat dilakukan dengan menekan tombol Cari Arti atau tombol Enter pada kolom input.
4	Tidak membedakan huruf besar dan kecil	Input seperti Apple, APPLE, dan apple diproses sebagai kata yang sama. Spasi di awal dan akhir input juga diabaikan.
5	Tombol Bersihkan	Menghapus input dan mengembalikan panel hasil ke tampilan awal.
6	Validasi input kosong	Jika pengguna menekan tombol pencarian tanpa memasukkan kata, aplikasi menampilkan peringatan agar pengguna mengisi kolom terlebih dahulu.
7	Penanganan kata yang tidak ditemukan	Jika hasil HashMap.get(k) adalah null, aplikasi menampilkan peringatan "Kata tidak ada di kamus".
8	Penghitung kosakata	Menampilkan jumlah kosakata yang tersedia di dalam kamus, yaitu 364 kata.


Tampilan Aplikasi
Setelah aplikasi dijalankan, ambil screenshot dari aplikasi dan simpan ke folder screenshots/ menggunakan nama file berikut.
1. Tampilan awal
Tampilan utama aplikasi ketika pertama kali dibuka. Terdapat judul aplikasi, kolom input kata, tombol pencarian, daftar saran, panel hasil terjemahan, dan jumlah kosakata.

2. Autocomplete
Ketika pengguna mengetik awalan kata, misalnya ap, aplikasi menampilkan daftar saran kosakata yang sesuai. Pengguna dapat memilih salah satu saran untuk mengisi kolom input.

3. Hasil terjemahan ditemukan
Jika kata tersedia di dalam kamus, aplikasi menampilkan kata beserta arti Bahasa Indonesianya. Contoh: apple akan menghasilkan terjemahan apel.

4. Kata tidak ditemukan
Jika kata tidak tersedia di dalam kamus, misalnya xyzabc, method get(k) menghasilkan null. Aplikasi kemudian menampilkan dialog peringatan "Kata tidak ada di kamus" dan pesan pada panel hasil.

5. Input kosong
Jika pengguna menekan tombol Cari Arti ketika kolom input masih kosong, aplikasi menampilkan peringatan "Silakan masukkan kata terlebih dahulu."

Struktur Project
KamusMini/
├── screenshots/
│   ├── 01-tampilan-awal.png
│   ├── 02-autocomplete.png
│   ├── 03-hasil-ditemukan.png
│   ├── 04-kata-tidak-ditemukan.png
│   └── 05-input-kosong.png
├── src/
│   ├── KamusData.java
│   ├── KamusFrame.java
│   └── KamusMini.java
├── .gitignore
└── README.md
Folder screenshots/ disiapkan untuk dokumentasi hasil pengujian. File gambar perlu ditambahkan setelah aplikasi dijalankan dan screenshot diambil.
Peran Tiap Kelas
- KamusMini.java: titik awal program (entry point) yang memiliki method main(). Kelas ini menjalankan tampilan aplikasi menggunakan SwingUtilities.invokeLater().
- KamusFrame.java: mengatur antarmuka pengguna menggunakan Java Swing, termasuk kolom input, tombol pencarian, saran kata, panel hasil terjemahan, dan dialog peringatan.
- KamusData.java: mengelola data kosakata menggunakan HashMap<String, String>, melakukan pencarian arti, menyediakan saran kata, dan menghitung jumlah kosakata.
Method utama pada KamusData:
Method	Fungsi
cariArti(String kata)	Mencari arti kata menggunakan HashMap.get(). Mengembalikan null jika kata tidak ditemukan.
getSaran(String awalan)	Mengambil maksimal 8 kosakata yang diawali teks masukan, kemudian mengurutkannya berdasarkan abjad.
jumlahKosakata()	Mengembalikan jumlah kosakata yang tersimpan di dalam kamus.
getSemuaData()	Mengembalikan salinan seluruh data kamus.


Penerapan HashMap dan Exception Handling
Data kamus disimpan dalam pasangan kata Bahasa Inggris sebagai key dan arti Bahasa Indonesia sebagai value. Contohnya:
private final HashMap<String, String> dataKamus = new HashMap<>();
Pencarian dilakukan dengan mengambil value berdasarkan key:
String arti = dataKamus.get(kata.trim().toLowerCase());

if (arti == null) {
    // Kata tidak tersedia di dalam kamus
}
Ketika kata tidak ditemukan, HashMap.get() mengembalikan null. Program memeriksa kondisi tersebut dan menampilkan peringatan kepada pengguna. Pemeriksaan ini merupakan penanganan kondisi data tidak ditemukan, bukan penggunaan blok try-catch.
Cara Menjalankan
Prasyarat:
- JDK 8 atau lebih baru.
- Visual Studio Code atau IDE Java lainnya (opsional).
Menjalankan melalui terminal
Buka terminal pada direktori utama KamusMini, kemudian jalankan perintah berikut.

Windows PowerShell:
# 1. Kompilasi seluruh file Java
javac -encoding UTF-8 -d out src/*.java

# 2. Jalankan aplikasi
java -cp out KamusMini
Jika kompilasi berhasil, jendela aplikasi Kamus Mini akan terbuka.
Menjalankan melalui Visual Studio Code
1. Buka folder KamusMini di VS Code.
2. Buka folder src.
3. Buka file KamusMini.java.
4. Jalankan file tersebut menggunakan fitur Run Java, atau gunakan perintah terminal di atas.
Cara Menambah Kosakata
Buka file src/KamusData.java, kemudian tambahkan pasangan kata dan terjemahannya pada array kosakata di dalam method isiKamus().

Contoh:
{"cat", "kucing"},
{"school", "sekolah"},
{"computer", "komputer"}
Format setiap data adalah:
{"kata bahasa Inggris", "arti bahasa Indonesia"}
Setiap pasangan data akan dimasukkan ke dalam HashMap ketika objek KamusData dibuat.
Teknologi
- Bahasa pemrograman: Java
- GUI: Java Swing
- Struktur data: java.util.HashMap
- IDE: Visual Studio Code / IntelliJ IDEA
- JDK: JDK 8 atau lebih baru
