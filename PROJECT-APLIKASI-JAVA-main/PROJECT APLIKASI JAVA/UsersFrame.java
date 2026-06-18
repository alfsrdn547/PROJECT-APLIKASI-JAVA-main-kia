import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UsersFrame extends JFrame {
    private JTable tabelUsers;
    private DefaultTableModel tableModel;

    public UsersFrame() {
        // Pengaturan Window
        setTitle("Daftar Pengguna - Manajer Keuangan");
        setSize(620, 460);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        // --- Panel Judul (Atas) ---
        JPanel panelJudul = new JPanel();
        panelJudul.setBackground(new Color(41, 128, 185));
        panelJudul.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        JLabel lblJudul = new JLabel("👥 DAFTAR PENGGUNA TERDAFTAR");
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        panelJudul.add(lblJudul);
        add(panelJudul, BorderLayout.NORTH);

        // --- Tabel Pengguna (Tengah) ---
        String[] kolom = { "ID", "Username" };
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelUsers = new JTable(tableModel);
        tabelUsers.setFont(new Font("Arial", Font.PLAIN, 13));
        tabelUsers.setRowHeight(28);
        tabelUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelUsers.setSelectionBackground(new Color(229, 242, 255));
        tabelUsers.setSelectionForeground(Color.BLACK);
        tabelUsers.setShowGrid(false);
        tabelUsers.setIntercellSpacing(new Dimension(0, 0));

        JTableHeader header = tabelUsers.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(new Color(41, 128, 185));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 30));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

        // Lebar kolom dan perataan
        tabelUsers.getColumnModel().getColumn(0).setPreferredWidth(60);
        tabelUsers.getColumnModel().getColumn(1).setPreferredWidth(200);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tabelUsers.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tabelUsers.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(tabelUsers);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scrollPane, BorderLayout.CENTER);

        // --- Panel Tombol (Bawah) ---
        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBawah.setBackground(Color.WHITE);

        JButton btnRefresh = new JButton("🔄 Refresh");
        btnRefresh.setBackground(new Color(52, 152, 219));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Arial", Font.BOLD, 12));
        btnRefresh.setFocusPainted(false);
        btnRefresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadData();
            }
        });
        panelBawah.add(btnRefresh);

        JButton btnClose = new JButton("❌ Tutup");
        btnClose.setBackground(new Color(149, 165, 166));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFont(new Font("Arial", Font.BOLD, 12));
        btnClose.setFocusPainted(false);
        btnClose.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        panelBawah.add(btnClose);

        add(panelBawah, BorderLayout.SOUTH);

        loadData();
        setBackground(Color.WHITE);
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Database.User user : Database.getAllUsers()) {
            tableModel.addRow(new Object[] { user.id, user.username });
        }
    }

    public static void main(String[] args) {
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
            UsersFrame usersFrame = new UsersFrame();
            usersFrame.setVisible(true);
        });
    }
}