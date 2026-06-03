package view;

import helper.Session;
import controller.DashboardController;
import model.User;
import helper.UIHelper;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {

    DashboardController controller = new DashboardController();

    //--------------------------------
    // LABELS & CARDS
    //--------------------------------
    private StatCard lblSiswa;
    private StatCard lblSekolah;
    private StatCard lblMenu;
    private StatCard lblDistribusi;
    private StatCard lblPetugas;
    private StatCard lblPending;
    private StatCard lblSelesai;
    private StatCard lblPenerima;

    //--------------------------------
    // BUTTON MENU
    //--------------------------------
    private JButton btnUser;
    private JButton btnSekolah;
    private JButton btnMenu;
    private JButton btnJadwal;
    private JButton btnDistribusi;
    private JButton btnLaporan;
    private JButton btnLogout;

    //--------------------------------
    // CONSTRUCTOR
    //--------------------------------
    public DashboardView() {
        initComponents();
        cekRole();
        loadDashboard();
    }
    
    //----------------------------------
    // CEK ROLE
    //----------------------------------
    private void cekRole() {
        User user = Session.getUser();
        if (user != null && !user.getRole().equalsIgnoreCase("ADMIN")) {
            btnUser.setEnabled(false);
        }
    }

    //--------------------------------
    // INIT GUI
    //--------------------------------
    private void initComponents() {
        setTitle("Dashboard MBG");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Atur warna latar belakang modern
        getContentPane().setBackground(UIHelper.COLOR_BG_LIGHT);

        //--------------------------------
        // HEADER PANEL
        //--------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "DASHBOARD SISTEM MBG",
                "Program Makan Bergizi Gratis - Layanan Dashboard Utama",
                850,
                null,
                null
        );
        add(headerPanel);

        //--------------------------------
        // STAT CARDS (ROW 1 & ROW 2)
        //--------------------------------
        lblSiswa = new StatCard("Total Siswa");
        lblSekolah = new StatCard("Total Sekolah");
        lblMenu = new StatCard("Total Menu");
        lblDistribusi = new StatCard("Total Distribusi");

        lblPetugas = new StatCard("Total Petugas");
        lblPenerima = new StatCard("Total Penerima");
        lblPending = new StatCard("Distribusi Pending");
        lblSelesai = new StatCard("Distribusi Selesai");

        // Row 1
        lblSiswa.setBounds(60, 100, 160, 70);
        lblSekolah.setBounds(240, 100, 160, 70);
        lblMenu.setBounds(420, 100, 160, 70);
        lblDistribusi.setBounds(600, 100, 160, 70);

        // Row 2
        lblPetugas.setBounds(60, 190, 160, 70);
        lblPenerima.setBounds(240, 190, 160, 70);
        lblPending.setBounds(420, 190, 160, 70);
        lblSelesai.setBounds(600, 190, 160, 70);

        add(lblSiswa);
        add(lblSekolah);
        add(lblMenu);
        add(lblDistribusi);
        add(lblPetugas);
        add(lblPenerima);
        add(lblPending);
        add(lblSelesai);

        //--------------------------------
        // SECTION LABEL
        //--------------------------------
        JLabel lblMenuTitle = new JLabel("MENU KELOLA & UTILITAS");
        lblMenuTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblMenuTitle.setForeground(UIHelper.COLOR_TEXT_MUTED);
        lblMenuTitle.setBounds(60, 290, 300, 20);
        add(lblMenuTitle);

        JSeparator separator = new JSeparator();
        separator.setBounds(60, 315, 700, 5);
        separator.setForeground(UIHelper.COLOR_BORDER);
        add(separator);

        //--------------------------------
        // BUTTON MENU
        //--------------------------------
        btnUser = new JButton("Kelola User");
        btnSekolah = new JButton("Kelola Sekolah");
        btnMenu = new JButton("Kelola Menu");
        btnJadwal = new JButton("Kelola Jadwal");
        btnDistribusi = new JButton("Kelola Distribusi");
        btnLaporan = new JButton("Laporan Laba/Rugi");
        btnLogout = new JButton("Logout");

        // Style Buttons
        UIHelper.styleButton(btnUser, false);
        UIHelper.styleButton(btnSekolah, false);
        UIHelper.styleButton(btnMenu, false);
        UIHelper.styleButton(btnJadwal, false);
        UIHelper.styleButton(btnDistribusi, false);
        UIHelper.styleButton(btnLaporan, false);
        UIHelper.styleButton(btnLogout, true);
        btnLogout.setBackground(new Color(0xEF, 0x44, 0x44)); // Merah untuk Logout

        // Posisi Button Row 1
        btnUser.setBounds(60, 335, 220, 45);
        btnSekolah.setBounds(300, 335, 220, 45);
        btnMenu.setBounds(540, 335, 220, 45);

        // Posisi Button Row 2
        btnJadwal.setBounds(60, 395, 220, 45);
        btnDistribusi.setBounds(300, 395, 220, 45);
        btnLaporan.setBounds(540, 395, 220, 45);

        // Logout
        btnLogout.setBounds(300, 475, 220, 40);

        add(btnUser);
        add(btnSekolah);
        add(btnMenu);
        add(btnJadwal);
        add(btnDistribusi);
        add(btnLaporan);
        add(btnLogout);

        //--------------------------------
        // EVENT BUTTON
        //--------------------------------
        btnLogout.addActionListener(e -> {
            new LoginView();
            dispose();
        });

        btnUser.addActionListener(e -> {
            new UserView();
            dispose();
        });

        btnSekolah.addActionListener(e -> {
            new SekolahView();
            dispose();
        });

        btnMenu.addActionListener(e -> {
            new MenuView();
            dispose();
        });

        btnJadwal.addActionListener(e -> {
            new JadwalView();
            dispose();
        });

        btnDistribusi.addActionListener(e -> {
            new DistribusiView();
            dispose();
        });

        btnLaporan.addActionListener(e -> {
            new LaporanView();
            dispose();
        });

        setVisible(true);
    }

    //--------------------------------
    // LOAD DASHBOARD
    //--------------------------------
    private void loadDashboard() {
        lblSiswa.setText("Total Siswa : " + controller.totalSiswa());
        lblSekolah.setText("Total Sekolah : " + controller.totalSekolah());
        lblMenu.setText("Total Menu : " + controller.totalMenu());
        lblDistribusi.setText("Total Distribusi : " + controller.totalDistribusi());
        lblPetugas.setText("Total Petugas : " + controller.totalPetugas());
        lblPending.setText("Distribusi Pending : " + controller.distribusiPending());
        lblSelesai.setText("Distribusi Selesai : " + controller.distribusiSelesai());
        lblPenerima.setText("Total Penerima : " + controller.totalPenerima());
    }

    //--------------------------------
    // KARTU STATISTIK (STAT CARD CLASS)
    //--------------------------------
    private static class StatCard extends JPanel {
        private final JLabel lblCardTitle;
        private final JLabel lblCardValue;

        public StatCard(String titleText) {
            setLayout(null);
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));
            
            lblCardTitle = new JLabel(titleText.toUpperCase());
            lblCardTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
            lblCardTitle.setForeground(UIHelper.COLOR_TEXT_MUTED);
            lblCardTitle.setBounds(15, 10, 140, 15);
            add(lblCardTitle);

            lblCardValue = new JLabel("-");
            lblCardValue.setFont(new Font("Segoe UI", Font.BOLD, 22));
            lblCardValue.setForeground(UIHelper.COLOR_PRIMARY);
            lblCardValue.setBounds(15, 25, 140, 35);
            add(lblCardValue);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Latar belakang rounded
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            
            // Garis samping kiri (accent indicator)
            g2.setColor(UIHelper.COLOR_PRIMARY);
            g2.fillRoundRect(0, 0, 5, getHeight(), 10, 10);
            g2.fillRect(3, 0, 2, getHeight());
            
            g2.dispose();
        }

        public void setText(String text) {
            if (text.contains(":")) {
                String[] parts = text.split(":", 2);
                lblCardValue.setText(parts[1].trim());
            } else {
                lblCardValue.setText(text);
            }
        }
    }

    public static void main(String[] args) {
        new DashboardView();
    }
}