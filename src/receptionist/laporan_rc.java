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
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.sql.*;
import javax.swing.JOptionPane;
import koneksi.koneksi;

/**
 *
 * @author yogif
 */
public class laporan_rc extends javax.swing.JPanel {
    
    private DefaultTableModel model;

    private SimpleDateFormat sdf =
        new SimpleDateFormat(
                "yyyy-MM-dd"
        );

    /**
     * Creates new form laporan_rc
     */
    public laporan_rc() {
        initComponents();
        tampilData();
        cekFilterTanggal();
        
           dcTanggalAkhir.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:30"
);
    txtTotalPendapatan.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    
    dcTanggalAwal.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
     dcTanggalAwal.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
    jButton1.putClientProperty(
    FlatClientProperties.STYLE,
    "arc:15"
);
      Font fontTable = new Font("Segoe UI", Font.PLAIN, 13);
        
        tabelLaporan.setFont(fontTable);
tabelLaporan.setRowHeight(50);
tabelLaporan.setShowGrid(false);
tabelLaporan.setIntercellSpacing(new Dimension(0, 0));
tabelLaporan.setSelectionBackground(
    new Color(230, 240, 255)
);
tabelLaporan.setSelectionForeground(Color.BLACK);

tabelLaporan.getTableHeader().setFont(
    new Font("Segoe UI", Font.PLAIN, 14)
);
    }
    
    
    private void cekFilterTanggal(){

    if(dcTanggalAwal.getDate()!=null
            && dcTanggalAkhir.getDate()!=null){

        filterLaporan();

    }
}
    
    private void filterLaporan() {

    DefaultTableModel model =
            new DefaultTableModel();

    model.addColumn("ID Reservasi");
    model.addColumn("Nama User");
    model.addColumn("Check In");
    model.addColumn("Check Out");
    model.addColumn("Total Bayar");
    model.addColumn("Status");

    try {

        Connection conn =
                koneksi.getConnection();

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "yyyy-MM-dd"
                );

        String tanggalAwal =
                sdf.format(
                        dcTanggalAwal.getDate()
                );

        String tanggalAkhir =
                sdf.format(
                        dcTanggalAkhir.getDate()
                );

        String sql =
                "SELECT "
                + "r.id_reservasi, "
                + "u.nama, "
                + "r.tanggal_checkin, "
                + "r.tanggal_checkout, "
                + "r.total_bayar, "
                + "r.status_reservasi "
                + "FROM reservasi r "
                + "JOIN users u "
                + "ON r.id_user=u.id_user "
                + "WHERE r.id_tempat=? "
                + "AND r.status_reservasi='checkout' "
                + "AND r.tanggal_checkin "
                + "BETWEEN ? AND ?";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setInt(
                1,
                Session.idTempatKerja
        );

        pst.setString(
                2,
                tanggalAwal
        );

        pst.setString(
                3,
                tanggalAkhir
        );

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            model.addRow(
                    new Object[]{

                        rs.getString("id_reservasi"),
                        rs.getString("nama"),
                        rs.getString("tanggal_checkin"),
                        rs.getString("tanggal_checkout"),
                        rs.getString("total_bayar"),
                        rs.getString("status_reservasi")

                    }
            );

        }

        tabelLaporan.setModel(model);

        hitungPendapatan();

    }
    catch(Exception e){

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

    }

}
    
    private void tampilData() {

    DefaultTableModel model =
            new DefaultTableModel();

    model.addColumn("ID Reservasi");
    model.addColumn("Nama User");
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
                + "r.tanggal_checkin, "
                + "r.tanggal_checkout, "
                + "r.total_bayar, "
                + "r.status_reservasi "
                + "FROM reservasi r "
                + "JOIN users u "
                + "ON r.id_user=u.id_user "
                + "WHERE r.id_tempat=? "
                + "AND r.status_reservasi='checkout'";

        PreparedStatement pst =
                conn.prepareStatement(sql);

        pst.setInt(
                1,
                Session.idTempatKerja
        );

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            model.addRow(
                    new Object[]{

                        rs.getString("id_reservasi"),
                        rs.getString("nama"),
                        rs.getString("tanggal_checkin"),
                        rs.getString("tanggal_checkout"),
                        rs.getString("total_bayar"),
                        rs.getString("status_reservasi")

                    }
            );

        }

        tabelLaporan.setModel(model);

        hitungPendapatan();

    }
    catch(Exception e){

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

    }

}
    
    private void hitungPendapatan() {

    double total = 0;

    for(int i = 0;
            i < tabelLaporan.getRowCount();
            i++){

        total += Double.parseDouble(
                tabelLaporan.getValueAt(
                        i,
                        4
                ).toString()
        );

    }

    txtTotalPendapatan.setText(
            String.valueOf(total)
    );

    }
    



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTanggalAwal = new javax.swing.JLabel();
        lblTanggalAkhir = new javax.swing.JLabel();
        lblTotalPendapatan = new javax.swing.JLabel();
        dcTanggalAwal = new com.toedter.calendar.JDateChooser();
        dcTanggalAkhir = new com.toedter.calendar.JDateChooser();
        txtTotalPendapatan = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelLaporan = new javax.swing.JTable();

        setBackground(new java.awt.Color(238, 242, 247));

        lblTanggalAwal.setText("Tanggal Awal");

        lblTanggalAkhir.setText("Tanggal Akhir");

        lblTotalPendapatan.setText("Pendapatan");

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

        jButton1.setText("cetak");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(99, 99, 99)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 837, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTotalPendapatan, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotalPendapatan))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dcTanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTanggalAkhir))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTanggalAwal)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(dcTanggalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(143, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalPendapatan)
                    .addComponent(lblTanggalAkhir)
                    .addComponent(lblTanggalAwal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dcTanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalPendapatan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dcTanggalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(135, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void dcTanggalAwalPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dcTanggalAwalPropertyChange
cekFilterTanggal();
    }//GEN-LAST:event_dcTanggalAwalPropertyChange

    private void dcTanggalAkhirPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dcTanggalAkhirPropertyChange
cekFilterTanggal();
    }//GEN-LAST:event_dcTanggalAkhirPropertyChange

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser dcTanggalAkhir;
    private com.toedter.calendar.JDateChooser dcTanggalAwal;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTanggalAkhir;
    private javax.swing.JLabel lblTanggalAwal;
    private javax.swing.JLabel lblTotalPendapatan;
    private javax.swing.JTable tabelLaporan;
    private javax.swing.JTextField txtTotalPendapatan;
    // End of variables declaration//GEN-END:variables
}
