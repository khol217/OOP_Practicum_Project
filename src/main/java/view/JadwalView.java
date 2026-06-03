package view;

import controller.JadwalController;
import controller.SekolahController;
import controller.UserController;
import java.awt.HeadlessException;

import model.JadwalDistribusi;
import model.Sekolah;
import model.User;
import helper.UIHelper;
import helper.Validator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class JadwalView extends JFrame {

    JadwalController jadwalController = new JadwalController();
    SekolahController sekolahController = new SekolahController();
    UserController userController = new UserController();

    //---------------------------------
    // COMPONENT
    //---------------------------------
    private JLabel lblId = new JLabel("ID Jadwal");
    private JLabel lblSekolah = new JLabel("Sekolah");
    private JLabel lblPetugas = new JLabel("Petugas");
    private JLabel lblTanggal = new JLabel("Tanggal (yyyy-mm-dd)");
    private JLabel lblJam = new JLabel("Jam (HH:mm)");
    private JLabel lblStatus = new JLabel("Status");

    private JTextField txtId = new JTextField();
    private JTextField txtTanggal = new JTextField();
    private JTextField txtJam = new JTextField();

    private JComboBox<Sekolah> cbSekolah = new JComboBox<>();
    private JComboBox<User> cbPetugas = new JComboBox<>();
    private JComboBox<String> cbStatus = new JComboBox<>(new String[]{"PENDING", "SELESAI"});

    private JButton btnTambah = new JButton("Tambah");
    private JButton btnUpdate = new JButton("Update");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnCari = new JButton("Cari");
    private JButton btnClear = new JButton("Clear");

    private JTable table = new JTable();
    private DefaultTableModel model;

    //---------------------------------
    // CONSTRUCTOR
    //---------------------------------
    public JadwalView() {
        initComponents();
        loadSekolah();
        loadPetugas();
        loadTable();
    }

    //---------------------------------
    // GUI
    //---------------------------------
    void initComponents() {
        setTitle("Kelola Jadwal");
        setSize(1000, 600);
        setMinimumSize(new Dimension(850, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "KELOLA JADWAL DISTRIBUSI",
                "Mengatur dan memantau jadwal pengiriman makanan ke sekolah penerima",
                this,
                () -> new DashboardView()
        );
        add(headerPanel, BorderLayout.NORTH);

        //----------------------------------
        // CONTENT PANEL (BorderLayout)
        //----------------------------------
        JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBackground(UIHelper.COLOR_BG_LIGHT);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // UPPER PANEL (Form + Buttons)
        JPanel upperPanel = new JPanel(new BorderLayout(25, 20));
        upperPanel.setBackground(UIHelper.COLOR_BG_LIGHT);

        // Form Input Panel (GridBagLayout)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(UIHelper.COLOR_BG_LIGHT);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 5, 4, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Style Labels
        lblId.setFont(UIHelper.FONT_LABEL);
        lblId.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblSekolah.setFont(UIHelper.FONT_LABEL);
        lblSekolah.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblPetugas.setFont(UIHelper.FONT_LABEL);
        lblPetugas.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblTanggal.setFont(UIHelper.FONT_LABEL);
        lblTanggal.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblJam.setFont(UIHelper.FONT_LABEL);
        lblJam.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblStatus.setFont(UIHelper.FONT_LABEL);
        lblStatus.setForeground(UIHelper.COLOR_TEXT_DARK);

        // Style Inputs
        txtId.setFont(UIHelper.FONT_FIELD);
        cbSekolah.setFont(UIHelper.FONT_FIELD);
        cbPetugas.setFont(UIHelper.FONT_FIELD);
        txtTanggal.setFont(UIHelper.FONT_FIELD);
        txtJam.setFont(UIHelper.FONT_FIELD);
        cbStatus.setFont(UIHelper.FONT_FIELD);

        // ID Jadwal
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        formPanel.add(lblId, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtId, gbc);

        // Sekolah ComboBox
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        formPanel.add(lblSekolah, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cbSekolah, gbc);

        // Petugas ComboBox
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        formPanel.add(lblPetugas, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cbPetugas, gbc);

        // Tanggal
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.0;
        formPanel.add(lblTanggal, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtTanggal, gbc);

        // Jam
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.0;
        formPanel.add(lblJam, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtJam, gbc);

        // Status ComboBox
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.0;
        formPanel.add(lblStatus, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cbStatus, gbc);

        upperPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons Panel (GridLayout)
        JPanel btnPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        btnPanel.setBackground(UIHelper.COLOR_BG_LIGHT);

        UIHelper.styleButton(btnTambah, true);
        UIHelper.styleButton(btnUpdate, true);
        UIHelper.styleDangerButton(btnDelete);
        UIHelper.styleButton(btnCari, true);
        UIHelper.styleButton(btnClear, true);

        btnPanel.add(btnTambah);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnCari);
        btnPanel.add(btnClear);
        btnPanel.add(new JLabel("")); // Placeholder grid kosong

        upperPanel.add(btnPanel, BorderLayout.EAST);
        contentPanel.add(upperPanel, BorderLayout.NORTH);

        // TABLE
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Sekolah");
        model.addColumn("Petugas");
        model.addColumn("Tanggal");
        model.addColumn("Jam");
        model.addColumn("Status");
        table.setModel(model);
        UIHelper.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        contentPanel.add(scroll, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        //---------------------------------
        // EVENT LISTENERS
        //---------------------------------
        btnTambah.addActionListener(e -> tambah());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());
        btnClear.addActionListener(e -> clear());

        table.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                int row = table.getSelectedRow();
                txtId.setText(model.getValueAt(row, 0).toString());
                txtTanggal.setText(model.getValueAt(row, 3).toString());
                txtJam.setText(model.getValueAt(row, 4).toString());
            }
        });

        setVisible(true);
    }

    //---------------------------------
    // BUSINESS LOGIC METHODS
    //---------------------------------
    void loadSekolah() {
        cbSekolah.removeAllItems();
        List<Sekolah> list = sekolahController.tampilSemua();
        for(Sekolah s : list) {
            cbSekolah.addItem(s);
        }
    }

    void loadPetugas() {
        cbPetugas.removeAllItems();
        List<User> list = userController.tampilSemua();
        for(User u : list) {
            if(u.getRole().equalsIgnoreCase("PETUGAS")) {
                cbPetugas.addItem(u);
            }
        }
    }

    void loadTable() {
        model.setRowCount(0);
        List<JadwalDistribusi> list = jadwalController.tampilSemua();
        for(JadwalDistribusi j : list){
            model.addRow(new Object[]{
                j.getIdJadwal(),
                j.getSekolah().getNamaSekolah(),
                j.getPetugas().getNama(),
                j.getTanggal(),
                j.getJam(),
                j.getStatus()
            });
        }
    }

    void tambah() {
        try {
            JadwalDistribusi j = new JadwalDistribusi();
            j.setSekolah((Sekolah) cbSekolah.getSelectedItem());
            j.setPetugas((User) cbPetugas.getSelectedItem());
            j.setTanggal(LocalDate.parse(txtTanggal.getText()));
            j.setJam(LocalTime.parse(txtJam.getText()));
            j.setStatus(cbStatus.getSelectedItem().toString());

            boolean berhasil = jadwalController.tambah(j);
            if(berhasil){
                JOptionPane.showMessageDialog(this, "Data berhasil ditambah");
                loadTable();
                clear();
            } else {
                JOptionPane.showMessageDialog(this, "Data gagal ditambah");
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Format data salah: " + e.getMessage());
        }
    }

    void update() {
        if(Validator.isEmpty(txtId.getText())) {
            JOptionPane.showMessageDialog(this, "ID kosong, silakan cari data terlebih dahulu");
            return;
        }
        try {
            JadwalDistribusi j = new JadwalDistribusi();
            j.setIdJadwal(Integer.parseInt(txtId.getText()));
            j.setSekolah((Sekolah) cbSekolah.getSelectedItem());
            j.setPetugas((User) cbPetugas.getSelectedItem());
            j.setTanggal(LocalDate.parse(txtTanggal.getText()));
            j.setJam(LocalTime.parse(txtJam.getText()));
            j.setStatus(cbStatus.getSelectedItem().toString());

            boolean berhasil = jadwalController.ubah(j);
            if(berhasil){
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate");
                loadTable();
                clear();
            } else {
                JOptionPane.showMessageDialog(this, "Data gagal diupdate");
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Format data salah: " + e.getMessage());
        }
    }

    void hapus() {
        if(txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
            this, "Yakin ingin menghapus data?", "Konfirmasi Delete", JOptionPane.YES_NO_OPTION
        );

        if(confirm == JOptionPane.YES_OPTION){
            try {
                int id = Integer.parseInt(txtId.getText());
                boolean berhasil = jadwalController.hapus(id);
                if(berhasil){
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
                    loadTable();
                    clear();
                } else {
                    JOptionPane.showMessageDialog(this, "Data gagal dihapus");
                }
            } catch(Exception e) {
                JOptionPane.showMessageDialog(this, "Error : " + e.getMessage());
            }
        }
    }

    void cari() {
        if(Validator.isEmpty(txtId.getText())) {
            JOptionPane.showMessageDialog(this, "Masukkan ID untuk mencari");
            return;
        }
        int id = Integer.parseInt(txtId.getText());
        JadwalDistribusi j = jadwalController.cari(id);
        if(j != null){
            txtTanggal.setText(j.getTanggal().toString());
            txtJam.setText(j.getJam().toString());
            cbStatus.setSelectedItem(j.getStatus());
            
            // Cari item Sekolah di combobox
            for (int i = 0; i < cbSekolah.getItemCount(); i++) {
                Sekolah s = cbSekolah.getItemAt(i);
                if (s.getIdSekolah() == j.getSekolah().getIdSekolah()) {
                    cbSekolah.setSelectedIndex(i);
                    break;
                }
            }
            // Cari item Petugas di combobox
            for (int i = 0; i < cbPetugas.getItemCount(); i++) {
                User u = cbPetugas.getItemAt(i);
                if (u.getIdUser() == j.getPetugas().getIdUser()) {
                    cbPetugas.setSelectedIndex(i);
                    break;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan");
        }
    }

    void clear() {
        txtId.setText("");
        txtTanggal.setText("");
        txtJam.setText("");
    }

    public static void main(String[] args) {
        new JadwalView();
    }
}
