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
public class panelLaporan extends javax.swing.JPanel {

    /**
     * Creates new form panelLaporan
     */
    public panelLaporan() {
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

        dcTanggalAwal = new com.toedter.calendar.JDateChooser();
        dcTanggalAkhir = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelLaporan = new javax.swing.JTable();
        btnCetak = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        lblTextTempat1 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        lblTextTempat2 = new javax.swing.JLabel();
        lblJumlahTempat3 = new javax.swing.JLabel();
        lblJumlahTempat = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        lblTextTempat3 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        lblTextTempat4 = new javax.swing.JLabel();
        lblJumlahTempat4 = new javax.swing.JLabel();
        lblJumlahUser = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        lblTextTempat5 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        lblTextTempat6 = new javax.swing.JLabel();
        lblJumlahTempat5 = new javax.swing.JLabel();
        lblJumlahReservasi = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        lblTextTempat7 = new javax.swing.JLabel();
        lblJumlahPendapatan = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        lblTextTempat8 = new javax.swing.JLabel();
        lblJumlahTempat7 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(244, 244, 244));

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

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel6.setBackground(new java.awt.Color(51, 204, 255));
        jPanel6.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat2.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahTempat3.setFont(new java.awt.Font("Segoe UI Historic", 1, 12)); // NOI18N
        lblJumlahTempat3.setText("Jumlah tempat");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(lblJumlahTempat3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTextTempat2)
                .addContainerGap(80, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahTempat3)
                    .addComponent(lblTextTempat2))
                .addGap(89, 89, 89))
        );

        lblJumlahTempat.setText("1");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTextTempat1))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(lblJumlahTempat, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTextTempat1)
                .addGap(105, 105, 105))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblJumlahTempat)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat3.setBackground(new java.awt.Color(255, 255, 255));

        jPanel8.setBackground(new java.awt.Color(51, 204, 255));
        jPanel8.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat4.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahTempat4.setFont(new java.awt.Font("Segoe UI Historic", 1, 12)); // NOI18N
        lblJumlahTempat4.setText("Text User");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addComponent(lblJumlahTempat4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTextTempat4)
                .addContainerGap(86, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahTempat4)
                    .addComponent(lblTextTempat4))
                .addGap(89, 89, 89))
        );

        lblJumlahUser.setText("1");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTextTempat3))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(92, 92, 92)
                        .addComponent(lblJumlahUser, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTextTempat3)
                .addGap(105, 105, 105))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblJumlahUser)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat5.setBackground(new java.awt.Color(255, 255, 255));

        jPanel10.setBackground(new java.awt.Color(51, 204, 255));
        jPanel10.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat6.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahTempat5.setFont(new java.awt.Font("Segoe UI Historic", 1, 12)); // NOI18N
        lblJumlahTempat5.setText("Reservasi");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(lblJumlahTempat5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTextTempat6)
                .addContainerGap(64, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahTempat5)
                    .addComponent(lblTextTempat6))
                .addGap(89, 89, 89))
        );

        lblJumlahReservasi.setText("1");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTextTempat5))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addComponent(lblJumlahReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTextTempat5)
                .addGap(105, 105, 105))
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblJumlahReservasi)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat7.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahPendapatan.setText("Jumlah Pendapatan");

        jPanel12.setBackground(new java.awt.Color(51, 204, 255));
        jPanel12.setForeground(new java.awt.Color(0, 0, 102));

        lblTextTempat8.setBackground(new java.awt.Color(255, 255, 255));

        lblJumlahTempat7.setFont(new java.awt.Font("Segoe UI Historic", 1, 12)); // NOI18N
        lblJumlahTempat7.setText("Pendapatan");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(lblJumlahTempat7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTextTempat8)
                .addContainerGap(152, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahTempat7)
                    .addComponent(lblTextTempat8))
                .addGap(89, 89, 89))
        );

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(141, 141, 141)
                        .addComponent(lblTextTempat7))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(lblJumlahPendapatan)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblJumlahPendapatan, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTextTempat7)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 857, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dcTanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dcTanggalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(81, 81, 81))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(dcTanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(dcTanggalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(69, Short.MAX_VALUE))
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
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJumlahPendapatan;
    private javax.swing.JLabel lblJumlahReservasi;
    private javax.swing.JLabel lblJumlahTempat;
    private javax.swing.JLabel lblJumlahTempat3;
    private javax.swing.JLabel lblJumlahTempat4;
    private javax.swing.JLabel lblJumlahTempat5;
    private javax.swing.JLabel lblJumlahTempat7;
    private javax.swing.JLabel lblJumlahUser;
    private javax.swing.JLabel lblTextTempat1;
    private javax.swing.JLabel lblTextTempat2;
    private javax.swing.JLabel lblTextTempat3;
    private javax.swing.JLabel lblTextTempat4;
    private javax.swing.JLabel lblTextTempat5;
    private javax.swing.JLabel lblTextTempat6;
    private javax.swing.JLabel lblTextTempat7;
    private javax.swing.JLabel lblTextTempat8;
    private javax.swing.JTable tabelLaporan;
    // End of variables declaration//GEN-END:variables
}
