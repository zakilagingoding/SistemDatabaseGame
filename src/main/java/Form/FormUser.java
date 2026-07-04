package Form;

import Main.Koneksi;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FormUser extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public FormUser() {
        // 1. Konfigurasi Frame Utama
        setTitle("Login - Sistem Database Game");
        setSize(420, 520); // Ukuran frame dibuat lebih tinggi agar proporsional
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // 2. Palet Warna UI/UX Modern
        Color bgBase = new Color(18, 18, 22);          // Background Utama (Sangat Gelap)
        Color bgInput = new Color(30, 30, 38);         // Background Kolom Input
        Color borderSubtle = new Color(70, 70, 85);    // Garis Tepi Input
        Color fgTextWhite = new Color(240, 240, 240);  // Teks Utama
        Color textMuted = new Color(160, 160, 175);    // Teks Label (Abu-abu terang)
        Color accentCyan = new Color(5, 217, 232);     // Warna Aksen Judul
        Color accentGreen = new Color(0, 255, 170);    // Warna Tombol & Kursor

        // Panel Utama
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(bgBase);
        setContentPane(mainContent);

        // ==================== HEADER PANEL ====================
        JPanel panelHeader = new JPanel(new GridLayout(2, 1));
        panelHeader.setOpaque(false);
        panelHeader.setBorder(new EmptyBorder(40, 0, 10, 0));

        JLabel lblIcon = new JLabel("🎮", SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI", Font.PLAIN, 45));
        lblIcon.setForeground(accentCyan);

        JLabel lblTitle = new JLabel("USER LOGIN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(accentCyan);
        
        panelHeader.add(lblIcon);
        panelHeader.add(lblTitle);
        mainContent.add(panelHeader, BorderLayout.NORTH);

        // ==================== CENTER FORM PANEL ====================
        // Menggunakan GridBagLayout agar form box posisinya tepat di tengah
        JPanel panelCenter = new JPanel(new GridBagLayout());
        panelCenter.setOpaque(false);

        // Wrapper untuk inputan (disusun vertikal dengan BoxLayout)
        JPanel formBox = new JPanel();
        formBox.setLayout(new BoxLayout(formBox, BoxLayout.Y_AXIS));
        formBox.setOpaque(false);
        formBox.setPreferredSize(new Dimension(300, 200));

        // Label & Input Username
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsername.setForeground(textMuted);
        lblUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        txtUsername = new JTextField();
        styleInput(txtUsername, bgInput, accentGreen, fgTextWhite, borderSubtle);

        // Label & Input Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setForeground(textMuted);
        lblPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtPassword = new JPasswordField();
        styleInput(txtPassword, bgInput, accentGreen, fgTextWhite, borderSubtle);

        // Merakit Form Box dengan jarak (Spacing) yang rapi
        formBox.add(lblUsername);
        formBox.add(Box.createRigidArea(new Dimension(0, 8))); // Jarak label ke input
        formBox.add(txtUsername);
        formBox.add(Box.createRigidArea(new Dimension(0, 20))); // Jarak antar form
        formBox.add(lblPassword);
        formBox.add(Box.createRigidArea(new Dimension(0, 8))); // Jarak label ke input
        formBox.add(txtPassword);

        panelCenter.add(formBox);
        mainContent.add(panelCenter, BorderLayout.CENTER);

        // ==================== BOTTOM BUTTON PANEL ====================
        JPanel panelSouth = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSouth.setOpaque(false);
        panelSouth.setBorder(new EmptyBorder(0, 0, 50, 0));

        btnLogin = new JButton("LOGIN SEKARANG");
        btnLogin.setPreferredSize(new Dimension(300, 45));
        btnLogin.setBackground(accentGreen); // Tombol menggunakan warna solid
        btnLogin.setForeground(new Color(20, 20, 25)); // Teks tombol gelap
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setBorder(BorderFactory.createEmptyBorder()); // Desain Flat tanpa border
        
        // Event Listener (Klik Tombol atau Tekan Enter di Password)
        btnLogin.addActionListener(e -> prosesLogin());
        txtPassword.addActionListener(e -> prosesLogin());

        panelSouth.add(btnLogin);
        mainContent.add(panelSouth, BorderLayout.SOUTH);

        // Memaksa kursor agar langsung berada di kolom Username saat aplikasi dibuka
        SwingUtilities.invokeLater(() -> txtUsername.requestFocusInWindow());
    }

    // Method pembantu untuk merapikan desain JTextField & JPasswordField
    private void styleInput(JTextField tf, Color bg, Color caret, Color fg, Color border) {
        tf.setBackground(bg);
        tf.setForeground(fg);
        tf.setCaretColor(caret); // Warna kursor ketik berkedip
        tf.setFont(new Font("Consolas", Font.PLAIN, 15));
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Mengunci ukuran kolom agar tidak membesar (Mencegah bug tidak bisa diklik)
        tf.setMaximumSize(new Dimension(300, 42));
        tf.setPreferredSize(new Dimension(300, 42));
        
        // Memberikan padding/jarak dari teks ke tepi kotak input
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border, 1),
                new EmptyBorder(10, 15, 10, 15) 
        ));
    }

    // Method Logika Login ke Database
    private void prosesLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Connection conn = Koneksi.configDB();
            String sql = "SELECT * FROM tbl_user WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Berhasil! Selamat datang, " + username, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                // Buka halaman utama
                new FormGameList().setVisible(true);
                // Tutup halaman login
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Akses Ditolak", JOptionPane.ERROR_MESSAGE);
                txtPassword.setText("");
                txtPassword.requestFocusInWindow();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Koneksi Database Gagal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Trik agar tampilan UI seragam di Windows
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new FormUser().setVisible(true);
        });
    }
}