/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package form;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.io.File;
import java.io.FileWriter;
import java.awt.Desktop;


/**
 *
 * @author yogif
 */
public class panelLaporanbck extends javax.swing.JPanel {

    /**
     * Creates new form panelLaporan
     */
    public panelLaporanbck() {
        initComponents();
        loadStatistik();
        tampilLaporan();  
        
    }
    
    private void filterLaporan() {
    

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

        SimpleDateFormat sdf =
                new SimpleDateFormat("yyyy-MM-dd");

        String tanggalAwal =
                sdf.format(
                        dcTanggalAwal.getDate()
                );

        String tanggalAkhir =
                sdf.format(
                        dcTanggalAkhir.getDate()
                );

        Connection conn =
                koneksi.getConnection();

        String sql =
                "SELECT "
                + "r.id_reservasi, "
                + "u.nama, "
                + "t.nama_tempat, "
                + "r.tanggal_checkin, "
                + "r.tanggal_checkout, "
                + "r.total_bayar, "
                + "r.status_reservasi "
                + "FROM reservasi r "
                + "JOIN users u "
                + "ON r.id_user = u.id_user "
                + "JOIN tempat t "
                + "ON r.id_tempat = t.id_tempat "
                + "WHERE r.tanggal_checkin "
                + "BETWEEN ? AND ?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setString(1, tanggalAwal);
        pst.setString(2, tanggalAkhir);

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
        System.out.println(tanggalAwal);
        System.out.println(tanggalAkhir);

        tabelLaporan.setModel(model);

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

    }

    
}
    
    
    private void cetakLaporan() {

    try {

        String html =
                "<html>"
                + "<head>"
                + "<title>Laporan Reservasi</title>"
                + "<style>"
                + "body{font-family:Arial;padding:20px;}"
                + "table{width:100%;border-collapse:collapse;}"
                + "th,td{border:1px solid black;padding:8px;text-align:left;}"
                + "th{background:#f2f2f2;}"
                + "button{padding:10px 20px;margin-bottom:20px;}"
                + "</style>"
                + "</head>"
                + "<body>";

        html += "<h2>Laporan Reservasi</h2>";

        html +=
                "<button onclick='window.print()'>Cetak</button>";

        html += "<table>";

        html += "<tr>";

        for (int i = 0;
                i < tabelLaporan.getColumnCount();
                i++) {

            html += "<th>"
                    + tabelLaporan.getColumnName(i)
                    + "</th>";

        }

        html += "</tr>";

        for (int row = 0;
                row < tabelLaporan.getRowCount();
                row++) {

            html += "<tr>";

            for (int col = 0;
                    col < tabelLaporan.getColumnCount();
                    col++) {

                Object value =
                        tabelLaporan.getValueAt(
                                row,
                                col
                        );

                html += "<td>"
                        + (value == null
                        ? ""
                        : value.toString())
                        + "</td>";

            }

            html += "</tr>";

        }

        html += "</table>";

        html += "</body></html>";

        File file =
                new File("laporan.html");

        FileWriter writer =
                new FileWriter(file);

        writer.write(html);

        writer.close();

        Desktop.getDesktop().browse(
                file.toURI()
        );

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

    }

}
    
    private void tampilLaporan() {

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
                + "r.id_reservasi, "
                + "u.nama, "
                + "t.nama_tempat, "
                + "r.tanggal_checkin, "
                + "r.tanggal_checkout, "
                + "r.total_bayar, "
                + "r.status_reservasi "
                + "FROM reservasi r "
                + "JOIN users u "
                + "ON r.id_user = u.id_user "
                + "JOIN tempat t "
                + "ON r.id_tempat = t.id_tempat";

        Statement st =
                conn.createStatement();

        ResultSet rs =
                st.executeQuery(sql);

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

        tabelLaporan.setModel(model);

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Gagal menampilkan laporan : "
                + e.getMessage()
        );

    }

}
    
    private void loadStatistik() {

    try {

        Connection conn =
                koneksi.getConnection();

        Statement st =
                conn.createStatement();

        // Total Tempat
        ResultSet rsTempat =
                st.executeQuery(
                        "SELECT COUNT(*) AS total "
                        + "FROM tempat"
                );

        if (rsTempat.next()) {

            lblJumlahTempat.setText(
                    rsTempat.getString("total")
            );

        }

        // Total User
        ResultSet rsUser =
                st.executeQuery(
                        "SELECT COUNT(*) AS total "
                        + "FROM users "
                        + "WHERE role='user'"
                );

        if (rsUser.next()) {

            lblJumlahUser.setText(
                    rsUser.getString("total")
            );

        }

        // Total Reservasi
        ResultSet rsReservasi =
                st.executeQuery(
                        "SELECT COUNT(*) AS total "
                        + "FROM reservasi"
                );

        if (rsReservasi.next()) {

            lblJumlahReservasi.setText(
                    rsReservasi.getString("total")
            );

        }

        // Total Pendapatan
        ResultSet rsPendapatan =
                st.executeQuery(
                        "SELECT IFNULL(SUM(total_bayar),0) AS total "
                        + "FROM reservasi "
                        + "WHERE status_reservasi='checkout'"
                );

        if (rsPendapatan.next()) {

            lblJumlahPendapatan.setText(
                    "Rp " +
                    String.format(
                            "%,.0f",
                            rsPendapatan.getDouble("total")
                    )
            );

        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Gagal memuat statistik : "
                + e.getMessage()
        );

    }

}
    
    private void cekFilterTanggal() {

    if (dcTanggalAwal.getDate() != null
            && dcTanggalAkhir.getDate() != null) {

        filterLaporan();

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

        jPanel1 = new javax.swing.JPanel();
        lblJumlahTempat = new javax.swing.JLabel();
        lblTextTempat = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblJumlahUser = new javax.swing.JLabel();
        lblTextUser = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblJumlahReservasi = new javax.swing.JLabel();
        lblTextReservasi = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblJumlahPendapatan = new javax.swing.JLabel();
        lblTextPendapatan = new javax.swing.JLabel();
        dcTanggalAwal = new com.toedter.calendar.JDateChooser();
        dcTanggalAkhir = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelLaporan = new javax.swing.JTable();
        btnCetak = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahTempat.setText("Jumlah tempat");

        lblTextTempat.setText("Total Tempat");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahTempat)
                    .addComponent(lblTextTempat))
                .addGap(0, 26, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblJumlahTempat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTextTempat)
                .addGap(30, 30, 30))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahUser.setText("lblJumlahUser");

        lblTextUser.setText("lblTextUser");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblJumlahUser)
                    .addComponent(lblTextUser))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(lblJumlahUser)
                .addGap(18, 18, 18)
                .addComponent(lblTextUser)
                .addGap(33, 33, 33))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahReservasi.setText("lblJumlahReservasi");

        lblTextReservasi.setText("lblTextReservasi");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblJumlahReservasi)
                    .addComponent(lblTextReservasi))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(lblJumlahReservasi)
                .addGap(18, 18, 18)
                .addComponent(lblTextReservasi)
                .addGap(33, 33, 33))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahPendapatan.setText("lblJumlahPendapatan");

        lblTextPendapatan.setText("lblTextPendapatan");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblJumlahPendapatan)
                    .addComponent(lblTextPendapatan))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(lblJumlahPendapatan)
                .addGap(18, 18, 18)
                .addComponent(lblTextPendapatan)
                .addGap(33, 33, 33))
        );

        dcTanggalAwal.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                dcTanggalAwalPropertyChange(evt);
            }
        });

        dcTanggalAkhir.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                dcTanggalAkhirPropertyChange(evt);
            }
        });

        tabelLaporan.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tabelLaporan);

        btnCetak.setText("cetak");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        jButton1.setText("Refresh");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(dcTanggalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dcTanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnCetak)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton1))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 553, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(dcTanggalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(dcTanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnCetak)
                        .addComponent(jButton1)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(95, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
tampilLaporan();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void dcTanggalAkhirPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dcTanggalAkhirPropertyChange
  if ("date".equals(evt.getPropertyName())) {

        cekFilterTanggal();

    }

    }//GEN-LAST:event_dcTanggalAkhirPropertyChange

    private void dcTanggalAwalPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dcTanggalAwalPropertyChange
if ("date".equals(evt.getPropertyName())) {

        cekFilterTanggal();

    }
    }//GEN-LAST:event_dcTanggalAwalPropertyChange

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
     cetakLaporan();
    }//GEN-LAST:event_btnCetakActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private com.toedter.calendar.JDateChooser dcTanggalAkhir;
    private com.toedter.calendar.JDateChooser dcTanggalAwal;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJumlahPendapatan;
    private javax.swing.JLabel lblJumlahReservasi;
    private javax.swing.JLabel lblJumlahTempat;
    private javax.swing.JLabel lblJumlahUser;
    private javax.swing.JLabel lblTextPendapatan;
    private javax.swing.JLabel lblTextReservasi;
    private javax.swing.JLabel lblTextTempat;
    private javax.swing.JLabel lblTextUser;
    private javax.swing.JTable tabelLaporan;
    // End of variables declaration//GEN-END:variables
}
