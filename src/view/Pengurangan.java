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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author ASUS
 */
public class Pengurangan extends javax.swing.JFrame {

    private int nomorSoal = 0;

    private int jumlahBenar = 0;
    private int jumlahSalah = 0;

    private double jawabanBenar;
    private Timer timer;

    private int sisaDetik = 300; // 5 menit
    private int levelPeserta = 1;
    private int idPeserta = 0;

    private ArrayList<String> daftarSoal = new ArrayList<>();
    private ArrayList<Double> daftarJawaban = new ArrayList<>();

    /**
     * Creates new form Penjumlahan
     */
    public Pengurangan() {
        initComponents();

        setLocationRelativeTo(null);

        lblhalo.setText(
                "Halo, " + session.Session.nama
        );

        progress.setMaximum(10);

        loadSoalPertama();

        mulaiTimer();
    }

    private void loadDataPeserta() {

        try {

            Connection conn = Koneksi.getConnection();

            String sql
                    = "SELECT * FROM peserta WHERE id_user=?";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, session.Session.idUser);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                idPeserta = rs.getInt("id_peserta");
                levelPeserta = rs.getInt("level_game");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal load data peserta : "
                    + e.getMessage()
            );
        }
    }

    private void loadSoalPertama() {

        loadDataPeserta();

        try {

            Connection conn = Koneksi.getConnection();

            String sql
                    = "SELECT * FROM soal "
                    + "WHERE kategori='Pengurangan' "
                    + "AND level_soal=? "
                    + "ORDER BY RAND() LIMIT 10";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, levelPeserta);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                daftarSoal.add(
                        rs.getString("pertanyaan")
                );

                daftarJawaban.add(
                        rs.getDouble("jawaban")
                );
            }

            if (daftarSoal.isEmpty()) {

                sql
                        = "SELECT * FROM soal "
                        + "WHERE kategori='Pengurangan' "
                        + "ORDER BY RAND() LIMIT 10";

                pst = conn.prepareStatement(sql);

                rs = pst.executeQuery();

                while (rs.next()) {

                    daftarSoal.add(
                            rs.getString("pertanyaan")
                    );

                    daftarJawaban.add(
                            rs.getDouble("jawaban")
                    );
                }
            }

            tampilSoal();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void tampilSoal() {

        if (nomorSoal >= daftarSoal.size()) {

            selesaiLatihan();
            return;
        }

        lblsoal.setText(
                daftarSoal.get(nomorSoal)
        );

        jawabanBenar
                = daftarJawaban.get(nomorSoal);

        lblsoalyangsudahdikerjakan.setText(
                "SOAL "
                + (nomorSoal + 1)
                + " / "
                + daftarSoal.size()
        );

        progress.setValue(nomorSoal);

        lblprogress.setText(
                nomorSoal
                + " / "
                + daftarSoal.size()
        );

        generatePilihan();
    }

    private void generatePilihan() {

        ArrayList<Integer> pilihan
                = new ArrayList<>();

        int benar = (int) jawabanBenar;

        pilihan.add(benar);

        Random r = new Random();

        while (pilihan.size() < 4) {

            int salah
                    = benar
                    + (r.nextInt(11) - 5);

            if (salah <= 0) {
                continue;
            }

            if (!pilihan.contains(salah)) {
                pilihan.add(salah);
            }
        }

        Collections.shuffle(pilihan);

        btna.setText(
                String.valueOf(pilihan.get(0))
        );

        btnb.setText(
                String.valueOf(pilihan.get(1))
        );

        btnc.setText(
                String.valueOf(pilihan.get(2))
        );

        btnd.setText(
                String.valueOf(pilihan.get(3))
        );
    }

    private void cekJawaban(JButton btn) {

        double jawabanUser
                = Double.parseDouble(
                        btn.getText()
                );

        if (jawabanUser == jawabanBenar) {

            jumlahBenar++;

        } else {

            jumlahSalah++;
        }

        nomorSoal++;

        tampilSoal();
    }

    private void selesaiLatihan() {

        if (timer != null) {
            timer.stop();
        }

        int waktuPakai = 300 - sisaDetik;

        int xpDasar = jumlahBenar * 10;

        int bonus = 0;

        if (waktuPakai <= 60) {
            bonus = 50;
        } else if (waktuPakai <= 120) {
            bonus = 30;
        } else if (waktuPakai <= 180) {
            bonus = 20;
        }

        int totalXP = xpDasar + bonus;

        String waktu
                = String.format("%02d:%02d",
                        waktuPakai / 60,
                        waktuPakai % 60);

        HasilLatihan h
                = new HasilLatihan(
                        "Pengurangan",
                        jumlahBenar,
                        jumlahSalah,
                        waktu,
                        xpDasar,
                        bonus,
                        totalXP,
                        waktuPakai);

        h.setVisible(true);

        dispose();
    }

    private void mulaiTimer() {

        timer = new Timer(1000, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                sisaDetik--;

                int menit = sisaDetik / 60;
                int detik = sisaDetik % 60;

                lblTimer.setText(
                        String.format("%02d:%02d",
                                menit,
                                detik)
                );

                if (sisaDetik <= 0) {

                    timer.stop();

                    selesaiLatihan();
                }
            }
        });

        timer.start();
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
        jLabel3 = new javax.swing.JLabel();
        lblhalo = new javax.swing.JLabel();
        btnkembali = new javax.swing.JButton();
        lblselamat1 = new javax.swing.JLabel();
        progress = new javax.swing.JProgressBar();
        lblprogress = new javax.swing.JLabel();
        lbltotalsoal2 = new javax.swing.JPanel();
        lblsoalyangsudahdikerjakan = new javax.swing.JLabel();
        lbltotalsoal3 = new javax.swing.JPanel();
        lblsoal = new javax.swing.JLabel();
        lbltotalsoal4 = new javax.swing.JPanel();
        btna = new javax.swing.JButton();
        btnb = new javax.swing.JButton();
        btnc = new javax.swing.JButton();
        btnd = new javax.swing.JButton();
        lbltotalsoal5 = new javax.swing.JPanel();
        lbltotalsoal6 = new javax.swing.JPanel();
        lblTimer = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(123, 97, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("PENGURANGAN");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Latihan Harian");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(137, 137, 137)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel3))
                    .addComponent(jLabel1))
                .addContainerGap(134, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblhalo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblhalo.setText("Halo,");

        btnkembali.setBackground(new java.awt.Color(123, 97, 255));
        btnkembali.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        btnkembali.setForeground(new java.awt.Color(255, 255, 255));
        btnkembali.setText("KEMBALI");
        btnkembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnkembaliActionPerformed(evt);
            }
        });

        lblselamat1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblselamat1.setText("Progress");

        lblprogress.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblprogress.setText("0 / 0");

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

        lblsoalyangsudahdikerjakan.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblsoalyangsudahdikerjakan.setText("SOAL 0 / 0");

        lbltotalsoal3.setBackground(new java.awt.Color(123, 97, 255));
        lbltotalsoal3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 255)));

        javax.swing.GroupLayout lbltotalsoal3Layout = new javax.swing.GroupLayout(lbltotalsoal3);
        lbltotalsoal3.setLayout(lbltotalsoal3Layout);
        lbltotalsoal3Layout.setHorizontalGroup(
            lbltotalsoal3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        lbltotalsoal3Layout.setVerticalGroup(
            lbltotalsoal3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );

        lblsoal.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblsoal.setText("0 + 0 =");

        lbltotalsoal4.setBackground(new java.awt.Color(123, 97, 255));
        lbltotalsoal4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 255)));

        javax.swing.GroupLayout lbltotalsoal4Layout = new javax.swing.GroupLayout(lbltotalsoal4);
        lbltotalsoal4.setLayout(lbltotalsoal4Layout);
        lbltotalsoal4Layout.setHorizontalGroup(
            lbltotalsoal4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        lbltotalsoal4Layout.setVerticalGroup(
            lbltotalsoal4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );

        btna.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btna.setText("A");
        btna.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaActionPerformed(evt);
            }
        });

        btnb.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btnb.setText("B");
        btnb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbActionPerformed(evt);
            }
        });

        btnc.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btnc.setText("C");
        btnc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncActionPerformed(evt);
            }
        });

        btnd.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btnd.setText("D");
        btnd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndActionPerformed(evt);
            }
        });

        lbltotalsoal5.setBackground(new java.awt.Color(123, 97, 255));
        lbltotalsoal5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 255)));

        javax.swing.GroupLayout lbltotalsoal5Layout = new javax.swing.GroupLayout(lbltotalsoal5);
        lbltotalsoal5.setLayout(lbltotalsoal5Layout);
        lbltotalsoal5Layout.setHorizontalGroup(
            lbltotalsoal5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        lbltotalsoal5Layout.setVerticalGroup(
            lbltotalsoal5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );

        lbltotalsoal6.setBackground(new java.awt.Color(123, 97, 255));
        lbltotalsoal6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 255)));

        javax.swing.GroupLayout lbltotalsoal6Layout = new javax.swing.GroupLayout(lbltotalsoal6);
        lbltotalsoal6.setLayout(lbltotalsoal6Layout);
        lbltotalsoal6Layout.setHorizontalGroup(
            lbltotalsoal6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        lbltotalsoal6Layout.setVerticalGroup(
            lbltotalsoal6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );

        lblTimer.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblTimer.setText("05:00");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(175, 175, 175)
                                .addComponent(lblsoal))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btna, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnb, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(3, 3, 3)
                                        .addComponent(btnc, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnd, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(58, 58, 58))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(progress, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblprogress))
                            .addComponent(lblhalo)
                            .addComponent(lblselamat1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(156, 156, 156)
                                .addComponent(lblsoalyangsudahdikerjakan)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnkembali, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbltotalsoal5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbltotalsoal4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbltotalsoal3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbltotalsoal2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbltotalsoal6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(197, 197, 197)
                .addComponent(lblTimer)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblhalo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblselamat1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblprogress, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                    .addComponent(progress, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbltotalsoal2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTimer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(lbltotalsoal6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblsoalyangsudahdikerjakan, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbltotalsoal3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblsoal, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbltotalsoal4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btna, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnb, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnd, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnc, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbltotalsoal5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnkembali)
                .addGap(93, 93, 93))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 644, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnkembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnkembaliActionPerformed
        // TODO add your handling code here:
        FormLatihanKategori fk
                = new FormLatihanKategori();

        fk.setVisible(true);

        dispose();
    }//GEN-LAST:event_btnkembaliActionPerformed

    private void btnbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbActionPerformed
        // TODO add your handling code here:
        cekJawaban(btnb);
    }//GEN-LAST:event_btnbActionPerformed

    private void btndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndActionPerformed
        // TODO add your handling code here:
        cekJawaban(btnd);
    }//GEN-LAST:event_btndActionPerformed

    private void btnaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaActionPerformed
        // TODO add your handling code here:
        cekJawaban(btna);

    }//GEN-LAST:event_btnaActionPerformed

    private void btncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncActionPerformed
        // TODO add your handling code here
        cekJawaban(btnc);

    }//GEN-LAST:event_btncActionPerformed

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
            java.util.logging.Logger.getLogger(Pengurangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Pengurangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Pengurangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Pengurangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Pengurangan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btna;
    private javax.swing.JButton btnb;
    private javax.swing.JButton btnc;
    private javax.swing.JButton btnd;
    private javax.swing.JButton btnkembali;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblTimer;
    private javax.swing.JLabel lblhalo;
    private javax.swing.JLabel lblprogress;
    private javax.swing.JLabel lblselamat1;
    private javax.swing.JLabel lblsoal;
    private javax.swing.JLabel lblsoalyangsudahdikerjakan;
    private javax.swing.JPanel lbltotalsoal2;
    private javax.swing.JPanel lbltotalsoal3;
    private javax.swing.JPanel lbltotalsoal4;
    private javax.swing.JPanel lbltotalsoal5;
    private javax.swing.JPanel lbltotalsoal6;
    private javax.swing.JProgressBar progress;
    // End of variables declaration//GEN-END:variables
}
