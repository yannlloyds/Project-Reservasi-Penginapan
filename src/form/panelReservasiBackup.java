/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package form;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
/**
 *
 * @author yogif
 */
public class panelReservasiBackup extends javax.swing.JPanel {

    /**
     * Creates new form panelReservasi
     */
    public panelReservasiBackup() {
        initComponents();
        loadUser();
    loadTempat();
    tampilData();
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
        txtIdReservasi = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cbUser = new javax.swing.JComboBox<>();
        cbTempat = new javax.swing.JComboBox<>();
        dateCheckin = new com.toedter.calendar.JDateChooser();
        dateCheckout = new com.toedter.calendar.JDateChooser();
        txtTotalBayar = new javax.swing.JTextField();
        cbStatus = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelReservasi = new javax.swing.JTable();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();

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

        jLabel1.setText("id");

        cbUser.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbTempat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "pending", "checkin", "checkout", "cancel" }));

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
        jScrollPane2.setViewportView(tabelReservasi);

        btnSimpan.setText("simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnEdit.setText("edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnHapus.setText("hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setText("reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtIdReservasi)
                                .addGap(71, 71, 71)
                                .addComponent(cbUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(66, 66, 66)
                                .addComponent(cbTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(btnSimpan)
                                .addComponent(btnEdit))
                            .addComponent(btnHapus)
                            .addComponent(btnReset)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(dateCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dateCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(120, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dateCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dateCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtIdReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 107, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnSimpan)
                        .addGap(18, 18, 18)
                        .addComponent(btnEdit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnReset)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tabelReservasi;
    private javax.swing.JButton txtIdReservasi;
    private javax.swing.JTextField txtTotalBayar;
    // End of variables declaration//GEN-END:variables
}
