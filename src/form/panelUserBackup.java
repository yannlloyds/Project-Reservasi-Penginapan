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
public class panelUserBackup extends javax.swing.JPanel {

    /**
     * Creates new form panelUser
     */
    public panelUserBackup() {
        initComponents();
        tampilData();
        loadTempat();
    }
    
     private void resetForm(){

    txtIdUser.setText("");
    txtNama.setText("");
    txtEmail.setText("");
    txtPassword.setText("");
    txtNoHp.setText("");

    cbRole.setSelectedIndex(0);

}
     
     
     private void loadTempat() {

    try {

        Connection conn = koneksi.getConnection();

        String sql = "SELECT id_tempat, nama_tempat FROM tempat";

        Statement st = conn.createStatement();

        ResultSet rs = st.executeQuery(sql);

        cbTempatKerja.removeAllItems();

        while (rs.next()) {

            cbTempatKerja.addItem(
                    rs.getString("id_tempat")
                    + " - "
                    + rs.getString("nama_tempat")
            );

        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Gagal Load Tempat : "
                + e.getMessage()
        );

    }

}
    
    private void tampilData(){

    DefaultTableModel model =
            new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Nama");
    model.addColumn("Email");
    model.addColumn("Password");
    model.addColumn("No HP");
    model.addColumn("Role");
     model.addColumn("Tempat Kerja");

    try{

        Connection conn =
                koneksi.getConnection();

        String sql =
                "SELECT * FROM users";

        Statement st =
                conn.createStatement();

        ResultSet rs =
                st.executeQuery(sql);

        while(rs.next()){

            model.addRow(new Object[]{

                rs.getInt("id_user"),
                rs.getString("nama"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("no_hp"),
                rs.getString("role"),
                rs.getString("id_tempat_kerja")

            });

        }

        tabelUser.setModel(model);

    }
    catch(Exception e){

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

    }

}
    
   private void simpanData() {

    try {

        Connection conn = koneksi.getConnection();

        String sql = "INSERT INTO users "
                + "(nama,email,password,no_hp,role,id_tempat_kerja) "
                + "VALUES(?,?,?,?,?,?)";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(1,
                txtNama.getText());

        pst.setString(2,
                txtEmail.getText());

        pst.setString(3,
                txtPassword.getText());

        pst.setString(4,
                txtNoHp.getText());

        String role =
                cbRole.getSelectedItem().toString();

        pst.setString(5, role);

        if (role.equals("receptionist")) {

            String tempat =
                    cbTempatKerja
                            .getSelectedItem()
                            .toString();

            int idTempat =
                    Integer.parseInt(
                            tempat.split(" - ")[0]
                    );

            pst.setInt(6, idTempat);

        } else {

            pst.setNull(
                    6,
                    java.sql.Types.INTEGER
            );

        }

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil disimpan"
        );

        tampilData();
        resetForm();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Gagal Simpan Data : "
                + e.getMessage()
        );

    }

}
    
    private void editData() {

    try {

        Connection conn =
                koneksi.getConnection();

        String sql =
                "UPDATE users SET "
                + "nama=?, "
                + "email=?, "
                + "password=?, "
                + "no_hp=?, "
                + "role=?, "
                + "id_tempat_kerja=? "
                + "WHERE id_user=?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(1,
                txtNama.getText());

        pst.setString(2,
                txtEmail.getText());

        pst.setString(3,
                txtPassword.getText());

        pst.setString(4,
                txtNoHp.getText());

        String role =
                cbRole.getSelectedItem().toString();

        pst.setString(5, role);

        if (role.equalsIgnoreCase("receptionist")) {

            String tempat =
                    cbTempatKerja
                            .getSelectedItem()
                            .toString();

            int idTempat =
                    Integer.parseInt(
                            tempat.split(" - ")[0]
                    );

            pst.setInt(6, idTempat);

        } else {

            pst.setNull(
                    6,
                    java.sql.Types.INTEGER
            );

        }

        pst.setString(7,
                txtIdUser.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil diubah"
        );

        tampilData();
        resetForm();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Gagal ubah data : "
                + e.getMessage()
        );

    }

}
    
    private void hapusData(){

    try{

        Connection conn =
                koneksi.getConnection();

        String sql =
                "DELETE FROM users "
                + "WHERE id_user=?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(
                1,
                txtIdUser.getText()
        );

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil dihapus"
        );

        tampilData();
        resetForm();

    }
    catch(Exception e){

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

        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelUser = new javax.swing.JTable();
        cbRole = new javax.swing.JComboBox<>();
        txtNoHp = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        txtIdUser = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        cbTempatKerja = new javax.swing.JComboBox<>();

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

        btnHapus.setText("btnHapus");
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

        tabelUser.setModel(new javax.swing.table.DefaultTableModel(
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
        tabelUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelUserMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelUser);

        cbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "admin", "receptionist", "user" }));
        cbRole.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbRoleActionPerformed(evt);
            }
        });

        jLabel4.setText("no hp");

        jLabel5.setText("password");

        jLabel3.setText("email");

        jLabel2.setText("nama");

        jLabel1.setText("id user");

        cbTempatKerja.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbTempatKerja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTempatKerjaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel1)
                                    .addGap(74, 74, 74)
                                    .addComponent(jLabel2)
                                    .addGap(63, 63, 63)
                                    .addComponent(jLabel3)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel5)
                                    .addGap(9, 9, 9))
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(4, 4, 4)
                                    .addComponent(txtIdUser, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(cbTempatKerja, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(28, 28, 28)
                                            .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGap(28, 28, 28)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel4)
                                .addComponent(txtNoHp, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(btnSimpan)
                                .addGap(18, 18, 18)
                                .addComponent(btnEdit)
                                .addGap(18, 18, 18)
                                .addComponent(btnHapus)
                                .addGap(26, 26, 26)
                                .addComponent(btnReset))))
                    .addComponent(cbRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(91, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(22, 22, 22))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel3)
                                .addComponent(jLabel4)
                                .addComponent(jLabel5)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNoHp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIdUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbTempatKerja, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnEdit)
                    .addComponent(btnHapus)
                    .addComponent(btnReset))
                .addContainerGap())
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

    private void tabelUserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelUserMouseClicked

        int row =
        tabelUser.getSelectedRow();

        txtIdUser.setText(
            tabelUser.getValueAt(
                row,0).toString());

        txtNama.setText(
            tabelUser.getValueAt(
                row,1).toString());

        txtEmail.setText(
            tabelUser.getValueAt(
                row,2).toString());
        txtPassword.setText(
            tabelUser.getValueAt(
                row,3).toString());

        txtNoHp.setText(
            tabelUser.getValueAt(
                row,4).toString());

        cbRole.setSelectedItem(
            tabelUser.getValueAt(
                row,5).toString());
       Object tempatKerja =
        tabelUser.getValueAt(row, 6);

if (tempatKerja != null) {

    cbTempatKerja.setSelectedItem(
            tempatKerja.toString()
    );

}
        
    }//GEN-LAST:event_tabelUserMouseClicked

    private void cbTempatKerjaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTempatKerjaActionPerformed

    }//GEN-LAST:event_cbTempatKerjaActionPerformed

    private void cbRoleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbRoleActionPerformed
       String role =
            cbRole.getSelectedItem().toString();

    if (role.equals("receptionist")) {

        cbTempatKerja.setVisible(true);
     

    } else {

        cbTempatKerja.setVisible(false);
    

    }
    }//GEN-LAST:event_cbRoleActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cbRole;
    private javax.swing.JComboBox<String> cbTempatKerja;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelUser;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtIdUser;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNoHp;
    private javax.swing.JTextField txtPassword;
    // End of variables declaration//GEN-END:variables
}
