/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import java.awt.Image;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;

/**
 *
 * @author yogif
 */
public class FormTempat extends javax.swing.JFrame {
    String namaFoto = "";

    /**
     * Creates new form FormTempat
     */
    public FormTempat() {
         initComponents();

        tampilData();
    }

    
    private void resetForm() {

    txtIdTempat.setText("");
    txtNamaTempat.setText("");
    txtKapasitas.setText("");
    txtHarga.setText("");
    txtAlamat.setText("");
    txtFasilitas.setText("");

}
    
    private void simpanData() {

    try {

        Connection conn = koneksi.getConnection();

        String sql = "INSERT INTO tempat VALUES (?,?,?,?,?,?,?,?,?)";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, null);
        pst.setString(2, txtNamaTempat.getText());
        pst.setString(3, cbTipeTempat.getSelectedItem().toString());
        pst.setString(4, txtKapasitas.getText());
        pst.setString(5, txtHarga.getText());
        pst.setString(6, txtAlamat.getText());
        pst.setString(7, txtFasilitas.getText());
        pst.setString(8, cbStatus.getSelectedItem().toString());
        pst.setString(9, txtFoto.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(null,
                "Data Berhasil Disimpan");

        tampilData();
        resetForm();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null,
                "Data Gagal Disimpan : " + e.getMessage());

    }

}
    
    private void hapusData() {

    try {

        Connection conn = koneksi.getConnection();

        String sql = "DELETE FROM tempat WHERE id_tempat=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, txtIdTempat.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(null,
                "Data Berhasil Dihapus");

        tampilData();
        resetForm();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null,
                "Data Gagal Dihapus : " + e.getMessage());

    }

}
    
   private void editData() {

    try {

        Connection conn = koneksi.getConnection();

        String sql = "UPDATE tempat SET "
                + "nama_tempat=?, "
                + "tipe_tempat=?, "
                + "kapasitas=?, "
                + "harga_per_malam=?, "
                + "alamat=?, "
                + "fasilitas=?, "
                + "status=?, "
                + "foto=? "
                + "WHERE id_tempat=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, txtNamaTempat.getText());
        pst.setString(2, cbTipeTempat.getSelectedItem().toString());
        pst.setString(3, txtKapasitas.getText());
        pst.setString(4, txtHarga.getText());
        pst.setString(5, txtAlamat.getText());
        pst.setString(6, txtFasilitas.getText());
        pst.setString(7, cbStatus.getSelectedItem().toString());
        pst.setString(8, txtFoto.getText());
        pst.setString(9, txtIdTempat.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(null,
                "Data Berhasil Diubah");

        tampilData();
        resetForm();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null,
                "Data Gagal Diubah : " + e.getMessage());

    }

}
    
    
  private void tampilData() {

    DefaultTableModel model = new DefaultTableModel(
            new Object[][]{},
            new String[]{
                "ID",
                "Nama Tempat",
                "Tipe Tempat",
                "Kapasitas",
                "Harga/Malam",
                "Alamat",
                "Fasilitas",
                "Status",
                "Foto"
            }
    ) {

        @Override
        public Class<?> getColumnClass(int column) {

            if (column == 8) {
                return ImageIcon.class;
            }

            return Object.class;

        }

        @Override
        public boolean isCellEditable(int row, int column) {

            return false;

        }

    };

    try {

        Connection conn = koneksi.getConnection();

        String sql = "SELECT * FROM tempat";

        Statement st = conn.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            String namaFoto = rs.getString("foto");

            ImageIcon icon = null;

            try {

                Image img = new ImageIcon("images/" + namaFoto)
                        .getImage()
                        .getScaledInstance(
                                80,
                                60,
                                Image.SCALE_SMOOTH
                        );

                icon = new ImageIcon(img);

            } catch (Exception ex) {

                icon = null;

            }

            model.addRow(new Object[]{

                rs.getString("id_tempat"),
                rs.getString("nama_tempat"),
                rs.getString("tipe_tempat"),
                rs.getString("kapasitas"),
                rs.getString("harga_per_malam"),
                rs.getString("alamat"),
                rs.getString("fasilitas"),
                rs.getString("status"),
                icon

            });

        }

        tabelTempat.setModel(model);

        tabelTempat.setRowHeight(60);

        tabelTempat.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabelTempat.getColumnModel().getColumn(1).setPreferredWidth(120);
        tabelTempat.getColumnModel().getColumn(2).setPreferredWidth(100);
        tabelTempat.getColumnModel().getColumn(3).setPreferredWidth(80);
        tabelTempat.getColumnModel().getColumn(4).setPreferredWidth(120);
        tabelTempat.getColumnModel().getColumn(5).setPreferredWidth(250);
        tabelTempat.getColumnModel().getColumn(6).setPreferredWidth(250);
        tabelTempat.getColumnModel().getColumn(7).setPreferredWidth(100);
        tabelTempat.getColumnModel().getColumn(8).setPreferredWidth(120);

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Gagal Menampilkan Data : " + e.getMessage()
        );

    }

}




    


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelTempat = new javax.swing.JTable();
        txtIdTempat = new javax.swing.JTextField();
        txtNamaTempat = new javax.swing.JTextField();
        txtKapasitas = new javax.swing.JTextField();
        cbTipeTempat = new javax.swing.JComboBox<>();
        txtHarga = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtAlamat = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtFasilitas = new javax.swing.JTextArea();
        cbStatus = new javax.swing.JComboBox<>();
        jButton5 = new javax.swing.JButton();
        txtFoto = new javax.swing.JLabel();
        lblFoto = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Id Tempat");

        jLabel2.setText("Nama Tempat");

        jLabel3.setText("Tipe Tempat");

        jLabel4.setText("Kapasitas");

        jLabel5.setText("Harga / Malam");

        jLabel6.setText("Alamat");

        jLabel7.setText("Fasilitas");

        jLabel8.setText("Status");

        jButton1.setText("Simpan");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Edit");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Hapus");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("reset");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        tabelTempat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Tipe", "Kapasitas", "Harga", "Kapasitas", "Status", "Harga"
            }
        ));
        tabelTempat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelTempatMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelTempat);

        txtNamaTempat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaTempatActionPerformed(evt);
            }
        });

        txtKapasitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKapasitasActionPerformed(evt);
            }
        });

        cbTipeTempat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Villa", "Hotel", "Cottage", "Homestay", "Apartemen" }));

        txtHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaActionPerformed(evt);
            }
        });

        txtAlamat.setColumns(20);
        txtAlamat.setRows(5);
        jScrollPane2.setViewportView(txtAlamat);

        txtFasilitas.setColumns(20);
        txtFasilitas.setRows(5);
        jScrollPane3.setViewportView(txtFasilitas);

        cbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "tersedia", "dipesan", "terisi", " " }));

        jButton5.setText("Add Foto");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        txtFoto.setText("Preview");

        lblFoto.setText("jLabel9");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel6)
                                        .addComponent(jLabel4))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addGap(42, 42, 42))
                                    .addComponent(jButton1))
                                .addGap(25, 25, 25))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(29, 29, 29)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNamaTempat, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbTipeTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(109, 109, 109)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton5)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtFoto)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(txtIdTempat, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKapasitas, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jButton2)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton3)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton4)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 661, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jLabel8))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(txtIdTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNamaTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(jButton5)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbTipeTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFoto)
                    .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtKapasitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(60, 60, 60)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2)
                            .addComponent(jButton3)
                            .addComponent(jButton4)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(246, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNamaTempatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaTempatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaTempatActionPerformed

    private void txtKapasitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKapasitasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKapasitasActionPerformed

    private void txtHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHargaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
simpanData();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
 resetForm();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void tabelTempatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelTempatMouseClicked

    int baris = tabelTempat.getSelectedRow();

    txtIdTempat.setText(
            tabelTempat.getValueAt(baris, 0).toString());

    txtNamaTempat.setText(
            tabelTempat.getValueAt(baris, 1).toString());

    cbTipeTempat.setSelectedItem(
            tabelTempat.getValueAt(baris, 2).toString());

    txtKapasitas.setText(
            tabelTempat.getValueAt(baris, 3).toString());

    txtHarga.setText(
            tabelTempat.getValueAt(baris, 4).toString());

    txtAlamat.setText(
            tabelTempat.getValueAt(baris, 5).toString());

    txtFasilitas.setText(
            tabelTempat.getValueAt(baris, 6).toString());

    cbStatus.setSelectedItem(
            tabelTempat.getValueAt(baris, 7).toString());

    try {

        Connection conn = koneksi.getConnection();

        String sql = "SELECT foto FROM tempat WHERE id_tempat=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1,
                tabelTempat.getValueAt(baris, 0).toString());

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            String foto = rs.getString("foto");

            txtFoto.setText(foto);

            ImageIcon icon = new ImageIcon("images/" + foto);

            Image image = icon.getImage().getScaledInstance(
                    lblFoto.getWidth(),
                    lblFoto.getHeight(),
                    Image.SCALE_SMOOTH
            );

            lblFoto.setIcon(new ImageIcon(image));

        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null,
                "Gagal Menampilkan Foto : " + e.getMessage());

    }


    }//GEN-LAST:event_tabelTempatMouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
editData();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
hapusData();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
try {

        JFileChooser chooser = new JFileChooser();

        chooser.showOpenDialog(null);

        File file = chooser.getSelectedFile();

        if (file != null) {

            namaFoto = file.getName();

            File tujuan = new File("images/" + namaFoto);

            Files.copy(
                    file.toPath(),
                    tujuan.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            txtFoto.setText(namaFoto);

            ImageIcon icon = new ImageIcon(tujuan.getPath());

            Image image = icon.getImage().getScaledInstance(
                    lblFoto.getWidth(),
                    lblFoto.getHeight(),
                    Image.SCALE_SMOOTH
            );

            lblFoto.setIcon(new ImageIcon(image));

        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null,
                "Gagal Upload Foto : " + e.getMessage());

    }
    }//GEN-LAST:event_jButton5ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormTempat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormTempat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormTempat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormTempat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormTempat().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cbStatus;
    private javax.swing.JComboBox<String> cbTipeTempat;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JTable tabelTempat;
    private javax.swing.JTextArea txtAlamat;
    private javax.swing.JTextArea txtFasilitas;
    private javax.swing.JLabel txtFoto;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtIdTempat;
    private javax.swing.JTextField txtKapasitas;
    private javax.swing.JTextField txtNamaTempat;
    // End of variables declaration//GEN-END:variables
}
