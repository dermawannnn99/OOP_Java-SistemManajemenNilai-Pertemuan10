/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package akademik;

/**
 *
 * @author HYPE 5
 */

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class sistemakademik extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = 
        java.util.logging.Logger.getLogger(sistemakademik.class.getName());

    public sistemakademik() {
        initComponents();
        // Set agar field Nilai Akhir tidak bisa diedit manual
        nilaiAkhir.setEditable(false);
        
        // Hapus baris kosong default di tabel
        DefaultTableModel model = (DefaultTableModel) tabelNilai.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        // ====== MULAI HIAS INPUTAN ======
    hiasInputan();
    
    // ====== MULAI HIAS BUTTON ======
    hiasButton();
    
    // ====== MULAI HIAS TABEL ======
    hiasTabel();
    
    proteksiNilaiAkhir();
    }

    private void proteksiNilaiAkhir() {
    // Tambahkan KeyListener ke nilaiAkhir
    nilaiAkhir.addKeyListener(new java.awt.event.KeyAdapter() {
        @Override
        public void keyPressed(java.awt.event.KeyEvent evt) {
            // Jika user mengetik, tampilkan peringatan
            if (evt.getKeyCode() != java.awt.event.KeyEvent.VK_DELETE &&
                evt.getKeyCode() != java.awt.event.KeyEvent.VK_BACK_SPACE &&
                evt.getKeyCode() != java.awt.event.KeyEvent.VK_LEFT &&
                evt.getKeyCode() != java.awt.event.KeyEvent.VK_RIGHT) {
                
                JOptionPane.showMessageDialog(null,
                    "❌ PERINGATAN!\n\n" +
                    "Ini bukan form inputan!\n" +
                    "Nilai Akhir otomatis terhitung dari 5 nilai Anda.\n\n" +
                    "Silakan isi nilai 1-5 terlebih dahulu, lalu klik SIMPAN.",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE);
                
                // Bersihkan karakter yang masuk
                nilaiAkhir.setText("");
                evt.consume(); // Hentikan input
            }
        }
    });
}

    private void hiasInputan() {
    // Style TextFields - Border & Background
    javax.swing.border.Border borderGaris = new javax.swing.border.LineBorder(
        new java.awt.Color(100, 149, 237), 2);
    
    // Terapkan ke semua TextField (font biarkan Verdana dari form)
    nim.setBorder(borderGaris);
    nim.setBackground(new java.awt.Color(240, 248, 255));
    nim.setForeground(java.awt.Color.BLACK);
    
    nama.setBorder(borderGaris);
    nama.setBackground(new java.awt.Color(240, 248, 255));
    nama.setForeground(java.awt.Color.BLACK);
    
    alamat.setBorder(borderGaris);
    alamat.setBackground(new java.awt.Color(240, 248, 255));
    alamat.setForeground(java.awt.Color.BLACK);
    
    matkul.setBorder(borderGaris);
    matkul.setBackground(new java.awt.Color(240, 248, 255));
    matkul.setForeground(java.awt.Color.BLACK);
    
    nilai1.setBorder(borderGaris);
    nilai1.setBackground(new java.awt.Color(240, 248, 255));
    nilai1.setForeground(java.awt.Color.BLACK);
    
    nilai2.setBorder(borderGaris);
    nilai2.setBackground(new java.awt.Color(240, 248, 255));
    nilai2.setForeground(java.awt.Color.BLACK);
    
    nilai3.setBorder(borderGaris);
    nilai3.setBackground(new java.awt.Color(240, 248, 255));
    nilai3.setForeground(java.awt.Color.BLACK);
    
    nilai4.setBorder(borderGaris);
    nilai4.setBackground(new java.awt.Color(240, 248, 255));
    nilai4.setForeground(java.awt.Color.BLACK);
    
    nilai5.setBorder(borderGaris);
    nilai5.setBackground(new java.awt.Color(240, 248, 255));
    nilai5.setForeground(java.awt.Color.BLACK);
    
    nilaiAkhir.setBorder(borderGaris);
    nilaiAkhir.setBackground(new java.awt.Color(240, 248, 255));
    nilaiAkhir.setForeground(java.awt.Color.BLACK);
}

private void hiasTabel() {
    // Header Styling - LEBIH KUAT
    javax.swing.table.JTableHeader header = tabelNilai.getTableHeader();
    header.setBackground(new java.awt.Color(52, 152, 219)); // Biru lebih terang
    header.setForeground(java.awt.Color.BLACK); // Text HITAM
    header.setFont(new java.awt.Font("Verdana", java.awt.Font.BOLD, 13));
    header.setPreferredSize(new java.awt.Dimension(0, 30));
    
    // Custom Header Renderer
    header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(
            javax.swing.JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {
            
            java.awt.Component comp = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);
            
            comp.setBackground(new java.awt.Color(52, 152, 219));
            comp.setForeground(java.awt.Color.BLACK);
            comp.setFont(new java.awt.Font("Verdana", java.awt.Font.BOLD, 13));
            
            return comp;
        }
    });
    
    // Row Styling
    tabelNilai.setFont(new java.awt.Font("Verdana", java.awt.Font.PLAIN, 12));
    tabelNilai.setRowHeight(25);
    tabelNilai.setGridColor(new java.awt.Color(180, 180, 180));
    tabelNilai.setSelectionBackground(new java.awt.Color(52, 152, 219));
    tabelNilai.setSelectionForeground(java.awt.Color.BLACK);
    
    // Default Renderer untuk row data
    tabelNilai.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(
            javax.swing.JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {
            
            java.awt.Component comp = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);
            
            // Text selalu HITAM
            comp.setForeground(java.awt.Color.BLACK);
            
            if (isSelected) {
                // Saat dipilih
                comp.setBackground(new java.awt.Color(52, 152, 219));
                comp.setForeground(java.awt.Color.BLACK);
            } else {
                // Normal
                if (row % 2 == 0) {
                    comp.setBackground(new java.awt.Color(245, 245, 245)); // Abu abu terang
                } else {
                    comp.setBackground(java.awt.Color.WHITE);
                }
                comp.setForeground(java.awt.Color.BLACK);
            }
            
            return comp;
        }
    });
}

    private void hiasButton() {
    // Style Button Simpan
    btnSimpan.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
    btnSimpan.setBackground(new java.awt.Color(34, 177, 76));
    btnSimpan.setForeground(java.awt.Color.WHITE);
    btnSimpan.setFocusPainted(false);
    btnSimpan.setBorderPainted(false);
    btnSimpan.setPreferredSize(new java.awt.Dimension(120, 40));
    btnSimpan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    
    // Style Button Hapus
    btnHapus.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
    btnHapus.setBackground(new java.awt.Color(224, 62, 45));
    btnHapus.setForeground(java.awt.Color.WHITE);
    btnHapus.setFocusPainted(false);
    btnHapus.setBorderPainted(false);
    btnHapus.setPreferredSize(new java.awt.Dimension(120, 40));
    btnHapus.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
}

    
private double hitungNilaiAkhir() {
    try {
        double n1 = Double.parseDouble(nilai1.getText());
        double n2 = Double.parseDouble(nilai2.getText());
        double n3 = Double.parseDouble(nilai3.getText());
        double n4 = Double.parseDouble(nilai4.getText());
        double n5 = Double.parseDouble(nilai5.getText());
        
        // Hitung dengan bobot masing-masing
        return (n1 * 0.10) + (n2 * 0.15) + (n3 * 0.25) + (n4 * 0.15) + (n5 * 0.35);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, 
            "Pastikan semua nilai diisi dengan angka yang valid!", 
            "Error Input", 
            JOptionPane.ERROR_MESSAGE);
        return 0;
    }
}

    private void bersihkanForm() {
        nim.setText("");
        nama.setText("");
        alamat.setText("");
        matkul.setText("");
        nilai1.setText("");
        nilai2.setText("");
        nilai3.setText("");
        nilai4.setText("");
        nilai5.setText("");
        nilaiAkhir.setText("");
    }
    
    private boolean validasiInput() {
    if (nim.getText().trim().isEmpty() || 
        nama.getText().trim().isEmpty() || 
        alamat.getText().trim().isEmpty() || 
        matkul.getText().trim().isEmpty() ||
        nilai1.getText().trim().isEmpty() ||
        nilai2.getText().trim().isEmpty() ||
        nilai3.getText().trim().isEmpty() ||
        nilai4.getText().trim().isEmpty() ||
        nilai5.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(this, 
            "Semua field harus diisi!", 
            "Peringatan", 
            JOptionPane.WARNING_MESSAGE);
        return false;
    }
    return true;
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new java.awt.Panel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        nim = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        nama = new javax.swing.JTextField();
        alamat = new javax.swing.JTextField();
        matkul = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        nilai1 = new javax.swing.JTextField();
        nilai2 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        nilai3 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        nilai4 = new javax.swing.JTextField();
        nilai5 = new javax.swing.JTextField();
        nilaiAkhir = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        panel2 = new java.awt.Panel();
        btnSimpan = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelNilai = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel1.setBackground(new java.awt.Color(51, 51, 51));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("NAMA");

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("NIM");

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("ALAMAT");

        nim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nimActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("MATKUL");

        jLabel5.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("NILAI 1 |10%|");

        jLabel6.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("NILAI 2 |15%|");

        nilai2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nilai2ActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("NILAI 3 |25%|");

        jLabel8.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("NILAI 4 |15%|");

        nilaiAkhir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nilaiAkhirActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("NILAI AKHIR");

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("NILAI 5 |35%|");

        panel2.setBackground(new java.awt.Color(102, 102, 102));

        btnSimpan.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        btnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/akademik/Plus-Circle--Streamline-Atlas.png"))); // NOI18N
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnHapus.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        btnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/akademik/Trash--Streamline-Atlas.png"))); // NOI18N
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel2Layout = new javax.swing.GroupLayout(panel2);
        panel2.setLayout(panel2Layout);
        panel2Layout.setHorizontalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel2Layout.createSequentialGroup()
                .addGap(253, 253, 253)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panel2Layout.setVerticalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnHapus))
                .addContainerGap())
        );

        tabelNilai.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        tabelNilai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "NIM", "NAMA", "ALAMAT", "MATA KULIAH", "NILAI AKHIR"
            }
        ));
        jScrollPane1.setViewportView(tabelNilai);

        jLabel12.setFont(new java.awt.Font("Verdana", 1, 40)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("SISTEM MANAJEMEN NILAI");

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/akademik/logo fasilkom - Salin (1).png"))); // NOI18N

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panel1Layout.createSequentialGroup()
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 149, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(nim, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(nama, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(matkul, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(47, 47, 47)
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(panel1Layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(nilai3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(32, 32, 32)
                                        .addComponent(jLabel8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(nilai4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panel1Layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(nilai1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(32, 32, 32)
                                        .addComponent(jLabel6)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(nilai2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panel1Layout.createSequentialGroup()
                                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel10)
                                            .addComponent(jLabel9))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(nilaiAkhir, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(nilai5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panel1Layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel12)))
                .addContainerGap(176, Short.MAX_VALUE))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(nim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(nilai1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nilai2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(nama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(nilai3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nilai4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(alamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(nilai5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(matkul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel9)
                        .addComponent(nilaiAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25)
                .addComponent(panel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 397, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nilaiAkhirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nilaiAkhirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nilaiAkhirActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
            // Validasi input terlebih dahulu
    if (!validasiInput()) {
        return;
    }
    
    try {
        // Hitung nilai akhir
        double hasilAkhir = hitungNilaiAkhir();
        
        // Tampilkan di field Nilai Akhir
        nilaiAkhir.setText(String.format("%.2f", hasilAkhir));
        
        // Dapatkan model tabel
        DefaultTableModel model = (DefaultTableModel) tabelNilai.getModel();
        
        // Tambahkan data ke tabel
        model.addRow(new Object[]{
            nim.getText(),
            nama.getText(),
            alamat.getText(),
            matkul.getText(),
            String.format("%.2f", hasilAkhir)
        });
        
        // Tampilkan pesan sukses
        JOptionPane.showMessageDialog(this, 
            "Data berhasil disimpan!", 
            "Sukses", 
            JOptionPane.INFORMATION_MESSAGE);
        
        // Bersihkan form untuk input berikutnya
        bersihkanForm();
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, 
            "Terjadi kesalahan: " + e.getMessage(), 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }// TODO add your handling code here:
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
            // Dapatkan model tabel
    DefaultTableModel model = (DefaultTableModel) tabelNilai.getModel();
    
    // Dapatkan baris yang dipilih
    int selectedRow = tabelNilai.getSelectedRow();
    
    // Cek apakah ada baris yang dipilih
    if (selectedRow >= 0) {
        // Konfirmasi penghapusan
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Apakah Anda yakin ingin menghapus data ini?", 
            "Konfirmasi Hapus", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Hapus baris dari tabel
            model.removeRow(selectedRow);
            
            JOptionPane.showMessageDialog(this, 
                "Data berhasil dihapus!", 
                "Sukses", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    } else {
        // Jika tidak ada baris yang dipilih
        JOptionPane.showMessageDialog(this, 
            "Pilih data yang ingin dihapus terlebih dahulu!", 
            "Peringatan", 
            JOptionPane.WARNING_MESSAGE);
    }// TODO add your handling code here:
    }//GEN-LAST:event_btnHapusActionPerformed

    private void nimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nimActionPerformed

    private void nilai2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nilai2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nilai2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new sistemakademik().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField alamat;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField matkul;
    private javax.swing.JTextField nama;
    private javax.swing.JTextField nilai1;
    private javax.swing.JTextField nilai2;
    private javax.swing.JTextField nilai3;
    private javax.swing.JTextField nilai4;
    private javax.swing.JTextField nilai5;
    private javax.swing.JTextField nilaiAkhir;
    private javax.swing.JTextField nim;
    private java.awt.Panel panel1;
    private java.awt.Panel panel2;
    private javax.swing.JTable tabelNilai;
    // End of variables declaration//GEN-END:variables
}
