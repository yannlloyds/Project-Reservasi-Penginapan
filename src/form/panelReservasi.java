/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package form;
import com.formdev.flatlaf.FlatClientProperties;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
/**
 *
 * @author yogif
 */
public class panelReservasi extends javax.swing.JPanel {

    /**
     * Creates new form panelReservasi
     */
    public panelReservasi() {
        initComponents();
        loadUser();
    loadTempat();
    tampilData();
    txtIdReservasi.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    }
    
    
    private void simpanData() {

    try {

        Connection conn =
                koneksi.getConnection();

        String sql =
        "INSERT INTO reservasi "
      + "(id_user,id_tempat,"
      + "tanggal_checkin,"
      + "tanggal_checkout,"
      + "total_bayar,"
      + "status_reservasi)"
      + "VALUES (?,?,?,?,?,?)";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        int idUser =
        Integer.parseInt(
        cbUser.getSelectedItem()
        .toString()
        .split(" - ")[0]);

        int idTempat =
        Integer.parseInt(
        cbTempat.getSelectedItem()
        .toString()
        .split(" - ")[0]);

        pst.setInt(1,idUser);
        pst.setInt(2,idTempat);

        pst.setDate(
        3,
        new java.sql.Date(
        dateCheckin.getDate().getTime()
        ));

        pst.setDate(
        4,
        new java.sql.Date(
        dateCheckout.getDate().getTime()
        ));

        pst.setDouble(
        5,
        Double.parseDouble(
        txtTotalBayar.getText()
        ));

        pst.setString(
        6,
        cbStatus.getSelectedItem()
        .toString()
        );

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
        null,
        "Reservasi berhasil ditambahkan"
        );

        tampilData();

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
        null,
        e.getMessage()
        );

    }

}
    
    private void tampilData() {

    DefaultTableModel model =
    new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("User");
    model.addColumn("Tempat");
    model.addColumn("Check In");
    model.addColumn("Check Out");
    model.addColumn("Total");
    model.addColumn("Status");

    try {

        Connection conn =
                koneksi.getConnection();

        String sql =
        "SELECT r.*,u.nama,t.nama_tempat "
      + "FROM reservasi r "
      + "JOIN users u "
      + "ON r.id_user=u.id_user "
      + "JOIN tempat t "
      + "ON r.id_tempat=t.id_tempat";

        Statement st =
                conn.createStatement();

        ResultSet rs =
                st.executeQuery(sql);

        while(rs.next()) {

            model.addRow(new Object[]{

                rs.getString("id_reservasi"),
                rs.getString("nama"),
                rs.getString("nama_tempat"),
                rs.getString("tanggal_checkin"),
                rs.getString("tanggal_checkout"),
                rs.getString("total_bayar"),
                rs.getString("status_reservasi")

            });

        }

        tabelReservasi.setModel(model);

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
        null,
        e.getMessage()
        );

    }

}
    private void loadUser() {

    try {

        Connection conn =
                koneksi.getConnection();

        String sql =
                "SELECT * FROM users";

        Statement st =
                conn.createStatement();

        ResultSet rs =
                st.executeQuery(sql);

        cbUser.removeAllItems();

        while(rs.next()) {

            cbUser.addItem(
                rs.getString("id_user")
                + " - "
                + rs.getString("nama")
            );

        }

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
            null,
            e.getMessage()
        );

    }

}
    
    private void resetForm() {

    txtIdReservasi.setText("");

    if(cbUser.getItemCount() > 0)
        cbUser.setSelectedIndex(0);

    if(cbTempat.getItemCount() > 0)
        cbTempat.setSelectedIndex(0);

    dateCheckin.setDate(null);
    dateCheckout.setDate(null);

    txtTotalBayar.setText("");

    cbStatus.setSelectedItem("pending");

}
    
    private void editData() {

    try {

        Connection conn =
                koneksi.getConnection();

        String sql =
        "UPDATE reservasi SET "
      + "id_user=?, "
      + "id_tempat=?, "
      + "tanggal_checkin=?, "
      + "tanggal_checkout=?, "
      + "total_bayar=?, "
      + "status_reservasi=? "
      + "WHERE id_reservasi=?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        int idUser =
        Integer.parseInt(
        cbUser.getSelectedItem()
        .toString()
        .split(" - ")[0]);

        int idTempat =
        Integer.parseInt(
        cbTempat.getSelectedItem()
        .toString()
        .split(" - ")[0]);

        pst.setInt(1, idUser);
        pst.setInt(2, idTempat);

        pst.setDate(
        3,
        new java.sql.Date(
        dateCheckin.getDate().getTime()));

        pst.setDate(
        4,
        new java.sql.Date(
        dateCheckout.getDate().getTime()));

        pst.setDouble(
        5,
        Double.parseDouble(
        txtTotalBayar.getText()));

        pst.setString(
        6,
        cbStatus.getSelectedItem()
        .toString());

        pst.setInt(
        7,
        Integer.parseInt(
        txtIdReservasi.getText()));

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
        null,
        "Reservasi berhasil diubah");

        tampilData();
        resetForm();

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
        null,
        "Gagal edit : "
        + e.getMessage());

    }

}
    private void hapusData() {

    try {

        int konfirmasi =
        JOptionPane.showConfirmDialog(
        null,
        "Yakin ingin menghapus data?",
        "Konfirmasi",
        JOptionPane.YES_NO_OPTION);

        if(konfirmasi ==
           JOptionPane.NO_OPTION) {

            return;
        }

        Connection conn =
                koneksi.getConnection();

        String sql =
        "DELETE FROM reservasi "
      + "WHERE id_reservasi=?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setInt(
        1,
        Integer.parseInt(
        txtIdReservasi.getText()));

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
        null,
        "Reservasi berhasil dihapus");

        tampilData();
        resetForm();

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
        null,
        "Gagal hapus : "
        + e.getMessage());

    }

}
    
    private void loadTempat() {

    try {

        Connection conn =
                koneksi.getConnection();

        String sql =
                "SELECT * FROM tempat";

        Statement st =
                conn.createStatement();

        ResultSet rs =
                st.executeQuery(sql);

        cbTempat.removeAllItems();

        while(rs.next()) {

            cbTempat.addItem(
                rs.getString("id_tempat")
                + " - "
                + rs.getString("nama_tempat")
            );

        }

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
            null,
            e.getMessage()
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelReservasi = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtIdReservasi = new javax.swing.JButton();
        dateCheckin = new com.toedter.calendar.JDateChooser();
        txtTotalBayar = new javax.swing.JTextField();
        cbStatus = new javax.swing.JComboBox<>();
        dateCheckout = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cbUser = new javax.swing.JComboBox<>();
        cbTempat = new javax.swing.JComboBox<>();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setBackground(new java.awt.Color(238, 242, 247));

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        tabelReservasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabelReservasi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelReservasiMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabelReservasi);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 845, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 489, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Data Reservasi");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("ID");

        txtIdReservasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdReservasiActionPerformed(evt);
            }
        });

        txtTotalBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalBayarActionPerformed(evt);
            }
        });

        cbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "pending", "checkin", "checkout", "cancel" }));
        cbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbStatusActionPerformed(evt);
            }
        });

        jLabel3.setText("Tanggal Check in");

        jLabel4.setText("Tanggal Check Out");

        jLabel5.setText("Total Bayar");

        jLabel7.setText("Status");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtIdReservasi)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(dateCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(49, 49, 49)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jLabel5)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(87, 87, 87)
                        .addComponent(dateCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(104, 104, 104)
                        .addComponent(jLabel4)))
                .addGap(69, 69, 69))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtIdReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(dateCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(15, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(dateCheckout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTotalBayar))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cbStatus)))
                        .addGap(17, 17, 17))))
        );

        jLabel6.setText("Kelola Reservasi");

        cbUser.setBackground(new java.awt.Color(51, 153, 255));
        cbUser.setForeground(new java.awt.Color(255, 255, 255));
        cbUser.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbUserActionPerformed(evt);
            }
        });

        cbTempat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbTempat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTempatActionPerformed(evt);
            }
        });

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        jLabel8.setText("User");

        jLabel9.setText("Tempat");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit)
                    .addComponent(btnHapus)
                    .addComponent(btnReset)
                    .addComponent(btnSimpan)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel2))
                .addContainerGap(880, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbUser, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbTempat, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(8, 8, 8))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
simpanData();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
editData();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
hapusData();        
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void txtIdReservasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdReservasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdReservasiActionPerformed

    private void txtTotalBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalBayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalBayarActionPerformed

    private void cbUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbUserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbUserActionPerformed

    private void cbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbStatusActionPerformed

    private void tabelReservasiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelReservasiMouseClicked
    try {

        int baris =
                tabelReservasi.getSelectedRow();

        txtIdReservasi.setText(
                tabelReservasi.getValueAt(
                        baris,
                        0
                ).toString()
        );

        cbUser.setSelectedItem(
                tabelReservasi.getValueAt(
                        baris,
                        1
                ).toString()
        );

        cbTempat.setSelectedItem(
                tabelReservasi.getValueAt(
                        baris,
                        2
                ).toString()
        );

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "yyyy-MM-dd"
                );

        dateCheckin.setDate(
                sdf.parse(
                        tabelReservasi.getValueAt(
                                baris,
                                3
                        ).toString()
                )
        );

        dateCheckout.setDate(
                sdf.parse(
                        tabelReservasi.getValueAt(
                                baris,
                                4
                        ).toString()
                )
        );

        txtTotalBayar.setText(
                tabelReservasi.getValueAt(
                        baris,
                        5
                ).toString()
        );

        cbStatus.setSelectedItem(
                tabelReservasi.getValueAt(
                        baris,
                        6
                ).toString()
        );

    }
    catch(Exception e){

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

    }
    }//GEN-LAST:event_tabelReservasiMouseClicked

    private void cbTempatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTempatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbTempatActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cbStatus;
    private javax.swing.JComboBox<String> cbTempat;
    private javax.swing.JComboBox<String> cbUser;
    private com.toedter.calendar.JDateChooser dateCheckin;
    private com.toedter.calendar.JDateChooser dateCheckout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tabelReservasi;
    private javax.swing.JButton txtIdReservasi;
    private javax.swing.JTextField txtTotalBayar;
    // End of variables declaration//GEN-END:variables
}
