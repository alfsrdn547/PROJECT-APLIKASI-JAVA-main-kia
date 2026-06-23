import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardFrame extends JFrame {
    private JLabel lblWelcome, lblTotalSaldo, lblTotalPemasukan, lblTotalPengeluaran;
    private JButton btnTambahTransaksi, btnLihatRiwayat, btnLihatUsers, btnLogout;
    private PieChartPanel chartPanel;

    public DashboardFrame() {
        // Pengaturan Window
        setTitle("Dashboard - Manajer Keuangan");
        setSize(1100, 780);
        setMinimumSize(new Dimension(1100, 780));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        // Warna tema
        Color primary = new Color(41, 128, 185);

        // --- Panel Judul (Atas) ---
        JPanel panelJudul = new JPanel(new BorderLayout());
        panelJudul.setBackground(primary);
        panelJudul.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        String currentUser = Database.getCurrentUsername();
        lblWelcome = new JLabel("Selamat Datang, " + (currentUser != null ? currentUser : "Pengguna") + "!");
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 22));
        panelJudul.add(lblWelcome, BorderLayout.WEST);

        JLabel lblSubtitle = new JLabel("Dashboard Keuangan");
        lblSubtitle.setForeground(new Color(236, 240, 241));
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        panelJudul.add(lblSubtitle, BorderLayout.EAST);
        add(panelJudul, BorderLayout.NORTH);

        // --- Panel Ringkasan (Tengah) ---
        JPanel panelRingkasan = new JPanel(new BorderLayout(15, 15));
        panelRingkasan.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        panelRingkasan.setBackground(Color.WHITE);

        // Panel Pie Chart
        JPanel panelChart = new JPanel(new BorderLayout());
        panelChart.setBackground(Color.WHITE);
        panelChart.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                "Distribusi Transaksi",
                0, 0,
                new Font("Arial", Font.BOLD, 13)));
        chartPanel = new PieChartPanel();
        panelChart.add(chartPanel, BorderLayout.CENTER);
        panelRingkasan.add(panelChart, BorderLayout.CENTER);

        // Panel Card Ringkasan (3 card horizontal)
        JPanel panelCards = new JPanel(new GridLayout(1, 3, 15, 0));
        panelCards.setBackground(Color.WHITE);
        panelCards.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        lblTotalSaldo = new JLabel("Rp 0");
        lblTotalSaldo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotalSaldo.setHorizontalAlignment(SwingConstants.CENTER);
        panelCards.add(createCard("💼 Total Saldo", lblTotalSaldo, primary));

        lblTotalPemasukan = new JLabel("Rp 0");
        lblTotalPemasukan.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotalPemasukan.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalPemasukan.setForeground(new Color(39, 174, 96));
        panelCards.add(createCard("📈 Pemasukan", lblTotalPemasukan, new Color(39, 174, 96)));

        lblTotalPengeluaran = new JLabel("Rp 0");
        lblTotalPengeluaran.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotalPengeluaran.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalPengeluaran.setForeground(new Color(192, 57, 43));
        panelCards.add(createCard("📉 Pengeluaran", lblTotalPengeluaran, new Color(192, 57, 43)));

        panelRingkasan.add(panelCards, BorderLayout.SOUTH);
        add(panelRingkasan, BorderLayout.CENTER);

        // --- Panel Tombol (Bawah) ---
        JPanel panelTombol = new JPanel(new GridLayout(2, 4, 12, 12));
        panelTombol.setBackground(Color.WHITE);
        panelTombol.setBorder(BorderFactory.createEmptyBorder(10, 20, 15, 20));

        Dimension btnSize = new Dimension(180, 48);

        btnTambahTransaksi = new JButton("➕ Tambah Transaksi");
        btnTambahTransaksi.setBackground(primary);
        btnTambahTransaksi.setForeground(Color.WHITE);
        btnTambahTransaksi.putClientProperty("JButton.buttonType", "roundRect");
        btnTambahTransaksi.setFont(new Font("Dialog", Font.BOLD, 13));
        btnTambahTransaksi.setFocusPainted(false);
        btnTambahTransaksi.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnTambahTransaksi.setPreferredSize(btnSize);
        btnTambahTransaksi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Buka halaman tambah transaksi
                SwingUtilities.invokeLater(() -> {
                    AplikasiKeuangan app = new AplikasiKeuangan();
                    app.setVisible(true);
                    setVisible(false); // Sembunyikan dashboard
                });
            }
        });
        panelTombol.add(btnTambahTransaksi);

        JButton btnRefresh = new JButton("🔄 Refresh");
        btnRefresh.setBackground(new Color(142, 68, 173));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.putClientProperty("JButton.buttonType", "roundRect");
        btnRefresh.setFont(new Font("Dialog", Font.BOLD, 13));
        btnRefresh.setFocusPainted(false);
        btnRefresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRefresh.setPreferredSize(btnSize);
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateRingkasan();
            }
        });
        panelTombol.add(btnRefresh);

        btnLihatUsers = new JButton("👥 Lihat Pengguna");
        btnLihatUsers.setBackground(new Color(52, 152, 219));
        btnLihatUsers.setForeground(Color.WHITE);
        btnLihatUsers.putClientProperty("JButton.buttonType", "roundRect");
        btnLihatUsers.setFont(new Font("Dialog", Font.BOLD, 13));
        btnLihatUsers.setFocusPainted(false);
        btnLihatUsers.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLihatUsers.setPreferredSize(btnSize);
        btnLihatUsers.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showUsers();
            }
        });
        panelTombol.add(btnLihatUsers);

        JButton btnReset = new JButton("🗑 Reset Saldo");
        btnReset.setBackground(new Color(231, 76, 60));
        btnReset.setForeground(Color.WHITE);
        btnReset.putClientProperty("JButton.buttonType", "roundRect");
        btnReset.setFont(new Font("Dialog", Font.BOLD, 13));
        btnReset.setFocusPainted(false);
        btnReset.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnReset.setPreferredSize(btnSize);
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetSaldo();
            }
        });
        panelTombol.add(btnReset);

        JButton btnRiwayatTerhapus = new JButton("📂 Riwayat Terhapus");
        btnRiwayatTerhapus.setBackground(new Color(192, 57, 43));
        btnRiwayatTerhapus.setForeground(Color.WHITE);
        btnRiwayatTerhapus.putClientProperty("JButton.buttonType", "roundRect");
        btnRiwayatTerhapus.setFont(new Font("Dialog", Font.BOLD, 13));
        btnRiwayatTerhapus.setFocusPainted(false);
        btnRiwayatTerhapus.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRiwayatTerhapus.setPreferredSize(btnSize);
        btnRiwayatTerhapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRiwayatTerhapus();
            }
        });
        panelTombol.add(btnRiwayatTerhapus);

        btnLihatRiwayat = new JButton("📋 Lihat Riwayat");
        btnLihatRiwayat.setBackground(new Color(93, 173, 226));
        btnLihatRiwayat.setForeground(Color.WHITE);
        btnLihatRiwayat.putClientProperty("JButton.buttonType", "roundRect");
        btnLihatRiwayat.setFont(new Font("Dialog", Font.BOLD, 13));
        btnLihatRiwayat.setFocusPainted(false);
        btnLihatRiwayat.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLihatRiwayat.setPreferredSize(btnSize);
        btnLihatRiwayat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRiwayat();
            }
        });
        panelTombol.add(btnLihatRiwayat);

        // Placeholder kosong (kolom 7 dari 8) agar tombol Logout jadi lebar penuh di kolom 8
        JLabel placeholder = new JLabel("");
        placeholder.setBackground(Color.WHITE);
        placeholder.setOpaque(true);
        panelTombol.add(placeholder);

        btnLogout = new JButton("🚪 Logout");
        btnLogout.setBackground(new Color(192, 57, 43));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Dialog", Font.BOLD, 13));
        btnLogout.putClientProperty("JButton.buttonType", "roundRect");
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogout.setPreferredSize(btnSize);
        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
        panelTombol.add(btnLogout);

        add(panelTombol, BorderLayout.SOUTH);

        // Update ringkasan dari database
        updateRingkasan();
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(DashboardFrame.this,
                "Apakah Anda yakin ingin logout?", "Konfirmasi Logout",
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

    private void showUsers() {
        SwingUtilities.invokeLater(() -> {
            UsersFrame usersFrame = new UsersFrame();
            usersFrame.setLocationRelativeTo(this);
            usersFrame.setVisible(true);
        });
    }

    private void showRiwayat() {
        SwingUtilities.invokeLater(() -> {
            RiwayatFrame riwayat = new RiwayatFrame();
            riwayat.setLocationRelativeTo(this);
            riwayat.setVisible(true);
        });
    }

    private void showRiwayatTerhapus() {
        SwingUtilities.invokeLater(() -> {
            RiwayatTerhapusFrame riwayatTerhapus = new RiwayatTerhapusFrame();
            riwayatTerhapus.setLocationRelativeTo(this);
            riwayatTerhapus.setVisible(true);
        });
    }

    private void updateRingkasan() {
        Database.Totals totals = Database.getTotals();
        lblTotalSaldo.setText(formatRupiah(totals.totalSaldo));
        lblTotalPemasukan.setText(formatRupiah(totals.totalPemasukan));
        lblTotalPengeluaran.setText(formatRupiah(totals.totalPengeluaran));

        java.util.List<Database.Transaction> transactions = Database.getTransactions();
        chartPanel.setSegments(buildChartSegments(transactions));
    }

    private java.util.List<SegmentData> buildChartSegments(java.util.List<Database.Transaction> transactions) {
        Map<String, Long> totalsByCategory = new LinkedHashMap<>();
        for (Database.Transaction tx : transactions) {
            String label = tx.description.trim();
            if (label.isEmpty()) {
                label = tx.type;
            }
            totalsByCategory.put(label, totalsByCategory.getOrDefault(label, 0L) + Math.abs(tx.amount));
        }

        java.util.List<SegmentData> segments = new ArrayList<>();
        for (Map.Entry<String, Long> entry : totalsByCategory.entrySet()) {
            segments.add(new SegmentData(entry.getKey(), entry.getValue(), getCategoryColor(entry.getKey())));
        }
        return segments;
    }

    // POJO sederhana untuk dikirim ke PieChartPanel (menghindari inner-class generic)
    public static class SegmentData {
        public final String label;
        public final long value;
        public final Color color;
        public SegmentData(String label, long value, Color color) {
            this.label = label;
            this.value = value;
            this.color = color;
        }
    }

    private Color getCategoryColor(String category) {
        String lower = category.toLowerCase();
        if (lower.contains("belanja") || lower.contains("shopping") || lower.contains("grocery") || lower.contains("makan")) {
            return new Color(231, 76, 60); // merah
        }
        if (lower.contains("tagihan") || lower.contains("bill") || lower.contains("listrik") || lower.contains("air") || lower.contains("internet")) {
            return new Color(241, 196, 15); // kuning
        }
        if (lower.contains("transport") || lower.contains("tol") || lower.contains("bus") || lower.contains("grab") || lower.contains("ojek")) {
            return new Color(52, 152, 219); // biru
        }
        if (lower.contains("gaji") || lower.contains("income") || lower.contains("pendapatan")) {
            return new Color(46, 204, 113); // hijau
        }
        if (lower.contains("utang") || lower.contains("hutang") || lower.contains("pinjaman")) {
            return new Color(155, 89, 182); // ungu
        }
        return new Color(52, 73, 94); // default
    }

    private void resetSaldo() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Reset saldo akan menghapus transaksi aktif, namun riwayatnya TETAP AMAN dan tersimpan.\n"
                        + "Anda dapat melihat dan memulihkan transaksi terhapus dari menu 'Riwayat Terhapus'.\n\n"
                        + "Apakah Anda yakin ingin mereset saldo?",
                "Konfirmasi Reset", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (Database.resetTransactions()) {
                updateRingkasan();
                JOptionPane.showMessageDialog(this,
                        "Saldo berhasil direset!\n"
                                + "Riwayat transaksi tersimpan dengan aman.\n"
                                + "Buka 'Riwayat Terhapus' untuk melihat atau memulihkannya.",
                        "Reset Berhasil",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Error saat mereset data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private String formatRupiah(long nominal) {
        return "Rp " + String.format("%,d", nominal).replace(",", ".");
    }

    private JPanel createCard(String title, JLabel valueLabel, Color color) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 13));
        lblTitle.setForeground(Color.DARK_GRAY);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        valueLabel.setForeground(color);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private class PieChartPanel extends JPanel {
        private java.util.List<SegmentData> segments = new ArrayList<>();

        public PieChartPanel() {
            setBackground(Color.WHITE);
        }

        public void setSegments(java.util.List<SegmentData> segments) {
            this.segments = segments;
            repaint();
        }

        @Override
        public Dimension getPreferredSize() {
            // Memberi ruang chart + legend di bawahnya
            return new Dimension(720, 460);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int panelWidth = getWidth();
            int panelHeight = getHeight();

            // Area chart di atas, legend di bawah
            int legendHeight = Math.max(40, segments.size() * 22 + 20);
            int chartAreaHeight = panelHeight - legendHeight - 10;
            int chartSize = Math.min(panelWidth - 40, chartAreaHeight - 10);
            if (chartSize <= 0) chartSize = 200;
            int cx = (panelWidth - chartSize) / 2;
            int cy = 10;

            long total = 0;
            for (SegmentData s : segments) {
                total += s.value;
            }

            if (total <= 0) {
                // Tampilan kosong
                g2.setColor(new Color(245, 245, 245));
                g2.fillOval(cx, cy, chartSize, chartSize);
                g2.setStroke(new BasicStroke(2));
                g2.setColor(new Color(220, 220, 220));
                g2.drawOval(cx, cy, chartSize, chartSize);

                g2.setColor(Color.DARK_GRAY);
                g2.setFont(new Font("Arial", Font.PLAIN, 14));
                String text = "Belum ada data transaksi";
                FontMetrics fm = g2.getFontMetrics();
                int textWidth = fm.stringWidth(text);
                g2.drawString(text, cx + (chartSize - textWidth) / 2, cy + chartSize / 2 + fm.getAscent() / 2);
                return;
            }

            int startAngle = 0;
            for (SegmentData s : segments) {
                int angle = (int) Math.round((double) s.value / total * 360);
                g2.setColor(s.color);
                g2.fillArc(cx, cy, chartSize, chartSize, startAngle, angle);
                startAngle += angle;
            }

            // Lubang tengah (donut)
            int inset = chartSize / 4;
            g2.setColor(Color.WHITE);
            g2.fillOval(cx + inset, cy + inset, chartSize - inset * 2, chartSize - inset * 2);
            g2.setColor(new Color(230, 230, 230));
            g2.drawOval(cx + inset, cy + inset, chartSize - inset * 2, chartSize - inset * 2);

            // Label total di tengah donut
            String totalText = "Total";
            String totalValue = formatRupiah(total);
            g2.setColor(Color.DARK_GRAY);
            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            FontMetrics fm = g2.getFontMetrics();
            int tx = cx + chartSize / 2 - fm.stringWidth(totalText) / 2;
            g2.drawString(totalText, tx, cy + chartSize / 2 - 4);
            g2.setFont(new Font("Arial", Font.BOLD, 13));
            FontMetrics fm2 = g2.getFontMetrics();
            int vx = cx + chartSize / 2 - fm2.stringWidth(totalValue) / 2;
            g2.drawString(totalValue, vx, cy + chartSize / 2 + fm2.getAscent() + 2);

            // Legend di bawah chart
            int dotSize = 12;
            int legendY = cy + chartSize + 18;
            int maxLegendWidth = panelWidth - 30;

            for (int i = 0; i < segments.size(); i++) {
                SegmentData s = segments.get(i);
                int rowY = legendY + (i * 22);
                g2.setColor(s.color);
                g2.fillOval(15, rowY, dotSize, dotSize);
                g2.setColor(new Color(44, 62, 80));
                g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
                String label = s.label + " - " + formatRupiah(s.value);
                // Potong label panjang
                FontMetrics lfm = g2.getFontMetrics();
                if (lfm.stringWidth(label) > maxLegendWidth) {
                    while (lfm.stringWidth(label + "...") > maxLegendWidth && label.length() > 5) {
                        label = label.substring(0, label.length() - 1);
                    }
                    label = label + "...";
                }
                g2.drawString(label, 33, rowY + 10);
            }
        }
    }
}