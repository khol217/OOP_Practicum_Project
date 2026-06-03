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
        setMinimumSize(new Dimension(750, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //--------------------------------
        // HEADER PANEL
        //--------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "DASHBOARD SISTEM MBG",
                "Program Makan Bergizi Gratis - Layanan Dashboard Utama",
                null,
                null
        );
        add(headerPanel, BorderLayout.NORTH);

        //--------------------------------
        // CONTENT PANEL (BoxLayout Y_AXIS)
        //--------------------------------
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(UIHelper.COLOR_BG_LIGHT);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // 1. STATS SECTION
        JLabel lblStats = new JLabel("STATISTIK OPERASIONAL");
        lblStats.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblStats.setForeground(UIHelper.COLOR_TEXT_MUTED);
        lblStats.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(lblStats);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JPanel statsGrid = new JPanel(new GridLayout(2, 4, 15, 15));
        statsGrid.setBackground(UIHelper.COLOR_BG_LIGHT);
        statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));
        statsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblSiswa = new StatCard("Total Siswa");
        lblSekolah = new StatCard("Total Sekolah");
        lblMenu = new StatCard("Total Menu");
        lblDistribusi = new StatCard("Total Distribusi");
        lblPetugas = new StatCard("Total Petugas");
        lblPenerima = new StatCard("Total Penerima");
        lblPending = new StatCard("Distribusi Pending");
        lblSelesai = new StatCard("Distribusi Selesai");

        statsGrid.add(lblSiswa);
        statsGrid.add(lblSekolah);
        statsGrid.add(lblMenu);
        statsGrid.add(lblDistribusi);
        statsGrid.add(lblPetugas);
        statsGrid.add(lblPenerima);
        statsGrid.add(lblPending);
        statsGrid.add(lblSelesai);

        contentPanel.add(statsGrid);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // 2. NAVIGASI UTAMA SECTION
        JLabel lblMenuTitle = new JLabel("MENU NAVIGASI KELOLA DATA");
        lblMenuTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblMenuTitle.setForeground(UIHelper.COLOR_TEXT_MUTED);
        lblMenuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(lblMenuTitle);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JPanel menuGrid = new JPanel(new GridLayout(2, 3, 15, 15));
        menuGrid.setBackground(UIHelper.COLOR_BG_LIGHT);
        menuGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        menuGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnUser = new JButton("Kelola User");
        btnSekolah = new JButton("Kelola Sekolah");
        btnMenu = new JButton("Kelola Menu");
        btnJadwal = new JButton("Kelola Jadwal");
        btnDistribusi = new JButton("Kelola Distribusi");
        btnLaporan = new JButton("Laporan & Statistik");

        UIHelper.styleButton(btnUser, false);
        UIHelper.styleButton(btnSekolah, false);
        UIHelper.styleButton(btnMenu, false);
        UIHelper.styleButton(btnJadwal, false);
        UIHelper.styleButton(btnDistribusi, false);
        UIHelper.styleButton(btnLaporan, false);

        menuGrid.add(btnUser);
        menuGrid.add(btnSekolah);
        menuGrid.add(btnMenu);
        menuGrid.add(btnJadwal);
        menuGrid.add(btnDistribusi);
        menuGrid.add(btnLaporan);

        contentPanel.add(menuGrid);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // 3. LOGOUT BUTTON
        JPanel logoutWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoutWrapper.setBackground(UIHelper.COLOR_BG_LIGHT);
        logoutWrapper.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnLogout = new JButton("Keluar / Logout");
        UIHelper.styleButton(btnLogout, true);
        btnLogout.setBackground(new Color(0xEF, 0x44, 0x44)); // Merah untuk Logout
        btnLogout.setPreferredSize(new Dimension(200, 40));
        logoutWrapper.add(btnLogout);

        contentPanel.add(logoutWrapper);

        add(contentPanel, BorderLayout.CENTER);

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
            setLayout(new BorderLayout());
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));
            
            JPanel textPanel = new JPanel(new GridLayout(2, 1, 2, 2));
            textPanel.setOpaque(false);

            lblCardTitle = new JLabel(titleText.toUpperCase());
            lblCardTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
            lblCardTitle.setForeground(UIHelper.COLOR_TEXT_MUTED);
            textPanel.add(lblCardTitle);

            lblCardValue = new JLabel("-");
            lblCardValue.setFont(new Font("Segoe UI", Font.BOLD, 22));
            lblCardValue.setForeground(UIHelper.COLOR_PRIMARY);
            textPanel.add(lblCardValue);

            add(textPanel, BorderLayout.CENTER);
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