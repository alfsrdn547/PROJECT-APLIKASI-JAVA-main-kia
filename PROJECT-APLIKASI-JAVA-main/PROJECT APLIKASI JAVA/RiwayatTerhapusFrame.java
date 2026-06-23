import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class RiwayatTerhapusFrame extends JFrame {
    private JTable tabelRiwayat;
    private DefaultTableModel tableModel;

    public RiwayatTerhapusFrame() {
        // Pengaturan Window
        setTitle("Riwayat Transaksi Terhapus - Manajer Keuangan");
        setSize(900, 540);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        // --- Panel Judul (Atas) ---
        JPanel panelJudul = new JPanel();
        panelJudul.setBackground(new Color(192, 57, 43));
        panelJudul.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        JLabel lblJudul = new JLabel("🗑 RIWAYAT TRANSAKSI TERHAPUS (DARI RESET SALDO)");
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        panelJudul.add(lblJudul);
        add(panelJudul, BorderLayout.NORTH);

        // --- Tabel Riwayat (Tengah) ---
        String[] kolom = { "ID", "Tanggal Transaksi", "Keterangan", "Jenis", "Jumlah", "Dihapus Pada" };
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelRiwayat = new JTable(tableModel);
        tabelRiwayat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelRiwayat.setFont(new Font("Arial", Font.PLAIN, 12));
        tabelRiwayat.setRowHeight(26);
        tabelRiwayat.setShowGrid(false);
        tabelRiwayat.setIntercellSpacing(new Dimension(0, 0));
        tabelRiwayat.setSelectionBackground(new Color(229, 242, 255));
        tabelRiwayat.setSelectionForeground(Color.BLACK);

        JTableHeader header = tabelRiwayat.getTableHeader();
        header.setBackground(new Color(192, 57, 43));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 32));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

        // Lebar kolom
        tabelRiwayat.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabelRiwayat.getColumnModel().getColumn(1).setPreferredWidth(140);
        tabelRiwayat.getColumnModel().getColumn(2).setPreferredWidth(260);
        tabelRiwayat.getColumnModel().getColumn(3).setPreferredWidth(110);
        tabelRiwayat.getColumnModel().getColumn(4).setPreferredWidth(150);
        tabelRiwayat.getColumnModel().getColumn(5).setPreferredWidth(140);

        JScrollPane scrollPane = new JScrollPane(tabelRiwayat);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scrollPane, BorderLayout.CENTER);

        // Renderer kustom
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);

        tabelRiwayat.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tabelRiwayat.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        tabelRiwayat.getColumnModel().getColumn(2).setCellRenderer(leftRenderer);
        tabelRiwayat.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        tabelRiwayat.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);
        tabelRiwayat.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

        // --- Panel Bawah ---
        JPanel panelBawah = new JPanel(new BorderLayout(10, 0));
        panelBawah.setBorder(BorderFactory.createEmptyBorder(8, 15, 12, 15));
        panelBawah.setBackground(Color.WHITE);

        JLabel lblInfo = new JLabel("ℹ Riwayat ini adalah transaksi yang dihapus saat reset saldo. Klik 'Pulihkan' untuk mengembalikannya ke transaksi aktif.");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 11));
        lblInfo.setForeground(Color.DARK_GRAY);
        panelBawah.add(lblInfo, BorderLayout.WEST);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelTombol.setBackground(Color.WHITE);

        JButton btnRefresh = new JButton("🔄 Refresh");
        btnRefresh.setBackground(new Color(52, 152, 219));
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadData();
            }
        });
        styleButton(btnRefresh);
        panelTombol.add(btnRefresh);

        JButton btnPulihkan = new JButton("↩ Pulihkan ke Transaksi Aktif");
        btnPulihkan.setBackground(new Color(39, 174, 96));
        btnPulihkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pulihkanTransaksi();
            }
        });
        styleButton(btnPulihkan);
        panelTombol.add(btnPulihkan);

        JButton btnHapusPermanen = new JButton("🗑 Hapus Permanen");
        btnHapusPermanen.setBackground(new Color(231, 76, 60));
        btnHapusPermanen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hapusPermanenSemua();
            }
        });
        styleButton(btnHapusPermanen);
        panelTombol.add(btnHapusPermanen);

        JButton btnKembali = new JButton("❌ Tutup");
        btnKembali.setBackground(new Color(149, 165, 166));
        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        styleButton(btnKembali);
        panelTombol.add(btnKembali);

        panelBawah.add(panelTombol, BorderLayout.EAST);
        add(panelBawah, BorderLayout.SOUTH);

        // Load data
        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);

        List<Database.HistoryTransaction> historyList = Database.getHistoryTransactions();
        if (historyList.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Belum ada transaksi terhapus.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (Database.HistoryTransaction h : historyList) {
            String jumlah;
            if (h.type.equals("Pengeluaran")) {
                jumlah = "- " + formatRupiah(h.amount);
            } else {
                jumlah = "+ " + formatRupiah(h.amount);
            }
            tableModel.addRow(new Object[] {
                    h.id,
                    formatTanggal(h.createdAt),
                    h.description,
                    h.type,
                    jumlah,
                    formatTanggal(h.deletedAt)
            });
        }
    }

    private void pulihkanTransaksi() {
        int selectedRow = tabelRiwayat.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this,
                    "Pilih satu transaksi yang ingin dipulihkan terlebih dahulu.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int historyId = (int) tableModel.getValueAt(selectedRow, 0);
        String ket = (String) tableModel.getValueAt(selectedRow, 2);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Pulihkan transaksi '" + ket + "' ke transaksi aktif?",
                "Konfirmasi Pulihkan",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (Database.restoreTransaction(historyId)) {
                JOptionPane.showMessageDialog(this,
                        "Transaksi berhasil dipulihkan!",
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Gagal memulihkan transaksi.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hapusPermanenSemua() {
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Tidak ada data untuk dihapus.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Hapus PERMANEN semua riwayat transaksi terhapus?\nTindakan ini TIDAK DAPAT dibatalkan!",
                "Konfirmasi Hapus Permanen",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            String confirmText = JOptionPane.showInputDialog(this,
                    "Ketik 'HAPUS' untuk konfirmasi:",
                    "Konfirmasi Penghapusan Permanen",
                    JOptionPane.WARNING_MESSAGE);
            if (confirmText != null && confirmText.equalsIgnoreCase("HAPUS")) {
                if (Database.clearHistory()) {
                    JOptionPane.showMessageDialog(this,
                            "Riwayat terhapus berhasil dihapus permanen.",
                            "Sukses",
                            JOptionPane.INFORMATION_MESSAGE);
                    loadData();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Gagal menghapus riwayat.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } else if (confirmText != null) {
                JOptionPane.showMessageDialog(this,
                        "Konfirmasi salah. Penghapusan dibatalkan.",
                        "Dibatalkan",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private String formatTanggal(java.sql.Timestamp ts) {
        if (ts == null) return "-";
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm");
        return sdf.format(ts);
    }

    private String formatRupiah(long nominal) {
        return "Rp " + String.format("%,d", nominal).replace(",", ".");
    }

    private void styleButton(JButton button) {
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        button.setOpaque(true);
    }
}