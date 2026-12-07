import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.Arrays;

/**
 * Tampilan utama aplikasi Kamus Mini.
 */
public class KamusFrame extends JFrame {
    private final KamusData kamus = new KamusData();
    private final JTextField inputKata = new JTextField();
    private final JLabel hasilLabel = new JLabel("Masukkan kata Bahasa Inggris untuk mencari artinya.");
    private final DefaultListModel<String> saranModel = new DefaultListModel<>();
    private final JList<String> daftarSaran = new JList<>(saranModel);
    private final JLabel statusLabel = new JLabel();

    public KamusFrame() {
        setTitle("Kamus Mini | English - Indonesia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(620, 490);
        setMinimumSize(new Dimension(540, 430));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(245, 247, 251));

        JPanel header = new JPanel();
        header.setBackground(new Color(32, 55, 90));
        header.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel judul = new JLabel("KAMUS MINI");
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 26));
        JLabel subjudul = new JLabel("Penerjemah sederhana Bahasa Inggris ke Bahasa Indonesia");
        subjudul.setForeground(new Color(220, 230, 245));
        subjudul.setFont(new Font("SansSerif", Font.PLAIN, 13));
        header.add(judul);
        header.add(Box.createVerticalStrut(5));
        header.add(subjudul);
        add(header, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new BorderLayout(10, 12));
        tengah.setBackground(new Color(245, 247, 251));
        tengah.setBorder(BorderFactory.createEmptyBorder(22, 25, 12, 25));

        JLabel labelInput = new JLabel("Masukkan kosakata (Bahasa Inggris)");
        labelInput.setFont(new Font("SansSerif", Font.BOLD, 14));

        inputKata.setFont(new Font("SansSerif", Font.PLAIN, 16));
        inputKata.setToolTipText("Contoh: apple, book, computer");
        inputKata.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 200, 215)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        JButton tombolCari = new JButton("Cari Arti");
        tombolCari.setFont(new Font("SansSerif", Font.BOLD, 14));
        tombolCari.setBackground(new Color(45, 105, 175));
        tombolCari.setForeground(Color.WHITE);
        tombolCari.setFocusPainted(false);
        tombolCari.addActionListener(e -> cariKata());

        JButton tombolBersihkan = new JButton("Bersihkan");
        tombolBersihkan.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tombolBersihkan.addActionListener(e -> bersihkan());

        JPanel barisInput = new JPanel(new BorderLayout(8, 0));
        barisInput.setOpaque(false);
        barisInput.add(inputKata, BorderLayout.CENTER);
        barisInput.add(tombolCari, BorderLayout.EAST);

        JPanel areaInput = new JPanel(new BorderLayout(0, 8));
        areaInput.setOpaque(false);
        areaInput.add(labelInput, BorderLayout.NORTH);
        areaInput.add(barisInput, BorderLayout.CENTER);

        JLabel labelSaran = new JLabel("Saran kata (pilih untuk mengisi input):");
        labelSaran.setFont(new Font("SansSerif", Font.BOLD, 12));
        daftarSaran.setVisibleRowCount(5);
        daftarSaran.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        daftarSaran.setFont(new Font("SansSerif", Font.PLAIN, 13));
        daftarSaran.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && daftarSaran.getSelectedValue() != null) {
                inputKata.setText(daftarSaran.getSelectedValue());
                inputKata.requestFocusInWindow();
                inputKata.setCaretPosition(inputKata.getText().length());
            }
        });

        JScrollPane scrollSaran = new JScrollPane(daftarSaran);
        scrollSaran.setPreferredSize(new Dimension(200, 115));

        JPanel areaSaran = new JPanel(new BorderLayout(0, 6));
        areaSaran.setOpaque(false);
        areaSaran.add(labelSaran, BorderLayout.NORTH);
        areaSaran.add(scrollSaran, BorderLayout.CENTER);

        JPanel kartuHasil = new JPanel(new BorderLayout(0, 8));
        kartuHasil.setBackground(Color.WHITE);
        kartuHasil.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 235)),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));
        JLabel judulHasil = new JLabel("HASIL TERJEMAHAN");
        judulHasil.setForeground(new Color(80, 95, 115));
        judulHasil.setFont(new Font("SansSerif", Font.BOLD, 11));
        hasilLabel.setFont(new Font("SansSerif", Font.BOLD, 19));
        hasilLabel.setForeground(new Color(35, 55, 80));
        kartuHasil.add(judulHasil, BorderLayout.NORTH);
        kartuHasil.add(hasilLabel, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.setOpaque(false);
        bawah.add(tombolBersihkan, BorderLayout.EAST);

        JPanel isi = new JPanel();
        isi.setOpaque(false);
        isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));
        isi.add(areaInput);
        isi.add(Box.createVerticalStrut(14));
        isi.add(areaSaran);
        isi.add(Box.createVerticalStrut(14));
        isi.add(kartuHasil);
        isi.add(Box.createVerticalStrut(10));
        isi.add(bawah);

        tengah.add(isi, BorderLayout.CENTER);
        add(tengah, BorderLayout.CENTER);

        statusLabel.setText("Jumlah kosakata: " + kamus.jumlahKosakata());
        statusLabel.setBorder(BorderFactory.createEmptyBorder(8, 25, 12, 25));
        statusLabel.setForeground(new Color(100, 110, 125));
        add(statusLabel, BorderLayout.SOUTH);

        inputKata.addActionListener(e -> cariKata());
        inputKata.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { perbaruiSaran(); }
            public void removeUpdate(DocumentEvent e) { perbaruiSaran(); }
            public void changedUpdate(DocumentEvent e) { perbaruiSaran(); }
        });
        perbaruiSaran();
    }

    private void cariKata() {
        String kata = inputKata.getText().trim();

        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Silakan masukkan kata terlebih dahulu.",
                    "Input kosong", JOptionPane.WARNING_MESSAGE);
            inputKata.requestFocusInWindow();
            return;
        }

        // HashMap.get() menghasilkan null jika kata tidak tersedia.
        String arti = kamus.cariArti(kata);
        if (arti == null) {
            hasilLabel.setText("Kata tidak ditemukan.");
            hasilLabel.setForeground(new Color(190, 55, 55));
            JOptionPane.showMessageDialog(this,
                    "Kata tidak ada di kamus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else {
            hasilLabel.setText(kata.toLowerCase() + " = " + arti);
            hasilLabel.setForeground(new Color(35, 125, 85));
        }
    }

    private void perbaruiSaran() {
        String teks = inputKata.getText().trim();
        saranModel.clear();
        if (!teks.isEmpty()) {
            Arrays.stream(kamus.getSaran(teks)).forEach(saranModel::addElement);
        }
    }

    private void bersihkan() {
        inputKata.setText("");
        hasilLabel.setText("Masukkan kata Bahasa Inggris untuk mencari artinya.");
        hasilLabel.setForeground(new Color(35, 55, 80));
        inputKata.requestFocusInWindow();
    }
}
