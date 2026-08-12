/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import config.Koneksi;
import java.awt.Color;
import session.Session;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author ASUS
 */
public class FormLatihanKategori extends javax.swing.JFrame {

    public static int idUser;
    public static int idPeserta;
    public static String nama;
    public static String role;

    /**
     * Creates new form FormLatihanKategori
     */
    public FormLatihanKategori() {
        initComponents();

        setLocationRelativeTo(null);

        resetProgressHarian();

        tfxphariini.setEditable(false);
        tflecelsaatini.setEditable(false);

        progress.setStringPainted(true);

        loadData();
        
        
    }

    private void loadData() {

        loadProfile();
        loadProgress();

    }

    private void loadProfile() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "SELECT xp, level_game "
                    + "FROM peserta "
                    + "WHERE id_user=?";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, Session.idPeserta);
            ResultSet rs
                    = pst.executeQuery();

            if (rs.next()) {

                tfxphariini.setText(
                        rs.getString("xp"));

                tflecelsaatini.setText(
                        rs.getString("level_game"));

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

    private void loadProgress() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            int totalBenar = 0;

            String sql
                    = "SELECT kategori, "
                    + "jumlah_benar "
                    + "FROM progress_kategori "
                    + "WHERE id_peserta=?";

            PreparedStatement pst
                    = conn.prepareStatement(sql);
            pst.setInt(
                    1,
                    Session.idPeserta);

            ResultSet rs
                    = pst.executeQuery();

            while (rs.next()) {

                String kategori
                        = rs.getString("kategori");

                int benar
                        = rs.getInt("jumlah_benar");

                totalBenar += benar;

                if (kategori.equals("Penjumlahan")) {
                    lblAngkaSoal.setText(benar + " / 10");

                    if (benar >= 10) {
                        lbltotalsoal.setBackground(new Color(144, 238, 144));
                    }

                } else if (kategori.equals("Pengurangan")) {
                    lblAngkaSoal1.setText(benar + " / 10");

                    if (benar >= 10) {
                        jPanel5.setBackground(new Color(144, 238, 144));
                    }

                } else if (kategori.equals("Perkalian")) {
                    lblAngkaSoal4.setText(benar + " / 10");

                    if (benar >= 10) {
                        panelkali.setBackground(new Color(144, 238, 144));
                    }

                } else if (kategori.equals("Pembagian")) {
                    lblAngkaSoal5.setText(benar + " / 10");

                    if (benar >= 10) {
                        jPanel7.setBackground(new Color(144, 238, 144));
                    }
                }

            }

            progress.setMaximum(40);

            progress.setValue(totalBenar);

            lblprogresssoal.setText(
                    totalBenar + " / 40 Soal");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

    private boolean sudahSelesai(String kategori) {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "SELECT * "
                    + "FROM progress_kategori "
                    + "WHERE id_peserta=? "
                    + "AND kategori=? "
                    + "AND status='SELESAI'";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, Session.idPeserta);
            pst.setString(2, kategori);

            ResultSet rs
                    = pst.executeQuery();

            return rs.next();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

            return false;
        }
    }

    private void resetProgressHarian() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "DELETE FROM progress_kategori "
                    + "WHERE tanggal < CURDATE()";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.executeUpdate();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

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
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        tfxphariini = new javax.swing.JTextField();
        tflecelsaatini = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblprogress = new javax.swing.JLabel();
        lbltotalsoal = new javax.swing.JPanel();
        lbljumlahsoal = new javax.swing.JLabel();
        lblAngkaSoal = new javax.swing.JLabel();
        mulaijumlah = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        lbltotalc = new javax.swing.JLabel();
        lblAngkaSoal1 = new javax.swing.JLabel();
        mulaikurang = new javax.swing.JButton();
        btnkembali = new javax.swing.JButton();
        progress = new javax.swing.JProgressBar();
        lblprogresssoal = new javax.swing.JLabel();
        lblselamat3 = new javax.swing.JLabel();
        lbltotalsoal2 = new javax.swing.JPanel();
        panelkali = new javax.swing.JPanel();
        lbljumlahsoal2 = new javax.swing.JLabel();
        lblAngkaSoal4 = new javax.swing.JLabel();
        mulaikali = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        lbltotalc2 = new javax.swing.JLabel();
        lblAngkaSoal5 = new javax.swing.JLabel();
        mulaibagi = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(123, 97, 255));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("XP Hari Ini           :");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Level Saat Ini       :");

        tfxphariini.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfxphariiniActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tfxphariini, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tflecelsaatini, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(tfxphariini, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tflecelsaatini, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(123, 97, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("LATIHAN HARIAN");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(122, 122, 122)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        lblprogress.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblprogress.setText("Progress Hari Ini");

        lbltotalsoal.setBackground(new java.awt.Color(255, 255, 255));
        lbltotalsoal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(123, 97, 255)));

        lbljumlahsoal.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lbljumlahsoal.setText("PENJUMLAHAN");

        lblAngkaSoal.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal.setText("0 / 0");

        mulaijumlah.setText("MULAI");
        mulaijumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mulaijumlahActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout lbltotalsoalLayout = new javax.swing.GroupLayout(lbltotalsoal);
        lbltotalsoal.setLayout(lbltotalsoalLayout);
        lbltotalsoalLayout.setHorizontalGroup(
            lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lbltotalsoalLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbljumlahsoal, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lbltotalsoalLayout.createSequentialGroup()
                        .addComponent(lblAngkaSoal)
                        .addGap(44, 44, 44))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lbltotalsoalLayout.createSequentialGroup()
                        .addComponent(mulaijumlah)
                        .addGap(21, 21, 21)))
                .addGap(36, 36, 36))
        );
        lbltotalsoalLayout.setVerticalGroup(
            lbltotalsoalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lbltotalsoalLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(lbljumlahsoal, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAngkaSoal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mulaijumlah)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(123, 97, 255)));

        lbltotalc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lbltotalc.setText("PENGURANGAN");

        lblAngkaSoal1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal1.setText("0 / 0");

        mulaikurang.setText("MULAI");
        mulaikurang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mulaikurangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(lbltotalc))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(lblAngkaSoal1))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(mulaikurang)))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(lbltotalc, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblAngkaSoal1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mulaikurang)
                .addGap(50, 50, 50))
        );

        btnkembali.setBackground(new java.awt.Color(123, 97, 255));
        btnkembali.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        btnkembali.setForeground(new java.awt.Color(255, 255, 255));
        btnkembali.setText("Kembali");
        btnkembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnkembaliActionPerformed(evt);
            }
        });

        lblprogresssoal.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblprogresssoal.setText("10 / 40 Soal");

        lblselamat3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblselamat3.setText("Kategori yang harus diselesaikan: ");

        lbltotalsoal2.setBackground(new java.awt.Color(123, 97, 255));
        lbltotalsoal2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 255)));

        javax.swing.GroupLayout lbltotalsoal2Layout = new javax.swing.GroupLayout(lbltotalsoal2);
        lbltotalsoal2.setLayout(lbltotalsoal2Layout);
        lbltotalsoal2Layout.setHorizontalGroup(
            lbltotalsoal2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        lbltotalsoal2Layout.setVerticalGroup(
            lbltotalsoal2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );

        panelkali.setBackground(new java.awt.Color(255, 255, 255));
        panelkali.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(123, 97, 255)));

        lbljumlahsoal2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lbljumlahsoal2.setText("PERKALIAN");

        lblAngkaSoal4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal4.setText("0 / 0");

        mulaikali.setText("MULAI");
        mulaikali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mulaikaliActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelkaliLayout = new javax.swing.GroupLayout(panelkali);
        panelkali.setLayout(panelkaliLayout);
        panelkaliLayout.setHorizontalGroup(
            panelkaliLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelkaliLayout.createSequentialGroup()
                .addContainerGap(67, Short.MAX_VALUE)
                .addGroup(panelkaliLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(mulaikali)
                    .addGroup(panelkaliLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelkaliLayout.createSequentialGroup()
                            .addComponent(lblAngkaSoal4)
                            .addGap(74, 74, 74))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelkaliLayout.createSequentialGroup()
                            .addComponent(lbljumlahsoal2)
                            .addGap(50, 50, 50)))))
        );
        panelkaliLayout.setVerticalGroup(
            panelkaliLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelkaliLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(lbljumlahsoal2, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAngkaSoal4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mulaikali)
                .addContainerGap())
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(123, 97, 255)));

        lbltotalc2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lbltotalc2.setText("PEMBAGIAN");

        lblAngkaSoal5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAngkaSoal5.setText("0 / 0");

        mulaibagi.setText("MULAI");
        mulaibagi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mulaibagiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(mulaibagi))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbltotalc2)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addComponent(lblAngkaSoal5)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbltotalc2, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAngkaSoal5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(mulaibagi)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnkembali, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbltotalsoal2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbltotalsoal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panelkali, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(progress, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblprogresssoal))
                            .addComponent(lblprogress)
                            .addComponent(lblselamat3))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(lblprogress)
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(progress, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblprogresssoal))
                .addGap(18, 18, 18)
                .addComponent(lbltotalsoal2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(lblselamat3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(lbltotalsoal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelkali, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnkembali)
                .addGap(26, 26, 26))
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

    private void btnkembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnkembaliActionPerformed
        DashboardPeserta dash
                = new DashboardPeserta();

        dash.setVisible(true);

        dispose();
    }//GEN-LAST:event_btnkembaliActionPerformed

    private void tfxphariiniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfxphariiniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfxphariiniActionPerformed

    private void mulaijumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mulaijumlahActionPerformed
        // TODO add your handling code here:
        if (sudahSelesai("Penjumlahan")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Latihan Penjumlahan sudah selesai");

            return;
        }

        Penjumlahan p
                = new Penjumlahan();

        p.setVisible(true);

        dispose();
    }//GEN-LAST:event_mulaijumlahActionPerformed

    private void mulaikurangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mulaikurangActionPerformed
        // TODO add your handling code here:
        if (sudahSelesai("Pengurangan")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Latihan Pengurangan sudah selesai");

            return;
        }

        Pengurangan p
                = new Pengurangan();

        p.setVisible(true);

        dispose();
    }//GEN-LAST:event_mulaikurangActionPerformed

    private void mulaikaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mulaikaliActionPerformed
        // TODO add your handling code here:
        if (sudahSelesai("Perkalian")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Latihan Perkalian sudah selesai");

            return;
        }

        Perkalian p
                = new Perkalian();

        p.setVisible(true);

        dispose();
    }//GEN-LAST:event_mulaikaliActionPerformed

    private void mulaibagiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mulaibagiActionPerformed
        // TODO add your handling code here:
        if (sudahSelesai("Pembagian")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Latihan Pembagian sudah selesai");

            return;
        }

        Pembagian p
                = new Pembagian();

        p.setVisible(true);

        dispose();
    }//GEN-LAST:event_mulaibagiActionPerformed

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
            java.util.logging.Logger.getLogger(FormLatihanKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormLatihanKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormLatihanKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormLatihanKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormLatihanKategori().setVisible(true);
            }
        });
    }

    private boolean sudahSelesaiHariIni(String kategori) {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "SELECT * "
                    + "FROM progress_kategori "
                    + "WHERE id_peserta=? "
                    + "AND kategori=? "
                    + "AND tanggal=CURDATE()";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, Session.idPeserta);
            pst.setString(2, kategori);

            ResultSet rs
                    = pst.executeQuery();

            return rs.next();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

            return false;
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnkembali;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JLabel lblAngkaSoal;
    private javax.swing.JLabel lblAngkaSoal1;
    private javax.swing.JLabel lblAngkaSoal4;
    private javax.swing.JLabel lblAngkaSoal5;
    private javax.swing.JLabel lbljumlahsoal;
    private javax.swing.JLabel lbljumlahsoal2;
    private javax.swing.JLabel lblprogress;
    private javax.swing.JLabel lblprogresssoal;
    private javax.swing.JLabel lblselamat3;
    private javax.swing.JLabel lbltotalc;
    private javax.swing.JLabel lbltotalc2;
    private javax.swing.JPanel lbltotalsoal;
    private javax.swing.JPanel lbltotalsoal2;
    private javax.swing.JButton mulaibagi;
    private javax.swing.JButton mulaijumlah;
    private javax.swing.JButton mulaikali;
    private javax.swing.JButton mulaikurang;
    private javax.swing.JPanel panelkali;
    private javax.swing.JProgressBar progress;
    private javax.swing.JTextField tflecelsaatini;
    private javax.swing.JTextField tfxphariini;
    // End of variables declaration//GEN-END:variables
}
