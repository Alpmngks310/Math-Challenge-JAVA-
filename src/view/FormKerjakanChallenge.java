/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
public class FormKerjakanChallenge extends javax.swing.JFrame {

    private int idChallenge;
    private String namaChallenge;
    private String kategori;
    private int level;
    private int jumlahSoal;
    private int xpReward;
    private int nomorSoal = 1;
    private int jumlahBenar = 0;
    private int jumlahSalah = 0;

    private int jawabanBenar;
    private Timer timer;
    private int sisaDetik;

    private int angka1;
    private int angka2;

    /**
     * Creates new form FormKerjakanChallenge
     */
    public FormKerjakanChallenge(
            int idChallenge,
            String namaChallenge,
            String kategori,
            int level,
            int jumlahSoal,
            int xpReward) {

        initComponents();

        this.idChallenge = idChallenge;
        this.namaChallenge = namaChallenge;
        this.kategori = kategori;
        this.level = level;
        this.jumlahSoal = jumlahSoal;
        this.xpReward = xpReward;

        setLocationRelativeTo(null);

        loadDataChallenge();
        generateSoal();
        startTimer();
    }

    public FormKerjakanChallenge() {

        initComponents();

        setLocationRelativeTo(null);

    }

    private void loadDataChallenge() {

        System.out.println(
                "Nama Challenge = "
                + namaChallenge);

        lblnamachallenge.setText(
                String.valueOf(namaChallenge));

        lblxp.setText(
                "+" + xpReward + " XP");

        progress.setMaximum(
                jumlahSoal);

        progress.setValue(0);

        lblprogress.setText(
                "0 / " + jumlahSoal);

        lblsoalyangsudahdikerjakan.setText(
                "SOAL 1 / " + jumlahSoal);

    }

    private void generateSoal() {

        String kategoriSoal = kategori;

        java.util.Random r = new java.util.Random();

        int min = 1;
        int max = 10;

        switch (level) {

            case 1:
                min = 1;
                max = 10;
                break;

            case 2:
                min = 10;
                max = 20;
                break;

            case 3:
                min = 20;
                max = 50;
                break;

            case 4:
                min = 50;
                max = 100;
                break;

            case 5:
                min = 100;
                max = 200;
                break;
        }

        angka1 = r.nextInt(max - min + 1) + min;
        angka2 = r.nextInt(max - min + 1) + min;

        // Jika challenge kategori Semua
        if (kategori.equalsIgnoreCase("Semua")) {

            String[] daftarKategori = {
                "Penjumlahan",
                "Pengurangan",
                "Perkalian",
                "Pembagian"
            };

            kategoriSoal = daftarKategori[r.nextInt(daftarKategori.length)];
        }

        if (kategoriSoal.equalsIgnoreCase("Penjumlahan")) {

            jawabanBenar = angka1 + angka2;

            lblsoal.setText(
                    angka1 + " + " + angka2 + " = ?");

        } else if (kategoriSoal.equalsIgnoreCase("Pengurangan")) {

            if (angka1 < angka2) {

                int temp = angka1;
                angka1 = angka2;
                angka2 = temp;
            }

            jawabanBenar = angka1 - angka2;

            lblsoal.setText(
                    angka1 + " - " + angka2 + " = ?");

        } else if (kategoriSoal.equalsIgnoreCase("Perkalian")) {

            jawabanBenar = angka1 * angka2;

            lblsoal.setText(
                    angka1 + " × " + angka2 + " = ?");

        } else if (kategoriSoal.equalsIgnoreCase("Pembagian")) {

            int hasil = angka1;

            int pembagi = angka2;

            angka1 = hasil * pembagi;

            jawabanBenar = hasil;

            lblsoal.setText(
                    angka1 + " ÷ " + pembagi + " = ?");
        }

        generatePilihan();
    }

    private void generatePilihan() {

        java.util.Random r
                = new java.util.Random();

        int a = jawabanBenar;
        int b = jawabanBenar + r.nextInt(10) + 1;
        int c = jawabanBenar - (r.nextInt(10) + 1);
        int d = jawabanBenar + r.nextInt(20) + 11;

        java.util.ArrayList<Integer> opsi
                = new java.util.ArrayList<>();

        opsi.add(a);
        opsi.add(b);
        opsi.add(c);
        opsi.add(d);

        java.util.Collections.shuffle(opsi);

        btna.setText(
                String.valueOf(opsi.get(0)));

        btnb.setText(
                String.valueOf(opsi.get(1)));

        btnc.setText(
                String.valueOf(opsi.get(2)));

        btnd.setText(
                String.valueOf(opsi.get(3)));
    }

    private void cekJawaban(
            javax.swing.JButton tombol) {

        int jawabanUser
                = Integer.parseInt(
                        tombol.getText());

        if (jawabanUser
                == jawabanBenar) {

            jumlahBenar++;

        } else {

            jumlahSalah++;

        }

        nomorSoal++;

        progress.setValue(
                nomorSoal - 1);

        lblprogress.setText(
                (nomorSoal - 1)
                + " / "
                + jumlahSoal);

        if (nomorSoal > jumlahSoal) {

            challengeSelesai();

        } else {

            lblsoalyangsudahdikerjakan
                    .setText(
                            "SOAL "
                            + nomorSoal
                            + " / "
                            + jumlahSoal);

            generateSoal();
        }
    }

    private void challengeSelesai() {

        simpanHasilChallenge();

        tambahXP();

        JOptionPane.showMessageDialog(
                this,
                "Challenge Selesai!\n"
                + "Benar : " + jumlahBenar
                + "\nSalah : " + jumlahSalah
                + "\nXP : +" + xpReward);

        PilihChallenge pc
                = new PilihChallenge();

        pc.setVisible(true);

        dispose();
    }

    private void startTimer() {

        sisaDetik = jumlahSoal * 30;

        timer = new Timer(1000, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                int menit = sisaDetik / 60;
                int detik = sisaDetik % 60;

                lblTimer.setText(
                        String.format(
                                "%02d:%02d",
                                menit,
                                detik));

                sisaDetik--;

                if (sisaDetik < 0) {

                    timer.stop();

                    challengeSelesai();
                }
            }
        });

        timer.start();
    }

    private void simpanHasilChallenge() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            int scoreAwal
                    = jumlahBenar * 10;

            int bonusWaktu
                    = sisaDetik;

            int finalScore
                    = scoreAwal + bonusWaktu;

            String sql
                    = "INSERT INTO hasil_challenge "
                    + "(id_peserta_challenge,"
                    + "total_benar,"
                    + "total_salah,"
                    + "total_xp,"
                    + "score_awal,"
                    + "bonus_waktu,"
                    + "final_score,"
                    + "tanggal_selesai)"
                    + " VALUES(?,?,?,?,?,?,?,NOW())";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(
                    1,
                    getIdPesertaChallenge());

            pst.setInt(2, jumlahBenar);
            pst.setInt(3, jumlahSalah);
            pst.setInt(4, xpReward);
            pst.setInt(5, scoreAwal);
            pst.setInt(6, bonusWaktu);
            pst.setInt(7, finalScore);

            pst.executeUpdate();
            String sqlChallenge
                    = "UPDATE peserta "
                    + "SET total_challenge = total_challenge + 1 "
                    + "WHERE id_peserta=?";

            PreparedStatement pstChallenge
                    = conn.prepareStatement(sqlChallenge);

            pstChallenge.setInt(
                    1,
                    getIdPeserta());

            pstChallenge.executeUpdate();
            String sqlXp
                    = "UPDATE peserta "
                    + "SET xp = xp + ? "
                    + "WHERE id_peserta=?";

            PreparedStatement pstXp
                    = conn.prepareStatement(sqlXp);

            pstXp.setInt(
                    1,
                    xpReward);

            pstXp.setInt(
                    2,
                    getIdPeserta());

            pstXp.executeUpdate();
            String sqlUpdate
                    = "UPDATE peserta_challenge "
                    + "SET status='SELESAI', "
                    + "progress_persen=100 "
                    + "WHERE id_peserta_challenge=?";

            PreparedStatement pstUpdate
                    = conn.prepareStatement(sqlUpdate);

            pstUpdate.setInt(
                    1,
                    getIdPesertaChallenge());

            pstUpdate.executeUpdate();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

    private void tambahXP() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "UPDATE peserta "
                    + "SET xp = xp + ? "
                    + "WHERE id_user=?";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, xpReward);
            pst.setInt(2, getIdPeserta());

            pst.executeUpdate();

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

                return rs.getInt("id_peserta");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }

        return 0;
    }

    private int getIdPesertaChallenge() {

        try {

            Connection conn
                    = Koneksi.getConnection();

            String sql
                    = "SELECT id_peserta_challenge "
                    + "FROM peserta_challenge "
                    + "WHERE id_challenge=? "
                    + "AND id_peserta=?";

            PreparedStatement pst
                    = conn.prepareStatement(sql);

            pst.setInt(1, idChallenge);
            pst.setInt(2, getIdPeserta());

            ResultSet rs
                    = pst.executeQuery();

            if (rs.next()) {

                return rs.getInt(
                        "id_peserta_challenge");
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
        lblnamachallenge = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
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
        lblselamat2 = new javax.swing.JLabel();
        lblxp = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(123, 97, 255));

        lblnamachallenge.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblnamachallenge.setForeground(new java.awt.Color(255, 255, 255));
        lblnamachallenge.setText("NAMA CHALLENGE");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(293, 293, 293)
                        .addComponent(jLabel3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addComponent(lblnamachallenge)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblnamachallenge, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(15, 15, 15))
        );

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

        lblselamat2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblselamat2.setText("XP Reward");

        lblxp.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        lblxp.setText("+250 XP");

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
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(197, 197, 197)
                        .addComponent(lblTimer))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblselamat2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblxp)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblselamat1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblprogress, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(progress, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblselamat2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblxp, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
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
        PilihChallenge pc
                = new PilihChallenge();

        pc.setVisible(true);

        dispose();
    }//GEN-LAST:event_btnkembaliActionPerformed

    private void btnaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaActionPerformed
        // TODO add your handling code here:
        cekJawaban(btna);
    }//GEN-LAST:event_btnaActionPerformed

    private void btnbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbActionPerformed
        // TODO add your handling code here:
        cekJawaban(btnb);
    }//GEN-LAST:event_btnbActionPerformed

    private void btncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncActionPerformed
        // TODO add your handling code here
        cekJawaban(btnc);
    }//GEN-LAST:event_btncActionPerformed

    private void btndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndActionPerformed
        // TODO add your handling code here:
        cekJawaban(btnd);
    }//GEN-LAST:event_btndActionPerformed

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
            java.util.logging.Logger.getLogger(FormKerjakanChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormKerjakanChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormKerjakanChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormKerjakanChallenge.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormKerjakanChallenge().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btna;
    private javax.swing.JButton btnb;
    private javax.swing.JButton btnc;
    private javax.swing.JButton btnd;
    private javax.swing.JButton btnkembali;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblTimer;
    private javax.swing.JLabel lblnamachallenge;
    private javax.swing.JLabel lblprogress;
    private javax.swing.JLabel lblselamat1;
    private javax.swing.JLabel lblselamat2;
    private javax.swing.JLabel lblsoal;
    private javax.swing.JLabel lblsoalyangsudahdikerjakan;
    private javax.swing.JPanel lbltotalsoal2;
    private javax.swing.JPanel lbltotalsoal3;
    private javax.swing.JPanel lbltotalsoal4;
    private javax.swing.JPanel lbltotalsoal5;
    private javax.swing.JPanel lbltotalsoal6;
    private javax.swing.JLabel lblxp;
    private javax.swing.JProgressBar progress;
    // End of variables declaration//GEN-END:variables
}
