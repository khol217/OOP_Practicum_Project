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
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Latar belakang modern
        getContentPane().setBackground(UIHelper.COLOR_BG_LIGHT);

        //-----------------------------------
        // HEADER PANEL
        //-----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "LAPORAN DISTRIBUSI & STATISTIK MBG",
                "Melihat seluruh rekapitulasi data dan riwayat distribusi makanan bergizi gratis",
                1100,
                this,
                new DashboardView()
        );
        add(headerPanel);

        //-----------------------------------
        // STAT CARDS (ROW 1 & ROW 2)
        //-----------------------------------
        lblTotalSiswa = new StatCard("Total Siswa");
        lblTotalSekolah = new StatCard("Total Sekolah");
        lblTotalMenu = new StatCard("Total Menu");
        lblTotalDistribusi = new StatCard("Total Distribusi");

        lblTotalPetugas = new StatCard("Total Petugas");
        lblPenerima = new StatCard("Total Penerima");
        lblSelesai = new StatCard("Distribusi Selesai");
        lblPending = new StatCard("Distribusi Pending");

        // Row 1
        lblTotalSiswa.setBounds(40, 100, 180, 65);
        lblTotalSekolah.setBounds(240, 100, 180, 65);
        lblTotalMenu.setBounds(440, 100, 180, 65);
        lblTotalDistribusi.setBounds(640, 100, 180, 65);

        // Row 2
        lblTotalPetugas.setBounds(40, 180, 180, 65);
        lblPenerima.setBounds(240, 180, 180, 65);
        lblSelesai.setBounds(440, 180, 180, 65);
        lblPending.setBounds(640, 180, 180, 65);

        add(lblTotalSiswa);
        add(lblTotalSekolah);
        add(lblTotalMenu);
        add(lblTotalDistribusi);
        add(lblTotalPetugas);
        add(lblPenerima);
        add(lblSelesai);
        add(lblPending);

        //-----------------------------------
        // BUTTON REFRESH
        //-----------------------------------
        btnRefresh = new JButton("Refresh Data");
        UIHelper.styleButton(btnRefresh, true);
        btnRefresh.setBounds(860, 135, 180, 40);
        add(btnRefresh);

        //-----------------------------------
        // TABLE
        //-----------------------------------
        model = new DefaultTableModel();
        model.addColumn("Tanggal");
        model.addColumn("Sekolah");
        model.addColumn("Menu");
        model.addColumn("Jumlah");
        model.addColumn("Status");

        table = new JTable(model);
        UIHelper.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 270, 1000, 310);
        add(scroll);

        //-----------------------------------
        // EVENT
        //-----------------------------------
        btnRefresh.addActionListener(e -> {
            loadStatistik();
            loadTable();
        });

        setVisible(true);
    }

    //-----------------------------------
    // LOAD STATISTIK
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

    //-----------------------------------
    // LOAD TABLE
    //-----------------------------------
    void loadTable() {
        model.setRowCount(0);
        List<String[]> data = controller.laporanDistribusi();
        for (String[] row : data) {
            model.addRow(row);
        }
    }

    //--------------------------------
    // NESTED STAT CARD CLASS
    //--------------------------------
    private static class StatCard extends JPanel {
        private final JLabel lblCardTitle;
        private final JLabel lblCardValue;

        public StatCard(String titleText) {
            setLayout(null);
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
            
            lblCardTitle = new JLabel(titleText.toUpperCase());
            lblCardTitle.setFont(new Font("Segoe UI", Font.BOLD, 9));
            lblCardTitle.setForeground(UIHelper.COLOR_TEXT_MUTED);
            lblCardTitle.setBounds(15, 8, 150, 15);
            add(lblCardTitle);

            lblCardValue = new JLabel("-");
            lblCardValue.setFont(new Font("Segoe UI", Font.BOLD, 18));
            lblCardValue.setForeground(UIHelper.COLOR_PRIMARY);
            lblCardValue.setBounds(15, 23, 150, 30);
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

    //-----------------------------------
    // MAIN
    //-----------------------------------
    public static void main(String[] args) {
        new LaporanView();
    }
}