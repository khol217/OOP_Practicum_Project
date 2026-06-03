package view;

import controller.LaporanController;
import helper.UIHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LaporanView extends JFrame {

    //-----------------------------------
    // CONTROLLER
    //-----------------------------------
    LaporanController controller = new LaporanController();

    //-----------------------------------
    // COMPONENT
    //-----------------------------------
    private StatCard lblTotalSiswa;
    private StatCard lblTotalSekolah;
    private StatCard lblTotalMenu;
    private StatCard lblTotalDistribusi;
    private StatCard lblTotalPetugas;
    private StatCard lblPenerima;
    private StatCard lblSelesai;
    private StatCard lblPending;

    private JButton btnRefresh;
    private JTable table;
    private DefaultTableModel model;

    //-----------------------------------
    // CONSTRUCTOR
    //-----------------------------------
    public LaporanView() {
        initComponents();
        loadStatistik();
        loadTable();
    }

    //-----------------------------------
    // GUI
    //-----------------------------------
    void initComponents() {
        setTitle("Laporan MBG");
        setSize(1100, 650);
        setMinimumSize(new Dimension(900, 520));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //-----------------------------------
        // HEADER PANEL
        //-----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "LAPORAN DISTRIBUSI & STATISTIK MBG",
                "Melihat seluruh rekapitulasi data dan riwayat distribusi makanan bergizi gratis",
                this,
                () -> new DashboardView()
        );
        add(headerPanel, BorderLayout.NORTH);

        //-----------------------------------
        // CONTENT PANEL (BorderLayout)
        //-----------------------------------
        JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBackground(UIHelper.COLOR_BG_LIGHT);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // UPPER PANEL (Stats Grid + Refresh Button)
        JPanel upperPanel = new JPanel(new BorderLayout(25, 20));
        upperPanel.setBackground(UIHelper.COLOR_BG_LIGHT);

        // Stats Grid (GridLayout 2x4)
        JPanel statsPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        statsPanel.setBackground(UIHelper.COLOR_BG_LIGHT);

        lblTotalSiswa = new StatCard("Total Siswa");
        lblTotalSekolah = new StatCard("Total Sekolah");
        lblTotalMenu = new StatCard("Total Menu");
        lblTotalDistribusi = new StatCard("Total Distribusi");
        lblTotalPetugas = new StatCard("Total Petugas");
        lblPenerima = new StatCard("Total Penerima");
        lblSelesai = new StatCard("Distribusi Selesai");
        lblPending = new StatCard("Distribusi Pending");

        statsPanel.add(lblTotalSiswa);
        statsPanel.add(lblTotalSekolah);
        statsPanel.add(lblTotalMenu);
        statsPanel.add(lblTotalDistribusi);
        statsPanel.add(lblTotalPetugas);
        statsPanel.add(lblPenerima);
        statsPanel.add(lblSelesai);
        statsPanel.add(lblPending);

        upperPanel.add(statsPanel, BorderLayout.CENTER);

        // Refresh Button Wrapper (GridBagLayout for vertical centering)
        JPanel refreshWrapper = new JPanel(new GridBagLayout());
        refreshWrapper.setBackground(UIHelper.COLOR_BG_LIGHT);
        
        btnRefresh = new JButton("Refresh Data");
        UIHelper.styleButton(btnRefresh, true);
        btnRefresh.setPreferredSize(new Dimension(150, 40));
        refreshWrapper.add(btnRefresh);

        upperPanel.add(refreshWrapper, BorderLayout.EAST);
        contentPanel.add(upperPanel, BorderLayout.NORTH);

        // TABLE
        model = new DefaultTableModel();
        model.addColumn("Tanggal");
        model.addColumn("Sekolah");
        model.addColumn("Menu");
        model.addColumn("Jumlah");
        model.addColumn("Status");

        table = new JTable(model);
        UIHelper.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        contentPanel.add(scroll, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        //-----------------------------------
        // EVENT LISTENERS
        //-----------------------------------
        btnRefresh.addActionListener(e -> {
            loadStatistik();
            loadTable();
        });

        setVisible(true);
    }

    //-----------------------------------
    // BUSINESS LOGIC METHODS
    //-----------------------------------
    void loadStatistik() {
        lblTotalSiswa.setText("Total Siswa : " + controller.totalSiswa());
        lblTotalSekolah.setText("Total Sekolah : " + controller.totalSekolah());
        lblTotalMenu.setText("Total Menu : " + controller.totalMenu());
        lblTotalDistribusi.setText("Total Distribusi : " + controller.totalDistribusi());
        lblTotalPetugas.setText("Total Petugas : " + controller.totalPetugas());
        lblPenerima.setText("Total Penerima : " + controller.totalPenerima());
        lblSelesai.setText("Distribusi Selesai : " + controller.distribusiSelesai());
        lblPending.setText("Distribusi Pending : " + controller.distribusiPending());
    }

    void loadTable() {
        model.setRowCount(0);
        List<String[]> data = controller.laporanDistribusi();
        for (String[] row : data) {
            model.addRow(row);
        }
    }

    //--------------------------------
    // NESTED STAT CARD CLASS (RESPONSIVE)
    //--------------------------------
    private static class StatCard extends JPanel {
        private final JLabel lblCardTitle;
        private final JLabel lblCardValue;

        public StatCard(String titleText) {
            setLayout(new BorderLayout());
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
            
            JPanel textPanel = new JPanel(new GridLayout(2, 1, 2, 2));
            textPanel.setOpaque(false);

            lblCardTitle = new JLabel(titleText.toUpperCase());
            lblCardTitle.setFont(new Font("Segoe UI", Font.BOLD, 9));
            lblCardTitle.setForeground(UIHelper.COLOR_TEXT_MUTED);
            textPanel.add(lblCardTitle);

            lblCardValue = new JLabel("-");
            lblCardValue.setFont(new Font("Segoe UI", Font.BOLD, 18));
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
            g2.fillRoundRect(0, 0, 4, getHeight(), 10, 10);
            g2.fillRect(2, 0, 2, getHeight());
            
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
        new LaporanView();
    }
}