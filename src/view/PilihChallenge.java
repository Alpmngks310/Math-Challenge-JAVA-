/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import session.Session;

/**
 *
 * @author ASUS
 */
public class PilihChallenge extends javax.swing.JFrame {

    private int idChallenge1;
    private int idChallenge2;
    private int idChallenge3;

    /**
     * Creates new form PilihChallenge
     */
    public PilihChallenge() {

        initComponents();
        tfnama.setEditable(false);
        tfkategori.setEditable(false);
        tflevel.setEditable(false);
        tfjumlah.setEditable(false);
        tfreward.setEditable(false);
        tfstatus.setEditable(false);

        tfnama1.setEditable(false);
        tfkategori1.setEditable(false);
        tflevel1.setEditable(false);
        tfjumlah1.setEditable(false);
        tfreward1.setEditable(false);
        tfstatus1.setEditable(false);

        setLocationRelativeTo(null);

        loadChallenge();

    }

    private void loadChallenge() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "SELECT * FROM challenge "
                    + "WHERE status='AKTIF' "
                    + "ORDER BY id_challenge DESC "
                    + "LIMIT 3";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            ResultSet rs
                    = pst.executeQuery();

            int index = 0;

            while (rs.next()) {

                index++;

                if (index == 1) {

                    idChallenge1
                            = rs.getInt("id_challenge");

                    tfnama.setText(
                            rs.getString("nama_challenge"));

                    tfkategori.setText(
                            rs.getString("kategori"));

                    tflevel.setText(
                            rs.getString("level_soal"));

                    tfjumlah.setText(
                            rs.getString("jumlah_soal"));

                    tfreward.setText(
                            rs.getString("xp_reward"));

                    if (sudahDikerjakan(
                            idChallenge1)) {

                        tfstatus.setText(
                                "Selesai");

                    } else {

                        tfstatus.setText(
                                "Belum Dikerjakan");
                    }
                } else if (index == 2) {

                    idChallenge2
                            = rs.getInt("id_challenge");

                    tfnama1.setText(
                            rs.getString("nama_challenge"));

                    tfkategori1.setText(
                            rs.getString("kategori"));

                    tflevel1.setText(
                            rs.getString("level_soal"));

                    tfjumlah1.setText(
                            rs.getString("jumlah_soal"));

                    tfreward1.setText(
                            rs.getString("xp_reward"));

                    if (sudahDikerjakan(idChallenge2)) {

                        tfstatus1.setText(
                                "Selesai");

                    } else {

                        tfstatus1.setText(
                                "Belum Dikerjakan");
                    }
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }
    }

    private boolean sudahDikerjakan(int idChallenge) {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "SELECT hc.id_hasil "
                    + "FROM hasil_challenge hc "
                    + "JOIN peserta_challenge pc "
                    + "ON hc.id_peserta_challenge = pc.id_peserta_challenge "
                    + "WHERE pc.id_challenge=? "
                    + "AND pc.id_peserta=?";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, idChallenge);
            pst.setInt(2, getIdPeserta());
            System.out.println(
                    "CEK CHALLENGE = " + idChallenge);

            System.out.println(
                    "ID PESERTA = " + getIdPeserta());
            ResultSet rs
                    = pst.executeQuery();

            boolean hasil = rs.next();

            System.out.println(
                    "SUDAH DIKERJAKAN = " + hasil);

            return hasil;

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

            return false;
        }
    }

    private void simpanPesertaChallenge(
            int idChallenge) {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String cek
                    = "SELECT * "
                    + "FROM peserta_challenge "
                    + "WHERE id_challenge=? "
                    + "AND id_peserta=?";

            PreparedStatement pstCek
                    = conn.prepareStatement(cek);

            pstCek.setInt(1, idChallenge);
            pstCek.setInt(2, getIdPeserta());
            ResultSet rs
                    = pstCek.executeQuery();

            if (!rs.next()) {

                String sql
                        = "INSERT INTO peserta_challenge "
                        + "(id_challenge,"
                        + "id_peserta,"
                        + "status,"
                        + "progress_persen)"
                        + "VALUES(?,?,"
                        + "'SEDANG_BERJALAN',0)";

                PreparedStatement pst
                        = conn.prepareStatement(sql);

                pst.setInt(1, idChallenge);
                pst.setInt(2, getIdPeserta());
                pst.executeUpdate();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private int getIdPeserta() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "SELECT id_peserta "
                    + "FROM peserta "
                    + "WHERE id_user=?";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, Session.idUser);

            ResultSet rs
                    = pst.executeQuery();

            if (rs.next()) {

                return rs.getInt(
                        "id_peserta");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }

        return 0;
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
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lbltotalsoal = new javax.swing.JPanel();
        lblAngkaSoal = new javax.swing.JLabel();
        lblAngkaSoal1 = new javax.swing.JLabel();
        lblAngkaSoal2 = new javax.swing.JLabel();
        lblAngkaSoal3 = new javax.swing.JLabel();
        lblAngkaSoal4 = new javax.swing.JLabel();
        lblAngkaSoal5 = new javax.swing.JLabel();
        tfnama = new javax.swing.JTextField();
        tfkategori = new javax.swing.JTextField();
        tflevel = new javax.swing.JTextField();
        tfjumlah = new javax.swing.JTextField();
        tfreward = new javax.swing.JTextField();
        tfstatus = new javax.swing.JTextField();
        btnkerjakan = new javax.swing.JButton();
        btnlogout = new javax.swing.JButton();
        lbltotalsoal1 = new javax.swing.JPanel();
        lblAngkaSoal6 = new javax.swing.JLabel();
        lblAngkaSoal7 = new javax.swing.JLabel();
        lblAngkaSoal8 = new javax.swing.JLabel();
        lblAngkaSoal9 = new javax.swing.JLabel();
        lblAngkaSoal10 = new javax.swing.JLabel();
        lblAngkaSoal11 = new javax.swing.JLabel();
        tfnama1 = new javax.swing.JTextField();
        tfkategori1 = new javax.swing.JTextField();
        tflevel1 = new javax.swing.JTextField();
        tfjumlah1 = new javax.swing.JTextField();
        tfreward1 = new javax.swing.JTextField();
        tfstatus1 = new javax.swing.JTextField();
        btnkerjakan1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(123, 97, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("CHALLENGE AKTIF");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lbltotalsoal.setBackground(new java.awt.Color(255, 255, 255));
        lbltotalsoal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(123, 97, 255)));

        lblAngkaSoal.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal.setText("Nama Challenge  :");

        lblAngkaSoal1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal1.setText("Kategori               :");

        lblAngkaSoal2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal2.setText("Level                    :");

        lblAngkaSoal3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal3.setText("Jumlah Soal         :");

        lblAngkaSoal4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal4.setText("Reward                :");

        lblAngkaSoal5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal5.setText("Status                  :");

        tfkategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfkategoriActionPerformed(evt);
            }
        });

        tfstatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfstatusActionPerformed(evt);
            }
        });

        btnkerjakan.setText("KERJAKAN");
        btnkerjakan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnkerjakanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout lbltotalsoalLayout = new javax.swing.GroupLayout(lbltotalsoal);
        lbltotalsoal.setLayout(lbltotalsoalLayout);
        lbltotalsoalLayout.setHorizontalGroup(
            lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lbltotalsoalLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                                .addComponent(lblAngkaSoal)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfnama, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                                .addComponent(lblAngkaSoal1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfkategori, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                                .addComponent(lblAngkaSoal2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tflevel, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                                .addComponent(lblAngkaSoal3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfjumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                                .addComponent(lblAngkaSoal5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                                .addComponent(lblAngkaSoal4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfreward, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(lbltotalsoalLayout.createSequentialGroup()
                        .addGap(150, 150, 150)
                        .addComponent(btnkerjakan)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        lbltotalsoalLayout.setVerticalGroup(
            lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal)
                    .addComponent(tfnama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal1)
                    .addComponent(tfkategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal2)
                    .addComponent(tflevel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal3)
                    .addComponent(tfjumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal4)
                    .addComponent(tfreward, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal5)
                    .addComponent(tfstatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(btnkerjakan)
                .addContainerGap())
        );

        btnlogout.setBackground(new java.awt.Color(123, 97, 255));
        btnlogout.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        btnlogout.setForeground(new java.awt.Color(255, 255, 255));
        btnlogout.setText("KEMBALI");
        btnlogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlogoutActionPerformed(evt);
            }
        });

        lbltotalsoal1.setBackground(new java.awt.Color(255, 255, 255));
        lbltotalsoal1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(123, 97, 255)));

        lblAngkaSoal6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal6.setText("Nama Challenge  :");

        lblAngkaSoal7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal7.setText("Kategori               :");

        lblAngkaSoal8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal8.setText("Level                    :");

        lblAngkaSoal9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal9.setText("Jumlah Soal         :");

        lblAngkaSoal10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal10.setText("Reward                :");

        lblAngkaSoal11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal11.setText("Status                  :");

        tfkategori1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfkategori1ActionPerformed(evt);
            }
        });

        tfstatus1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfstatus1ActionPerformed(evt);
            }
        });

        btnkerjakan1.setText("KERJAKAN");
        btnkerjakan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnkerjakan1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout lbltotalsoal1Layout = new javax.swing.GroupLayout(lbltotalsoal1);
        lbltotalsoal1.setLayout(lbltotalsoal1Layout);
        lbltotalsoal1Layout.setHorizontalGroup(
            lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                                .addComponent(lblAngkaSoal6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfnama1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                                .addComponent(lblAngkaSoal7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfkategori1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                                .addComponent(lblAngkaSoal8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tflevel1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                                .addComponent(lblAngkaSoal9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfjumlah1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                                .addComponent(lblAngkaSoal11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfstatus1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                                .addComponent(lblAngkaSoal10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfreward1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                        .addGap(150, 150, 150)
                        .addComponent(btnkerjakan1)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        lbltotalsoal1Layout.setVerticalGroup(
            lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lbltotalsoal1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal6)
                    .addComponent(tfnama1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal7)
                    .addComponent(tfkategori1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal8)
                    .addComponent(tflevel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal9)
                    .addComponent(tfjumlah1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal10)
                    .addComponent(tfreward1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(lbltotalsoal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAngkaSoal11)
                    .addComponent(tfstatus1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(btnkerjakan1)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnlogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lbltotalsoal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lbltotalsoal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(lbltotalsoal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbltotalsoal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(btnlogout)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnlogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogoutActionPerformed
        // TODO add your handling code here:
        DashboardPeserta dash
                = new DashboardPeserta();

        dash.setVisible(true);

        dispose();
    }//GEN-LAST:event_btnlogoutActionPerformed

    private void tfkategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfkategoriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfkategoriActionPerformed

    private void tfstatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfstatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfstatusActionPerformed

    private void tfkategori1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfkategori1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfkategori1ActionPerformed

    private void tfstatus1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfstatus1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfstatus1ActionPerformed

    private void btnkerjakanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnkerjakanActionPerformed
        // TODO add your handling code here:
        if (sudahDikerjakan(
                idChallenge1)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Challenge sudah pernah dikerjakan!");

            return;
        }
        simpanPesertaChallenge(idChallenge1);
        FormKerjakanChallenge fk
                = new FormKerjakanChallenge(
                        idChallenge1,
                        tfnama.getText(),
                        tfkategori.getText(),
                        Integer.parseInt(
                                tflevel.getText()),
                        Integer.parseInt(
                                tfjumlah.getText()),
                        Integer.parseInt(
                                tfreward.getText()));

        fk.setVisible(true);

        dispose();
    }//GEN-LAST:event_btnkerjakanActionPerformed

    private void btnkerjakan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnkerjakan1ActionPerformed
        // TODO add your handling code here:

        if (sudahDikerjakan(idChallenge2)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Challenge sudah pernah dikerjakan!");

            return;
        }

        simpanPesertaChallenge(idChallenge2);

        System.out.println("ID = " + idChallenge2);
        System.out.println("Nama = " + tfnama1.getText());
        System.out.println("Kategori = " + tfkategori1.getText());
        System.out.println("Level = " + tflevel1.getText());
        System.out.println("Jumlah = " + tfjumlah1.getText());
        System.out.println("XP = " + tfreward1.getText());

        FormKerjakanChallenge fk
                = new FormKerjakanChallenge(
                        idChallenge2,
                        tfnama1.getText(),
                        tfkategori1.getText(),
                        Integer.parseInt(tflevel1.getText()),
                        Integer.parseInt(tfjumlah1.getText()),
                        Integer.parseInt(tfreward1.getText()));

        fk.setVisible(true);

        dispose();
    }//GEN-LAST:event_btnkerjakan1ActionPerformed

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
            java.util.logging.Logger.getLogger(PilihChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PilihChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PilihChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PilihChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PilihChallenge().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnkerjakan;
    private javax.swing.JButton btnkerjakan1;
    private javax.swing.JButton btnlogout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblAngkaSoal;
    private javax.swing.JLabel lblAngkaSoal1;
    private javax.swing.JLabel lblAngkaSoal10;
    private javax.swing.JLabel lblAngkaSoal11;
    private javax.swing.JLabel lblAngkaSoal2;
    private javax.swing.JLabel lblAngkaSoal3;
    private javax.swing.JLabel lblAngkaSoal4;
    private javax.swing.JLabel lblAngkaSoal5;
    private javax.swing.JLabel lblAngkaSoal6;
    private javax.swing.JLabel lblAngkaSoal7;
    private javax.swing.JLabel lblAngkaSoal8;
    private javax.swing.JLabel lblAngkaSoal9;
    private javax.swing.JPanel lbltotalsoal;
    private javax.swing.JPanel lbltotalsoal1;
    private javax.swing.JTextField tfjumlah;
    private javax.swing.JTextField tfjumlah1;
    private javax.swing.JTextField tfkategori;
    private javax.swing.JTextField tfkategori1;
    private javax.swing.JTextField tflevel;
    private javax.swing.JTextField tflevel1;
    private javax.swing.JTextField tfnama;
    private javax.swing.JTextField tfnama1;
    private javax.swing.JTextField tfreward;
    private javax.swing.JTextField tfreward1;
    private javax.swing.JTextField tfstatus;
    private javax.swing.JTextField tfstatus1;
    // End of variables declaration//GEN-END:variables
}
