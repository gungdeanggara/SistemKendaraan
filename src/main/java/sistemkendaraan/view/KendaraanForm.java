package sistemkendaraan.view;

import sistemkendaraan.database.Koneksi;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class KendaraanForm extends JFrame {
    private final JComboBox<String> cmbJenisKendaraan =
            new JComboBox<>(new String[]{"Mobil", "Motor", "Pesawat"});
    private final JTextField txtMerek = new JTextField();
    private final JTextField txtWarna = new JTextField();
    private final JTextField txtJenis = new JTextField();
    private final JTextField txtTahun = new JTextField();
    private final JTextField txtNomor = new JTextField();

    private final JLabel lblNomor = new JLabel("Nomor Plat");
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Merek", "Warna", "Jenis", "Tahun Produksi", "Nomor Identitas"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);
    private String nomorLama = null;

    public KendaraanForm() {
        setTitle("Sistem Informasi Kendaraan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(760, 520));
        buatTampilan();

        cmbJenisKendaraan.addActionListener(e -> {
            lblNomor.setText(cmbJenisKendaraan.getSelectedItem().equals("Pesawat")
                    ? "Nomor Pesawat" : "Nomor Plat");
            kosongkanForm();
            tampilkanData();
        });

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabel.getSelectedRow() != -1) {
                ambilDataTerpilih();
            }
        });

        tampilkanData();
    }

    private void buatTampilan() {
        JPanel utama = new JPanel(new BorderLayout(12, 12));
        utama.setBorder(new EmptyBorder(16, 18, 16, 18));
        utama.setBackground(new Color(245, 247, 250));
        setContentPane(utama);

        JLabel judul = new JLabel("SISTEM INFORMASI KENDARAAN");
        judul.setFont(new Font("SansSerif", Font.BOLD, 22));
        judul.setForeground(new Color(31, 50, 75));
        JLabel subjudul = new JLabel("Kelola data mobil, motor, dan pesawat");
        subjudul.setForeground(new Color(100, 110, 125));

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 4));
        header.setOpaque(false);
        header.add(judul);
        header.add(subjudul);
        utama.add(header, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new BorderLayout(10, 10));
        tengah.setOpaque(false);
        utama.add(tengah, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                new EmptyBorder(14, 14, 14, 14)));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        tambahField(form, c, 0, "Jenis Kendaraan", cmbJenisKendaraan);
        tambahField(form, c, 1, "Merek", txtMerek);
        tambahField(form, c, 2, "Warna", txtWarna);
        tambahField(form, c, 3, "Jenis", txtJenis);
        tambahField(form, c, 4, "Tahun Produksi", txtTahun);
        tambahField(form, c, 5, lblNomor, txtNomor);

        JPanel tombol = new JPanel(new GridLayout(1, 5, 8, 0));
        tombol.setOpaque(false);
        JButton btnSimpan = tombol("Simpan", new Color(39, 125, 87));
        JButton btnUpdate = tombol("Update", new Color(48, 105, 170));
        JButton btnHapus = tombol("Hapus", new Color(180, 65, 65));
        JButton btnBersih = tombol("Bersihkan", new Color(105, 115, 130));
        JButton btnRefresh = tombol("Muat Ulang", new Color(90, 100, 115));
        tombol.add(btnSimpan);
        tombol.add(btnUpdate);
        tombol.add(btnHapus);
        tombol.add(btnBersih);
        tombol.add(btnRefresh);

        JPanel formWrap = new JPanel(new BorderLayout(8, 8));
        formWrap.setOpaque(false);
        formWrap.add(form, BorderLayout.CENTER);
        formWrap.add(tombol, BorderLayout.SOUTH);
        tengah.add(formWrap, BorderLayout.NORTH);

        tabel.setRowHeight(25);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBorder(BorderFactory.createTitledBorder("Daftar Data Kendaraan"));
        tengah.add(scroll, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpanData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());
        btnBersih.addActionListener(e -> {
            tabel.clearSelection();
            kosongkanForm();
        });
        btnRefresh.addActionListener(e -> tampilkanData());
    }

    private void tambahField(JPanel panel, GridBagConstraints c, int baris,
                             String label, JComponent input) {
        tambahField(panel, c, baris, new JLabel(label), input);
    }

    private void tambahField(JPanel panel, GridBagConstraints c, int baris,
                             JLabel label, JComponent input) {
        c.gridx = 0;
        c.gridy = baris;
        c.weightx = 0;
        label.setPreferredSize(new Dimension(125, 26));
        panel.add(label, c);
        c.gridx = 1;
        c.weightx = 1;
        input.setPreferredSize(new Dimension(250, 29));
        panel.add(input, c);
    }

    private JButton tombol(String teks, Color warna) {
        JButton b = new JButton(teks);
        b.setFocusPainted(false);
        b.setForeground(Color.WHITE);
        b.setBackground(warna);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        return b;
    }

    private String tabelAktif() {
        return (String) cmbJenisKendaraan.getSelectedItem();
    }

    private String kolomNomor() {
        return "Pesawat".equals(tabelAktif()) ? "No_Pesawat" : "No_Plat";
    }

    private boolean validasi() {
        if (txtMerek.getText().trim().isEmpty()
                || txtWarna.getText().trim().isEmpty()
                || txtJenis.getText().trim().isEmpty()
                || txtTahun.getText().trim().isEmpty()
                || txtNomor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!txtTahun.getText().trim().matches("\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Tahun produksi harus berupa 4 digit angka.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void simpanData() {
        if (!validasi()) return;

        String sql = "INSERT INTO " + tabelAktif()
                + " (Merk, Warna, Jenis, Tahun_Produksi, " + kolomNomor()
                + ") VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
            kosongkanForm();
            tampilkanData();
        } catch (SQLException ex) {
            tampilkanError("Gagal menyimpan data", ex);
        }
    }

    private void updateData() {
        if (nomorLama == null) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel yang ingin di-update.");
            return;
        }
        if (!validasi()) return;

        String sql = "UPDATE " + tabelAktif()
                + " SET Merk=?, Warna=?, Jenis=?, Tahun_Produksi=?, "
                + kolomNomor() + "=? WHERE " + kolomNomor() + "=?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps);
            ps.setString(6, nomorLama);
            int hasil = ps.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil di-update.");
                kosongkanForm();
                tampilkanData();
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan.");
            }
        } catch (SQLException ex) {
            tampilkanError("Gagal meng-update data", ex);
        }
    }

    private void hapusData() {
        if (nomorLama == null) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel yang ingin dihapus.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus data ini?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM " + tabelAktif()
                + " WHERE " + kolomNomor() + "=?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nomorLama);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
            kosongkanForm();
            tampilkanData();
        } catch (SQLException ex) {
            tampilkanError("Gagal menghapus data", ex);
        }
    }

    private void tampilkanData() {
        model.setRowCount(0);
        String sql = "SELECT Merk, Warna, Jenis, Tahun_Produksi, "
                + kolomNomor() + " FROM " + tabelAktif()
                + " ORDER BY " + kolomNomor();
        try (Connection conn = Koneksi.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("Merk"),
                    rs.getString("Warna"),
                    rs.getString("Jenis"),
                    rs.getString("Tahun_Produksi"),
                    rs.getString(kolomNomor())
                });
            }
        } catch (SQLException ex) {
            tampilkanError("Gagal memuat data. Pastikan database sudah disiapkan.", ex);
        }
    }

    private void ambilDataTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) return;
        txtMerek.setText(model.getValueAt(baris, 0).toString());
        txtWarna.setText(model.getValueAt(baris, 1).toString());
        txtJenis.setText(model.getValueAt(baris, 2).toString());
        txtTahun.setText(model.getValueAt(baris, 3).toString());
        txtNomor.setText(model.getValueAt(baris, 4).toString());
        nomorLama = model.getValueAt(baris, 4).toString();
    }

    private void isiParameter(PreparedStatement ps) throws SQLException {
        ps.setString(1, txtMerek.getText().trim());
        ps.setString(2, txtWarna.getText().trim());
        ps.setString(3, txtJenis.getText().trim());
        ps.setString(4, txtTahun.getText().trim());
        ps.setString(5, txtNomor.getText().trim());
    }

    private void kosongkanForm() {
        txtMerek.setText("");
        txtWarna.setText("");
        txtJenis.setText("");
        txtTahun.setText("");
        txtNomor.setText("");
        nomorLama = null;
    }

    private void tampilkanError(String pesan, Exception ex) {
        JOptionPane.showMessageDialog(this, pesan + ":\n" + ex.getMessage(),
                "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
    
    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> {
        new KendaraanForm().setVisible(true);
    });
}
}

