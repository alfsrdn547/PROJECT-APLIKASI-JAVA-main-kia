import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AplikasiKeuangan extends JFrame {
    private JTextField txtKeterangan, txtJumlah;
    private JComboBox<String> cbJenis;
    private JTable tabelRiwayat;
    private DefaultTableModel tableModel;
    private JLabel lblTotalSaldo;
    private long totalSaldo = 0;
    private JButton btnTambah;

    public AplikasiKeuangan() {
        // Terapkan FlatLaf Modern Look and Feel jika tersedia secara global
        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            // Abaikan jika library belum ter-import di classpath
        }

        // Pengaturan Dasar Window
        setTitle("Manajer Keuangan Pribadi");
        setSize(700, 680);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // Konfirmasi saat close
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));

        // --- Menu Bar ---
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("Menu");
        JMenuItem menuDashboard = new JMenuItem("Dashboard");
        menuDashboard.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showDashboard();
            }
        });
        menuFile.add(menuDashboard);

        JMenuItem menuRiwayat = new JMenuItem("Riwayat Transaksi");
        menuRiwayat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRiwayat();
            }
        });
        menuFile.add(menuRiwayat);

        JMenuItem menuRefresh = new JMenuItem("Refresh Data");
        menuRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadData();
            }
        });
        menuFile.add(menuRefresh);

        menuFile.addSeparator();

        JMenuItem menuLogout = new JMenuItem("Logout");
        menuLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
        menuFile.add(menuLogout);
        menuBar.add(menuFile);
        setJMenuBar(menuBar);

        // Menangani Close Button Window
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                logout();
            }
        });

        // =================================================================
        // 1. COMPONENT HEADER (BAGIAN ATAS)
        // =================================================================
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(41, 128, 185));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        String headerTitle = "💸 Input Transaksi Baru";
        String currentUser = Database.getCurrentUsername();
        if (currentUser != null) {
            headerTitle = "💸 Input Transaksi - " + currentUser;
        }
        JLabel lblHeaderTitle = new JLabel(headerTitle);
        lblHeaderTitle.setFont(new Font("Dialog", Font.BOLD, 20));
        lblHeaderTitle.setForeground(Color.WHITE);
        lblHeaderTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblHeaderTitle);

        add(panelHeader, BorderLayout.NORTH);

        // =================================================================
        // 2. COMPONENT UTAMA (FORM & TABEL / CENTER)
        // =================================================================
        JPanel panelKontenUtama = new JPanel(new BorderLayout(0, 15));
        panelKontenUtama.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panelKontenUtama.setBackground(Color.WHITE);

        // --- Panel Form Input ---
        JPanel panelFormInput = new JPanel(new GridLayout(4, 2, 10, 14));
        panelFormInput.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), " Detail Transaksi "));
        panelFormInput.setBackground(Color.WHITE);

        Font fontLabel = new Font("Dialog", Font.PLAIN, 14);
        Font fontInput = new Font("Dialog", Font.PLAIN, 14);

        // Baris 1: Keterangan
        JLabel lblKeterangan = new JLabel("📝 Keterangan:");
        lblKeterangan.setFont(fontLabel);
        panelFormInput.add(lblKeterangan);

        txtKeterangan = new JTextField();
        txtKeterangan.setFont(fontInput);
        txtKeterangan.setPreferredSize(new Dimension(txtKeterangan.getPreferredSize().width, 32));
        panelFormInput.add(txtKeterangan);

        // Baris 2: Jumlah
        JLabel lblJumlah = new JLabel("💰 Jumlah (Rp):");
        lblJumlah.setFont(fontLabel);
        panelFormInput.add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setFont(fontInput);
        txtJumlah.setPreferredSize(new Dimension(txtJumlah.getPreferredSize().width, 32));
        panelFormInput.add(txtJumlah);

        // Baris 3: Jenis
        JLabel lblJenis = new JLabel("🔄 Jenis:");
        lblJenis.setFont(fontLabel);
        panelFormInput.add(lblJenis);

        cbJenis = new JComboBox<>(new String[] { "Pemasukan", "Pengeluaran" });
        cbJenis.setFont(fontInput);
        cbJenis.setPreferredSize(new Dimension(cbJenis.getPreferredSize().width, 32));
        panelFormInput.add(cbJenis);

        // Baris 4: Tombol Tambah Transaksi
        btnTambah = new JButton("➕ Tambah Transaksi");
        btnTambah.setBackground(new Color(41, 128, 185));
        btnTambah.setForeground(Color.WHITE);
        btnTambah.setFont(new Font("Dialog", Font.BOLD, 14));
        btnTambah.setFocusPainted(false);
        btnTambah.putClientProperty("JButton.buttonType", "roundRect");
        btnTambah.setMargin(new Insets(10, 15, 10, 15));
        btnTambah.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        panelFormInput.add(new JLabel(""));
        panelFormInput.add(btnTambah);

        panelKontenUtama.add(panelFormInput, BorderLayout.NORTH);

        // --- Tabel Riwayat (dengan kolom tanggal) ---
        String[] kolom = { "Tanggal", "Keterangan", "Jenis", "Jumlah" };
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelRiwayat = new JTable(tableModel);
        tabelRiwayat.setFont(new Font("Dialog", Font.PLAIN, 13));
        tabelRiwayat.setRowHeight(26);
        tabelRiwayat.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 13));
        tabelRiwayat.getColumnModel().getColumn(0).setPreferredWidth(130);
        tabelRiwayat.getColumnModel().getColumn(1).setPreferredWidth(220);
        tabelRiwayat.getColumnModel().getColumn(2).setPreferredWidth(90);
        tabelRiwayat.getColumnModel().getColumn(3).setPreferredWidth(120);

        JScrollPane scrollPane = new JScrollPane(tabelRiwayat);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Transaksi"));
        panelKontenUtama.add(scrollPane, BorderLayout.CENTER);

        add(panelKontenUtama, BorderLayout.CENTER);

        // =================================================================
        // 3. COMPONENT RINGKASAN SALDO (BAGIAN BAWAH)
        // =================================================================
        JPanel panelStatus = new JPanel(new BorderLayout());
        panelStatus.setBackground(Color.WHITE);
        panelStatus.setBorder(BorderFactory.createEmptyBorder(0, 20, 12, 20));

        lblTotalSaldo = new JLabel("Total Saldo: Rp 0");
        lblTotalSaldo.setFont(new Font("Dialog", Font.BOLD, 18));
        lblTotalSaldo.setHorizontalAlignment(SwingConstants.RIGHT);
        panelStatus.add(lblTotalSaldo, BorderLayout.CENTER);

        add(panelStatus, BorderLayout.SOUTH);

        // Load data dari database
        loadData();

        // --- Logika fungsional tombol ---
        btnTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tambahData();
            }
        });

        // Enter di field jumlah juga akan trigger tambah
        txtJumlah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tambahData();
            }
        });
    }

    private void tambahData() {
        String ket = txtKeterangan.getText().trim();
        String jumlahStr = txtJumlah.getText().trim();

        if (ket.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keterangan tidak boleh kosong!", "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            txtKeterangan.requestFocusInWindow();
            return;
        }

        if (jumlahStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jumlah tidak boleh kosong!", "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            txtJumlah.requestFocusInWindow();
            return;
        }

        long jml;
        try {
            jml = Long.parseLong(jumlahStr.replaceAll("[^0-9]", ""));
            if (jml <= 0) {
                JOptionPane.showMessageDialog(this, "Jumlah harus lebih besar dari 0!", "Peringatan",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan angka yang valid untuk jumlah!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            txtJumlah.requestFocusInWindow();
            txtJumlah.selectAll();
            return;
        }

        String jenis = (String) cbJenis.getSelectedItem();

        if (Database.getCurrentUsername() == null) {
            JOptionPane.showMessageDialog(this, "Sesi login telah berakhir. Silakan login ulang.",
                    "Sesi Habis", JOptionPane.WARNING_MESSAGE);
            dispose();
            SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
            return;
        }

        boolean ok = Database.addTransaction(ket, jenis, jml);
        if (!ok) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan transaksi ke database.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        loadData();
        txtKeterangan.setText("");
        txtJumlah.setText("");
        txtKeterangan.requestFocusInWindow();
    }

    private String formatRupiah(long nominal) {
        return "Rp " + String.format("%,d", nominal).replace(",", ".");
    }

    private String formatTanggal(java.sql.Timestamp ts) {
        if (ts == null) return "-";
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm");
        return sdf.format(ts);
    }

    private void updateSaldoLabel() {
        lblTotalSaldo.setText("Total Saldo: " + formatRupiah(totalSaldo));
    }

    private void loadData() {
        tableModel.setRowCount(0);
        totalSaldo = 0;
        List<Database.Transaction> transactions = Database.getTransactions();
        for (Database.Transaction tx : transactions) {
            String jumlah;
            if (tx.type.equals("Pengeluaran")) {
                totalSaldo -= tx.amount;
                jumlah = "- " + formatRupiah(tx.amount);
            } else {
                totalSaldo += tx.amount;
                jumlah = "+ " + formatRupiah(tx.amount);
            }
            tableModel.addRow(new Object[] { formatTanggal(tx.createdAt), tx.description, tx.type, jumlah });
        }
        updateSaldoLabel();
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin logout?", "Konfirmasi Logout",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Database.setCurrentUsername(null);
            dispose();
            SwingUtilities.invokeLater(() -> {
                LoginFrame login = new LoginFrame();
                login.setVisible(true);
            });
        }
    }

    private void showDashboard() {
        dispose();
        SwingUtilities.invokeLater(() -> {
            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);
        });
    }

    private void showRiwayat() {
        SwingUtilities.invokeLater(() -> {
            RiwayatFrame riwayat = new RiwayatFrame();
            riwayat.setLocationRelativeTo(this);
            riwayat.setVisible(true);
        });
    }

    public static void main(String[] args) {
        try {
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Database.initDatabase();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null,
                    "Gagal menghubungkan database: " + ex.getMessage(),
                    "Koneksi Database",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });
    }
}