import java.util.HashMap;
import java.util.Map;

/**
 * Menyimpan data kosakata Bahasa Inggris dan terjemahannya ke Bahasa Indonesia.
 */
public class KamusData {
    private final HashMap<String, String> dataKamus = new HashMap<>();

    public KamusData() {
        isiKamus();
    }

    private void isiKamus() {
        String[][] kosakata = {
            {"ability", "kemampuan"}, {"about", "tentang"}, {"above", "di atas"},
            {"accept", "menerima"}, {"accident", "kecelakaan"}, {"account", "akun"},
            {"achieve", "mencapai"}, {" across", "melintasi"}, {"action", "tindakan"},
            {"activity", "aktivitas"}, {"add", "menambahkan"}, {"address", "alamat"},
            {"advice", "nasihat"}, {"afraid", "takut"}, {"after", "setelah"},
            {"afternoon", "sore"}, {"again", "lagi"}, {"age", "usia"},
            {"ago", "yang lalu"}, {"agree", "setuju"}, {"air", "udara"},
            {"airport", "bandara"}, {"alive", "hidup"}, {"all", "semua"},
            {"allow", "mengizinkan"}, {"almost", "hampir"}, {"alone", "sendirian"},
            {"along", "sepanjang"}, {"already", "sudah"}, {"also", "juga"},
            {"always", "selalu"}, {"amazing", "menakjubkan"}, {" among", "di antara"},
            {"animal", "hewan"}, {"answer", "jawaban"}, {"appear", "muncul"},
            {"apple", "apel"}, {"area", "daerah"}, {"arrive", "tiba"},
            {"art", "seni"}, {"ask", "bertanya"}, {"attack", "menyerang"},
            {"aunt", "bibi"}, {"autumn", "musim gugur"}, {"away", "jauh"},
            {"baby", "bayi"}, {"back", "belakang"}, {"bad", "buruk"},
            {"bag", "tas"}, {"ball", "bola"}, {"banana", "pisang"},
            {"bank", "bank"}, {"beautiful", "cantik"}, {"because", "karena"},
            {"become", "menjadi"}, {"bed", "tempat tidur"}, {"before", "sebelum"},
            {"begin", "memulai"}, {"believe", "percaya"}, {"below", "di bawah"},
            {"best", "terbaik"}, {"better", "lebih baik"}, {"between", "di antara"},
            {"bicycle", "sepeda"}, {"big", "besar"}, {"bird", "burung"},
            {"birthday", "ulang tahun"}, {" black", "hitam"}, {"blue", "biru"},
            {"body", "tubuh"}, {"book", "buku"}, {"both", "keduanya"},
            {"boy", "anak laki-laki"}, {" bread", "roti"}, {"break", "istirahat"},
            {"brother", "saudara laki-laki"}, {"build", "membangun"}, {"busy", "sibuk"},
            {"buy", "membeli"}, {"cake", "kue"}, {"call", "memanggil"},
            {"camera", "kamera"}, {"can", "bisa"}, {"car", "mobil"},
            {"care", "peduli"}, {"careful", "hati-hati"}, {"cat", "kucing"},
            {"chair", "kursi"}, {"change", "mengubah"}, {"cheap", "murah"},
            {"child", "anak"}, {"city", "kota"}, {"class", "kelas"},
            {"clean", "bersih"}, {"close", "menutup"}, {"cloud", "awan"},
            {"coffee", "kopi"}, {"cold", "dingin"}, {"college", "perguruan tinggi"},
            {"come", "datang"}, {"computer", "komputer"}, {" country", "negara"},
            {"cousin", "sepupu"}, {"cry", "menangis"}, {"culture", "budaya"},
            {"dance", "menari"}, {"danger", "bahaya"}, {"dark", "gelap"},
            {"daughter", "anak perempuan"}, {"day", "hari"}, {"dead", "mati"},
            {"decide", "memutuskan"}, {"delicious", "lezat"}, {"describe", "menggambarkan"},
            {"different", "berbeda"}, {"difficult", "sulit"}, {" dinner", "makan malam"},
            {"dirty", "kotor"}, {"do", "melakukan"}, {"doctor", "dokter"},
            {"dog", "anjing"}, {"door", "pintu"}, {"dream", "mimpi"},
            {"drink", "minum"}, {"drive", "mengemudi"}, {"early", "awal"},
            {"earth", "bumi"}, {"easy", "mudah"}, {"eat", "makan"},
            {"education", "pendidikan"}, {"egg", "telur"}, {"eight", "delapan"},
            {"end", "akhir"}, {" enjoy", "menikmati"}, {"enough", "cukup"},
            {" even", "bahkan"}, {"evening", "malam"}, {"every", "setiap"},
            {"example", "contoh"}, {"eye", "mata"}, {"face", "wajah"},
            {"family", "keluarga"}, {"famous", "terkenal"}, {"far", "jauh"},
            {"fast", "cepat"}, {"father", "ayah"}, {"favorite", "favorit"},
            {"feel", "merasa"}, {"few", "sedikit"}, {"find", "menemukan"},
            {"finish", "menyelesaikan"}, {"fire", "api"}, {"first", "pertama"},
            {"fish", "ikan"}, {"flower", "bunga"}, {"food", "makanan"},
            {"forget", "lupa"}, {" friend", "teman"}, {"fruit", "buah"},
            {"game", "permainan"}, {" garden", "taman"}, {"get", "mendapatkan"},
            {"girl", "anak perempuan"}, {"give", "memberi"}, {"glass", "gelas"},
            {"go", "pergi"}, {"good", "baik"}, {"government", "pemerintah"},
            {"great", "hebat"}, {"green", "hijau"}, {" group", "kelompok"},
            {"hair", "rambut"}, {" happy", "bahagia"}, {"hard", "keras"},
            {"hat", "topi"}, {" have", "memiliki"}, {"he", "dia (laki-laki)"},
            {"head", "kepala"}, {"health", "kesehatan"}, {"hear", "mendengar"},
            {"hello", "halo"}, {"help", "membantu"}, {" here", "di sini"},
            {"high", "tinggi"}, {"history", "sejarah"}, {"home", "rumah"},
            {"hope", "berharap"}, {"hospital", "rumah sakit"}, {"hot", "panas"},
            {"hour", "jam"}, {"house", "rumah"}, {"how", "bagaimana"},
            {"human", "manusia"}, {"hungry", "lapar"}, {" important", "penting"},
            {" improve", "meningkatkan"}, {"in", "di dalam"}, {"inside", "di dalam"},
            {"interesting", "menarik"}, {"island", "pulau"}, {"job", "pekerjaan"},
            {"join", "bergabung"}, {"journey", "perjalanan"}, {"joy", "kegembiraan"},
            {" jump", "melompat"}, {" keep", "menjaga"}, {"key", "kunci"},
            {"kind", "baik hati"}, {"kitchen", "dapur"}, {"know", "mengetahui"},
            {"language", "bahasa"}, {"large", "besar"}, {" late", "terlambat"},
            {"learn", "belajar"}, {"leave", "meninggalkan"}, {"left", "kiri"},
            {" leg", "kaki"}, {"lesson", "pelajaran"}, {"letter", "surat"},
            {"library", "perpustakaan"}, {"life", "kehidupan"}, {"light", "cahaya"},
            {"like", "menyukai"}, {"listen", "mendengarkan"}, {"little", "kecil"},
            {"live", "tinggal"}, {"long", "panjang"}, {"love", "cinta"},
            {" machine", "mesin"}, {"make", "membuat"}, {"man", "pria"},
            {"many", "banyak"}, {"market", "pasar"}, {" married", "menikah"},
            {"meal", "hidangan"}, {"meaning", "arti"}, {"meet", "bertemu"},
            {"memory", "ingatan"}, {" milk", "susu"}, {"minute", "menit"},
            {" money", "uang"}, {"month", "bulan"}, {" morning", "pagi"},
            {"moon", "bulan"},
            {"mother", "ibu"}, {"mountain", "gunung"}, {" move", "bergerak"},
            {"movie", "film"},
            {"music", "musik"}, {"name", "nama"}, {"near", "dekat"},
            {"necessary", "perlu"}, {"never", "tidak pernah"}, {" new", "baru"},
            {"news", "berita"}, {"night", "malam"}, {"north", "utara"},
            {"nose", "hidung"}, {"number", "angka"}, {"ocean", "samudra"},
            {"office", "kantor"}, {"often", "sering"}, {"old", "tua"},
            {"open", "membuka"}, {"orange", "jeruk"}, {"outside", "di luar"},
            {"paper", "kertas"}, {" parent", "orang tua"}, {"park", "taman"},
            {"part", "bagian"}, {"party", "pesta"}, {"people", "orang-orang"},
            {"person", "orang"}, {"phone", "telepon"}, {"picture", "gambar"},
            {"place", "tempat"}, {" plan", "rencana"}, {"play", "bermain"},
            {"please", "tolong"}, {"point", "titik"}, {"poor", "miskin"},
            {"popular", "populer"}, {"possible", "mungkin"}, {" problem", "masalah"},
            {"question", "pertanyaan"}, {"quick", "cepat"}, {"quiet", "tenang"},
            {"rain", "hujan"}, {" read", "membaca"}, {"ready", "siap"},
            {"red", "merah"}, {"remember", "mengingat"}, {"right", "kanan"},
            {"rice", "nasi"},
            {"river", "sungai"}, {"road", "jalan"}, {"room", "ruangan"},
            {"run", "berlari"}, {"sad", "sedih"}, {"safe", "aman"},
            {"school", "sekolah"}, {"science", "ilmu pengetahuan"}, {"sea", "laut"},
            {"season", "musim"}, {" see", "melihat"}, {"sell", "menjual"},
            {"send", "mengirim"}, {" she", "dia (perempuan)"}, {"short", "pendek"},
            {"sing", "bernyanyi"},
            {" sister", "saudara perempuan"}, {"sleep", "tidur"}, {"small", "kecil"},
            {"smile", "tersenyum"}, {"song", "lagu"}, {" speak", "berbicara"},
            {"sport", "olahraga"}, {"spring", "musim semi"}, {"stand", "berdiri"},
            {"star", "bintang"},
            {"start", "memulai"}, {"student", "siswa"}, {"study", "belajar"},
            {"summer", "musim panas"}, {"sun", "matahari"}, {"table", "meja"},
            {"take", "mengambil"}, {"talk", "berbicara"}, {"teacher", "guru"},
            {"team", "tim"}, {"technology", "teknologi"}, {"thank", "terima kasih"},
            {"thing", "benda"}, {"think", "berpikir"}, {"time", "waktu"},
            {"today", "hari ini"}, {"together", "bersama"}, {"town", "kota kecil"},
            {"tree", "pohon"}, {"try", "mencoba"}, {"under", "di bawah"},
            {"understand", "memahami"}, {" university", "universitas"}, {"use", "menggunakan"},
            {"usually", "biasanya"}, {"very", "sangat"}, {"visit", "mengunjungi"},
            {"wait", "menunggu"}, {"walk", "berjalan"}, {"want", "ingin"},
            {"water", "air"}, {"way", "cara"}, {"weather", "cuaca"},
            {"week", "minggu"}, {"welcome", "selamat datang"}, {"well", "dengan baik"},
            {"west", "barat"}, {"white", "putih"}, {"wife", "istri"},
            {"window", "jendela"}, {"winter", "musim dingin"}, {"woman", "wanita"},
            {" work", "bekerja"}, {"world", "dunia"}, {"write", "menulis"},
            {"year", "tahun"}, {"yellow", "kuning"}, {"young", "muda"},
            {"zoo", "kebun binatang"}
        };

        for (String[] item : kosakata) {
            dataKamus.put(item[0].trim().toLowerCase(), item[1]);
        }
    }

    public String cariArti(String kata) {
        if (kata == null) {
            return null;
        }
        return dataKamus.get(kata.trim().toLowerCase());
    }

    public String[] getSaran(String awalan) {
        String prefix = awalan == null ? "" : awalan.trim().toLowerCase();
        return dataKamus.keySet().stream()
                .filter(kata -> kata.startsWith(prefix))
                .sorted()
                .limit(8)
                .toArray(String[]::new);
    }

    public int jumlahKosakata() {
        return dataKamus.size();
    }

    public Map<String, String> getSemuaData() {
        return new HashMap<>(dataKamus);
    }
}
