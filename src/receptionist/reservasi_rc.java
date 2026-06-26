/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package receptionist;
import com.formdev.flatlaf.FlatClientProperties;
import config.Session;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author yogif
 */
public class reservasi_rc extends javax.swing.JPanel {
 private TableRowSorter<DefaultTableModel> sorter;
    /**
     * Creates new form reservasi_rc
     */
    public reservasi_rc() {
        initComponents();
        tampilData();
         cbStatus.removeAllItems();
         cbStatus.addItem("pending");
    cbStatus.addItem("checkin");
    cbStatus.addItem("checkout");
    cbStatus.addItem("cancel");
    
    
    DefaultTableModel model =
        (DefaultTableModel) tabelReservasi.getModel();

    sorter = new TableRowSorter<>(model);
    tabelReservasi.setRowSorter(sorter);
    
       txtIdReservasi.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
        Font fontTable = new Font("Segoe UI", Font.PLAIN, 13);
        
        tabelReservasi.setFont(fontTable);
tabelReservasi.setRowHeight(50);
tabelReservasi.setShowGrid(false);
tabelReservasi.setIntercellSpacing(new Dimension(0, 0));
tabelReservasi.setSelectionBackground(
    new Color(230, 240, 255)
);
tabelReservasi.setSelectionForeground(Color.BLACK);

tabelReservasi.getTableHeader().setFont(
    new Font("Segoe UI", Font.PLAIN, 14)
);
    txtNamaUser.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    txtNamaTempat.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    dcCheckIn.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    dcCheckOut.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    cbStatus.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    txtTotalBayar.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    txtCari.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:30"
);
    btnUpdate.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);

    }
    
    private void editData() {

    try {

        Connection conn =
                koneksi.getConnection();

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "yyyy-MM-dd"
                );

        String sql =
                "UPDATE reservasi SET "
                + "tanggal_checkin=?, "
                + "tanggal_checkout=?, "
                + "total_bayar=?, "
                + "status_reservasi=? "
                + "WHERE id_reservasi=?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(
                1,
                sdf.format(
                        dcCheckIn.getDate()
                )
        );

        pst.setString(
                2,
                sdf.format(
                        dcCheckOut.getDate()
                )
        );

        pst.setString(
                3,
                txtTotalBayar.getText()
        );

        pst.setString(
                4,
                cbStatus
                        .getSelectedItem()
                        .toString()
        );

        pst.setString(
                5,
                txtIdReservasi.getText()
        );

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil diubah"
        );

        tampilData();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Data gagal diubah : "
                + e.getMessage()
        );

    }

}
    
    private void cariData() {
    
    String keyword = txtCari.getText();

    if (keyword.trim().length() == 0) {
        sorter.setRowFilter(null);
    } else {
        sorter.setRowFilter(
            RowFilter.regexFilter("(?i)" + keyword)
        );
    }
}
    
    private void tampilData() {

    DefaultTableModel model =
            new DefaultTableModel();

    model.addColumn("ID Reservasi");
    model.addColumn("Nama User");
    model.addColumn("Nama Tempat");
    model.addColumn("Check In");
    model.addColumn("Check Out");
    model.addColumn("Total Bayar");
    model.addColumn("Status");

    try {

        Connection conn =
                koneksi.getConnection();

        String sql =
                "SELECT "
                + "r.*, "
                + "u.nama, "
                + "t.nama_tempat "
                + "FROM reservasi r "
                + "JOIN users u "
                + "ON r.id_user=u.id_user "
                + "JOIN tempat t "
                + "ON r.id_tempat=t.id_tempat "
                + "WHERE r.id_tempat=?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setInt(
                1,
                Session.idTempatKerja
        );

        ResultSet rs =
                pst.executeQuery();

        while (rs.next()) {

            model.addRow(
                    new Object[]{

                        rs.getString("id_reservasi"),
                        rs.getString("nama"),
                        rs.getString("nama_tempat"),
                        rs.getString("tanggal_checkin"),
                        rs.getString("tanggal_checkout"),
                        rs.getString("total_bayar"),
                        rs.getString("status_reservasi")

                    }
            );

        }

        tabelReservasi.setModel(model);

    } catch (Exception e) {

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

        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelReservasi = new javax.swing.JTable();
        txtCari = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        txtIdReservasi = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtNamaUser = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtNamaTempat = new javax.swing.JTextField();
        dcCheckOut = new com.toedter.calendar.JDateChooser();
        dcCheckIn = new com.toedter.calendar.JDateChooser();
        jPanel5 = new javax.swing.JPanel();
        btnUpdate = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtTotalBayar = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        cbStatus = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(238, 242, 247));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        tabelReservasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Tipe", "Kapasitas", "Harga", "Kapasitas", "Status", "Harga"
            }
        ));
        tabelReservasi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelReservasiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelReservasi);

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });
        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCariKeyReleased(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("Daftar Tamu");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 815, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(193, 193, 193)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(227, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Id Reservasi");

        txtNamaUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaUserActionPerformed(evt);
            }
        });

        jLabel2.setText("Nama User");

        jLabel3.setText("Nama Tempat");

        jLabel4.setText("Checkin");

        jLabel5.setText("Checkout");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("Receptionist Reservasi");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(txtIdReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNamaUser, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNamaTempat, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel3)))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(74, 74, 74)
                                .addComponent(jLabel4))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(48, 48, 48)
                                .addComponent(dcCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(60, 60, 60)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(jLabel5))
                            .addComponent(dcCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(319, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addGap(10, 10, 10)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNamaUser, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIdReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtNamaTempat, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                            .addComponent(dcCheckIn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(dcCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(180, 180, 180))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, 165, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(180, Short.MAX_VALUE))
        );

        jLabel8.setText("Status");

        jLabel13.setText("Total  Bayar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(797, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(39, 39, 39))
                            .addComponent(cbStatus, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(49, 49, 49)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addGap(18, 18, 18))
                            .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(48, 48, 48))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(314, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(21, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tabelReservasiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelReservasiMouseClicked

        int baris =
            tabelReservasi.getSelectedRow();

    txtIdReservasi.setText(
            tabelReservasi.getValueAt(
                    baris,
                    0
            ).toString()
    );

    txtNamaUser.setText(
            tabelReservasi.getValueAt(
                    baris,
                    1
            ).toString()
    );

    txtNamaTempat.setText(
            tabelReservasi.getValueAt(
                    baris,
                    2
            ).toString()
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

    try {

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "yyyy-MM-dd"
                );

        dcCheckIn.setDate(
                sdf.parse(
                        tabelReservasi.getValueAt(
                                baris,
                                3
                        ).toString()
                )
        );

        dcCheckOut.setDate(
                sdf.parse(
                        tabelReservasi.getValueAt(
                                baris,
                                4
                        ).toString()
                )
        );

    } catch (Exception e) {

        e.printStackTrace();

    }
    }//GEN-LAST:event_tabelReservasiMouseClicked

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
     
    }//GEN-LAST:event_txtCariActionPerformed

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyReleased
     cariData();
    }//GEN-LAST:event_txtCariKeyReleased

    private void txtNamaUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaUserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaUserActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed

    try {

        Connection conn =
                koneksi.getConnection();

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "yyyy-MM-dd"
                );

        String sql =
                "UPDATE reservasi SET "
                + "tanggal_checkin=?, "
                + "tanggal_checkout=?, "
                + "total_bayar=?, "
                + "status_reservasi=? "
                + "WHERE id_reservasi=?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(
                1,
                sdf.format(
                        dcCheckIn.getDate()
                )
        );

        pst.setString(
                2,
                sdf.format(
                        dcCheckOut.getDate()
                )
        );

        pst.setDouble(
                3,
                Double.parseDouble(
                        txtTotalBayar.getText()
                )
        );

        String status =
                cbStatus
                .getSelectedItem()
                .toString()
                .trim()
                .toLowerCase();

        System.out.println(
                "STATUS = [" + status + "]"
        );

        pst.setString(
                4,
                status
        );

        pst.setString(
                5,
                txtIdReservasi.getText()
        );

        pst.executeUpdate();

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil diubah"
        );

        tampilData();

    }
    catch(Exception e) {

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

        e.printStackTrace();

    }


    }//GEN-LAST:event_btnUpdateActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cbStatus;
    private com.toedter.calendar.JDateChooser dcCheckIn;
    private com.toedter.calendar.JDateChooser dcCheckOut;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelReservasi;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIdReservasi;
    private javax.swing.JTextField txtNamaTempat;
    private javax.swing.JTextField txtNamaUser;
    private javax.swing.JTextField txtTotalBayar;
    // End of variables declaration//GEN-END:variables
}
