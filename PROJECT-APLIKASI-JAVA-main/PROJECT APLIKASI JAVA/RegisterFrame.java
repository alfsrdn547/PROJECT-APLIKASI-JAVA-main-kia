import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class RegisterFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword, txtConfirmPassword;
    private JButton btnRegister, btnBack;
    private JLabel lblError;

    public RegisterFrame() {
        // Pengaturan Window
        setTitle("Register - Manajer Keuangan");
        setSize(600, 540);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Saat window ditutup, kembali ke login
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                kembaliKeLogin();
            }
        });

        // --- Panel Judul (Atas) ---
        JPanel panelJudul = new JPanel();
        panelJudul.setBackground(new Color(41, 128, 185));
        panelJudul.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        JLabel lblJudul = new JLabel("📝 REGISTER AKUN BARU");
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 22));
        panelJudul.add(lblJudul);
        add(panelJudul, BorderLayout.NORTH);

        // --- Panel Form (Tengah) ---
        JPanel panelForm = new JPanel(new GridLayout(6, 1, 8, 12));
        panelForm.setBorder(BorderFactory.createEmptyBorder(40, 70, 30, 70));
        panelForm.setBackground(Color.WHITE);

        // Label Username
        JLabel lblUsername = new JLabel("👤 Username:");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblUsername);

        // Text Field Username
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 16));
        txtUsername.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    txtPassword.requestFocusInWindow();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }
        });
        panelForm.add(txtUsername);

        // Label Password
        JLabel lblPassword = new JLabel("🔒 Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblPassword);

        // Text Field Password
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 16));
        txtPassword.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    txtConfirmPassword.requestFocusInWindow();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }
        });
        panelForm.add(txtPassword);

        // Label Confirm Password
        JLabel lblConfirmPassword = new JLabel("🔒 Konfirmasi Password:");
        lblConfirmPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblConfirmPassword);

        // Text Field Confirm Password
        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setFont(new Font("Arial", Font.PLAIN, 16));
        txtConfirmPassword.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    prosesRegister();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }
        });
        panelForm.add(txtConfirmPassword);

        add(panelForm, BorderLayout.CENTER);

        // --- Panel Error dan Tombol (Bawah) ---
        JPanel panelBawah = new JPanel(new BorderLayout(10, 10));
        panelBawah.setBorder(BorderFactory.createEmptyBorder(8, 50, 18, 50));
        panelBawah.setBackground(Color.WHITE);

        // Label Error
        lblError = new JLabel("");
        lblError.setForeground(new Color(192, 57, 43));
        lblError.setFont(new Font("Arial", Font.PLAIN, 13));
        lblError.setHorizontalAlignment(SwingConstants.CENTER);
        panelBawah.add(lblError, BorderLayout.NORTH);

        // Panel Tombol
        JPanel panelTombol = new JPanel(new GridLayout(1, 2, 12, 0));
        panelTombol.setBackground(Color.WHITE);

        btnRegister = new JButton("✅ Daftar");
        btnRegister.setBackground(new Color(46, 204, 113));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegister.setFocusPainted(false);
        btnRegister.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesRegister();
            }
        });
        panelTombol.add(btnRegister);

        btnBack = new JButton("↩ Kembali ke Login");
        btnBack.setBackground(new Color(149, 165, 166));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setFocusPainted(false);
        btnBack.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kembaliKeLogin();
            }
        });
        panelTombol.add(btnBack);

        panelBawah.add(panelTombol, BorderLayout.CENTER);

        add(panelBawah, BorderLayout.SOUTH);

        // Set Background
        setBackground(Color.WHITE);

        SwingUtilities.invokeLater(() -> txtUsername.requestFocusInWindow());
    }

    private void prosesRegister() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            lblError.setText("Semua field harus diisi!");
            return;
        }

        if (username.length() < 3) {
            lblError.setText("Username minimal 3 karakter!");
            return;
        }

        if (password.length() < 3) {
            lblError.setText("Password minimal 3 karakter!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            lblError.setText("Password dan konfirmasi password tidak cocok!");
            txtConfirmPassword.setText("");
            txtConfirmPassword.requestFocusInWindow();
            return;
        }

        boolean registered = Database.registerUser(username, password);
        if (registered) {
            JOptionPane.showMessageDialog(this,
                    "Registrasi berhasil! Silakan login dengan akun baru.",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);
            kembaliKeLogin();
        } else {
            lblError.setText("Username sudah terdaftar atau terjadi kesalahan.");
        }
    }

    private void kembaliKeLogin() {
        // Tutup register frame
        dispose();

        // Pastikan tidak ada window login yang aktif
        Window[] windows = Window.getWindows();
        boolean loginExists = false;
        for (Window w : windows) {
            if (w instanceof LoginFrame && w.isVisible()) {
                loginExists = true;
                break;
            }
        }
        if (!loginExists) {
            SwingUtilities.invokeLater(() -> {
                LoginFrame login = new LoginFrame();
                login.setVisible(true);
            });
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
            RegisterFrame register = new RegisterFrame();
            register.setVisible(true);
        });
    }
}