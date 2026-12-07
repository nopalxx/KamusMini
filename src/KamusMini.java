import javax.swing.SwingUtilities;

/**
 * Titik awal untuk menjalankan aplikasi Kamus Mini.
 */
public class KamusMini {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            KamusFrame aplikasi = new KamusFrame();
            aplikasi.setVisible(true);
        });
    }
}
