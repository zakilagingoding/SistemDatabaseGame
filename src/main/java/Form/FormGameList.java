package Form;

import Main.Game;
import Main.Koneksi;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class FormGameList extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private ArrayList<Game> gameList;
    
    // Komponen Input Form
    private JTextField txtNama, txtHarga, txtSpekMin, txtSpekMax;
    private JButton btnTambah, btnUpdate, btnDelete, btnExport;

    public FormGameList() {
        // Konfigurasi Frame Utama 
        setTitle("Sistem Database Game - Modern UI/UX Edition");
        setSize(1000, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Palet Warna UI/UX Modern & Futuristik
        Color bgBase = new Color(18, 18, 22);        // Latar paling belakang (Darkest Gray)
        Color bgPanel = new Color(26, 26, 32);       // Latar panel form (Dark Gray)
        Color borderSubtle = new Color(50, 50, 60);  // Garis batas samar
        Color fgTextWhite = new Color(240, 240, 240);// Teks putih standar
        
        // Warna Aksen (Neon)
        Color accentPink = new Color(255, 42, 109);
        Color accentGreen = new Color(0, 255, 170);
        Color accentCyan = new Color(5, 217, 232);
        Color accentYellow = new Color(255, 211, 0);

        // Set padding utama untuk seluruh frame
        JPanel mainContent = new JPanel(new BorderLayout(15, 15));
        mainContent.setBackground(bgBase);
        mainContent.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(mainContent);

        // ==================== 1. PANEL HEADER ====================
        JLabel lblHeader = new JLabel("DATABASE MANAGEMENT SYSTEM", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHeader.setForeground(accentCyan);
        // Menambahkan spasi huruf manual pada judul agar lebih sinematik
        lblHeader.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        mainContent.add(lblHeader, BorderLayout.NORTH);

        // ==================== 2. PANEL TABEL (CENTER) ====================
        String[] columns = {"Judul Game", "Harga", "Spesifikasi Minimum", "Spesifikasi Maksimum"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        // Styling Tabel UX Baru
        table.setBackground(bgPanel);
        table.setForeground(fgTextWhite);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(38);
        table.setShowGrid(true);
        table.setGridColor(borderSubtle); // Grid sekarang berwarna abu-abu gelap, bukan pink
        table.setSelectionBackground(new Color(45, 45, 60)); // Highlight baris saat diklik
        table.setSelectionForeground(accentGreen); // Teks berubah hijau saat baris dipilih
        table.setIntercellSpacing(new Dimension(10, 5)); // Padding dalam tabel

        // Styling Header Tabel
        table.getTableHeader().setBackground(new Color(20, 20, 25));
        table.getTableHeader().setForeground(accentPink);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setPreferredSize(new Dimension(100, 45));
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, accentPink));

        // Render warna selang-seling baris tabel yang lebih *smooth*
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? bgPanel : new Color(30, 30, 38));
                }
                return c;
            }
        });

        // Event Klik Tabel untuk Mengisi Form
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    txtNama.setText(tableModel.getValueAt(row, 0).toString());
                    txtHarga.setText(tableModel.getValueAt(row, 1).toString());
                    txtSpekMin.setText(tableModel.getValueAt(row, 2).toString());
                    txtSpekMax.setText(tableModel.getValueAt(row, 3).toString());
                    txtNama.setEditable(false); // Kunci Primary Key
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgBase);
        // Border scrollpane dibuat tipis dan elegan
        scrollPane.setBorder(BorderFactory.createLineBorder(borderSubtle, 1));
        mainContent.add(scrollPane, BorderLayout.CENTER);

        // ==================== 3. PANEL CONTROL & INPUT (SOUTH) ====================
        JPanel panelBawah = new JPanel(new BorderLayout(0, 20));
        panelBawah.setBackground(bgBase);

        // Form Input (GridLayout dengan padding yang proporsional)
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 15, 15));
        panelInput.setBackground(bgBase);

        JLabel lblNama = new JLabel("Judul Game");
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblNama.setForeground(fgTextWhite);
        txtNama = createModernTextField(bgPanel, accentGreen, borderSubtle);

        JLabel lblHarga = new JLabel("Harga Game");
        lblHarga.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblHarga.setForeground(fgTextWhite);
        txtHarga = createModernTextField(bgPanel, accentGreen, borderSubtle);

        JLabel lblSpekMin = new JLabel("Spesifikasi Minimum");
        lblSpekMin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSpekMin.setForeground(fgTextWhite);
        txtSpekMin = createModernTextField(bgPanel, accentGreen, borderSubtle);

        JLabel lblSpekMax = new JLabel("Spesifikasi Maksimum");
        lblSpekMax.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSpekMax.setForeground(fgTextWhite);
        txtSpekMax = createModernTextField(bgPanel, accentGreen, borderSubtle);

        panelInput.add(lblNama);   panelInput.add(txtNama);
        panelInput.add(lblHarga);  panelInput.add(txtHarga);
        panelInput.add(lblSpekMin); panelInput.add(txtSpekMin);
        panelInput.add(lblSpekMax); panelInput.add(txtSpekMax);

        panelBawah.add(panelInput, BorderLayout.CENTER);

        // Panel Tombol Action Buttons
        JPanel panelButton = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelButton.setBackground(bgBase);

        btnTambah = createModernButton("TAMBAH", accentGreen);
        btnTambah.addActionListener(e -> tambahData());

        btnUpdate = createModernButton("UPDATE", accentYellow);
        btnUpdate.addActionListener(e -> updateData());

        btnDelete = createModernButton("DELETE", accentPink);
        btnDelete.addActionListener(e -> deleteData());

        btnExport = createModernButton("EXPORT DATA", accentCyan);
        btnExport.addActionListener(e -> exportToCSV());

        panelButton.add(btnTambah);
        panelButton.add(btnUpdate);
        panelButton.add(btnDelete);
        panelButton.add(btnExport);

        panelBawah.add(panelButton, BorderLayout.SOUTH);
        mainContent.add(panelBawah, BorderLayout.SOUTH);

        // Inisialisasi Data
        gameList = new ArrayList<>();
        loadGameDataFromDB();
    }

    // UX Helper: Membuat TextField dengan Inner Padding (Jarak teks ke garis)
    private JTextField createModernTextField(Color bg, Color fg, Color border) {
        JTextField tf = new JTextField();
        tf.setBackground(bg);
        tf.setForeground(fg); // Teks inputan berwarna neon
        tf.setCaretColor(fg);
        tf.setFont(new Font("Consolas", Font.PLAIN, 15));
        // Menggabungkan border garis dengan border kosong untuk menciptakan padding dalam
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border, 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return tf;
    }

    // UX Helper: Membuat Tombol Modern & Clean
    private JButton createModernButton(String text, Color accentColor) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(25, 25, 30));
        btn.setForeground(accentColor);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Kursor berubah jadi tangan saat di-hover
        // Padding tombol yang lega
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accentColor, 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        return btn;
    }

    private void clearFields() {
        txtNama.setText("");
        txtHarga.setText("");
        txtSpekMin.setText("");
        txtSpekMax.setText("");
        txtNama.setEditable(true); // Buka kembali field nama
    }

    // ==================== OPERASI DATABASE (CRUD) ====================
    
    // READ
    private void loadGameDataFromDB() {
        tableModel.setRowCount(0);
        gameList.clear();
        try {
            Connection conn = Koneksi.configDB();
            Statement stm = conn.createStatement();
            String sql = "SELECT * FROM tbl_game";
            ResultSet res = stm.executeQuery(sql);

            while (res.next()) {
                String nama = res.getString("judul_game");
                String harga = res.getString("harga");
                String spekMin = res.getString("spesifikasi_minimum");
                String spekMax = res.getString("spesifikasi_maksimum");

                Game game = new Game(nama, harga, spekMin, spekMax);
                gameList.add(game);

                Object[] rowData = {game.getNama(), game.getHarga(), game.getSpesifikasiMinimum(), game.getSpesifikasiMaksimum()};
                tableModel.addRow(rowData);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat database!\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // CREATE
    private void tambahData() {
        if(txtNama.getText().isEmpty() || txtHarga.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul Game dan Harga tidak boleh kosong!");
            return;
        }
        try {
            Connection conn = Koneksi.configDB();
            String sql = "INSERT INTO tbl_game (judul_game, harga, spesifikasi_minimum, spesifikasi_maksimum) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtNama.getText());
            pst.setString(2, txtHarga.getText());
            pst.setString(3, txtSpekMin.getText());
            pst.setString(4, txtSpekMax.getText());
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data game berhasil ditambahkan!");
            loadGameDataFromDB();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menambah data: " + e.getMessage());
        }
    }

    // UPDATE
    private void updateData() {
        if(txtNama.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!");
            return;
        }
        try {
            Connection conn = Koneksi.configDB();
            String sql = "UPDATE tbl_game SET harga=?, spesifikasi_minimum=?, spesifikasi_maksimum=? WHERE judul_game=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtHarga.getText());
            pst.setString(2, txtSpekMin.getText());
            pst.setString(3, txtSpekMax.getText());
            pst.setString(4, txtNama.getText());
            
            int status = pst.executeUpdate();
            if(status > 0) {
                JOptionPane.showMessageDialog(this, "Data game berhasil diperbarui!");
                loadGameDataFromDB();
                clearFields();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memperbarui data: " + e.getMessage());
        }
    }

    // DELETE
    private void deleteData() {
        if(txtNama.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus " + txtNama.getText() + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = Koneksi.configDB();
                String sql = "DELETE FROM tbl_game WHERE judul_game=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, txtNama.getText());
                
                int status = pst.executeUpdate();
                if(status > 0) {
                    JOptionPane.showMessageDialog(this, "Data game berhasil dihapus!");
                    loadGameDataFromDB();
                    clearFields();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
            }
        }
    }

    // EXPORT TO CSV
    private void exportToCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Simpan Hasil Export Game List");
        int userSelection = fileChooser.showSaveDialog(this);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();
            
            if (!filePath.toLowerCase().endsWith(".csv")) {
                filePath += ".csv";
            }
            
            try (FileWriter fw = new FileWriter(filePath)) {
                for (int i = 0; i < table.getColumnCount(); i++) {
                    fw.write(table.getColumnName(i) + (i == table.getColumnCount() - 1 ? "" : ","));
                }
                fw.write("\n");
                
                for (int i = 0; i < table.getRowCount(); i++) {
                    for (int j = 0; j < table.getColumnCount(); j++) {
                        String cellValue = table.getValueAt(i, j) != null ? table.getValueAt(i, j).toString().replace(",", ";") : "";
                        fw.write(cellValue + (j == table.getColumnCount() - 1 ? "" : ","));
                    }
                    fw.write("\n");
                }
                JOptionPane.showMessageDialog(this, "Database sukses diexport ke:\n" + filePath, "Export Sukses", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal melakukan export file!\nError: " + e.getMessage(), "Export Gagal", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        // Trik agar tampilan UI lebih halus merata di Windows
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new FormGameList().setVisible(true);
        });
    }
}