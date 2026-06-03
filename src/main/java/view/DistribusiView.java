package view;

import controller.DistribusiController;
import controller.JadwalController;
import controller.MenuController;

import model.Distribusi;
import model.JadwalDistribusi;
import model.MenuMakanan;
import helper.UIHelper;
import helper.Validator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class DistribusiView extends JFrame {

    DistribusiController controller = new DistribusiController();
    JadwalController jadwalController = new JadwalController();
    MenuController menuController = new MenuController();

    //----------------------------------
    // COMPONENT
    //----------------------------------
    private JLabel lblId = new JLabel("ID");
    private JLabel lblJadwal = new JLabel("Jadwal");
    private JLabel lblMenu = new JLabel("Menu");
    private JLabel lblJumlah = new JLabel("Jumlah");
    private JLabel lblStatus = new JLabel("Status");
    private JLabel lblKet = new JLabel("Keterangan");

    private JTextField txtId = new JTextField();
    private JTextField txtJumlah = new JTextField();
    private JTextArea txtKet = new JTextArea();

    private JComboBox<JadwalDistribusi> cbJadwal = new JComboBox<>();
    private JComboBox<MenuMakanan> cbMenu = new JComboBox<>();
    private JComboBox<String> cbStatus = new JComboBox<>(new String[]{"PENDING", "SELESAI"});

    private JButton btnTambah = new JButton("Tambah");
    private JButton btnUpdate = new JButton("Update");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnCari = new JButton("Cari");
    private JButton btnClear = new JButton("Clear");

    private JTable table = new JTable();
    private DefaultTableModel model;

    //----------------------------------
    // CONSTRUCTOR
    //----------------------------------
    public DistribusiView() {
        initComponents();
        loadJadwal();
        loadMenu();
        loadTable();
    }

    //----------------------------------
    // GUI
    //----------------------------------
    void initComponents() {
        setTitle("Kelola Distribusi");
        setSize(1000, 600);
        setMinimumSize(new Dimension(850, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "KELOLA REALISASI DISTRIBUSI",
                "Mencatat laporan dan status pengiriman makanan bergizi",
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
        lblJadwal.setFont(UIHelper.FONT_LABEL);
        lblJadwal.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblMenu.setFont(UIHelper.FONT_LABEL);
        lblMenu.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblJumlah.setFont(UIHelper.FONT_LABEL);
        lblJumlah.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblStatus.setFont(UIHelper.FONT_LABEL);
        lblStatus.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblKet.setFont(UIHelper.FONT_LABEL);
        lblKet.setForeground(UIHelper.COLOR_TEXT_DARK);

        // Style Inputs
        txtId.setFont(UIHelper.FONT_FIELD);
        cbJadwal.setFont(UIHelper.FONT_FIELD);
        cbMenu.setFont(UIHelper.FONT_FIELD);
        txtJumlah.setFont(UIHelper.FONT_FIELD);
        cbStatus.setFont(UIHelper.FONT_FIELD);
        txtKet.setFont(UIHelper.FONT_FIELD);
        txtKet.setLineWrap(true);
        txtKet.setWrapStyleWord(true);

        JScrollPane ketScroll = new JScrollPane(txtKet);
        ketScroll.setPreferredSize(new Dimension(250, 60));

        // ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        formPanel.add(lblId, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtId, gbc);

        // Jadwal ComboBox
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        formPanel.add(lblJadwal, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cbJadwal, gbc);

        // Menu ComboBox
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        formPanel.add(lblMenu, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cbMenu, gbc);

        // Jumlah
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.0;
        formPanel.add(lblJumlah, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtJumlah, gbc);

        // Status ComboBox
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.0;
        formPanel.add(lblStatus, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cbStatus, gbc);

        // Keterangan
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(lblKet, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(ketScroll, gbc);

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
        model.addColumn("Jadwal");
        model.addColumn("Menu");
        model.addColumn("Jumlah");
        model.addColumn("Status");
        model.addColumn("Keterangan");
        table.setModel(model);
        UIHelper.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        contentPanel.add(scroll, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        //----------------------------------
        // EVENT LISTENERS
        //----------------------------------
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
            }
        });

        setVisible(true);
    }

    //----------------------------------
    // BUSINESS LOGIC METHODS
    //----------------------------------
    void loadJadwal() {
        cbJadwal.removeAllItems();
        List<JadwalDistribusi> list = jadwalController.tampilSemua();
        for(JadwalDistribusi j : list) {
            cbJadwal.addItem(j);
        }
    }

    void loadMenu() {
        cbMenu.removeAllItems();
        List<MenuMakanan> list = menuController.tampilSemua();
        for(MenuMakanan m : list) {
            cbMenu.addItem(m);
        }
    }

    void loadTable() {
        model.setRowCount(0);
        List<Distribusi> list = controller.tampilSemua();
        for(Distribusi d : list){
            model.addRow(new Object[]{
                d.getIdDistribusi(),
                d.getJadwal().getIdJadwal(),
                d.getMenu().getNamaMenu(),
                d.getJumlahPenerima(),
                d.getStatus(),
                d.getKeterangan()
            });
        }
    }

    void tambah() {
        try {
            Distribusi d = new Distribusi();
            d.setJadwal((JadwalDistribusi) cbJadwal.getSelectedItem());
            d.setMenu((MenuMakanan) cbMenu.getSelectedItem());
            d.setJumlahPenerima(Integer.parseInt(txtJumlah.getText()));
            d.setStatus(cbStatus.getSelectedItem().toString());
            d.setKeterangan(txtKet.getText());

            boolean berhasil = controller.tambah(d);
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
            Distribusi d = new Distribusi();
            d.setIdDistribusi(Integer.parseInt(txtId.getText()));
            d.setJadwal((JadwalDistribusi) cbJadwal.getSelectedItem());
            d.setMenu((MenuMakanan) cbMenu.getSelectedItem());
            d.setJumlahPenerima(Integer.parseInt(txtJumlah.getText()));
            d.setStatus(cbStatus.getSelectedItem().toString());
            d.setKeterangan(txtKet.getText());

            boolean berhasil = controller.ubah(d);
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
                boolean berhasil = controller.hapus(id);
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
        Distribusi d = controller.cari(id);
        if(d != null){
            txtJumlah.setText(String.valueOf(d.getJumlahPenerima()));
            cbStatus.setSelectedItem(d.getStatus());
            txtKet.setText(d.getKeterangan());

            // Cari item Jadwal di combobox
            for (int i = 0; i < cbJadwal.getItemCount(); i++) {
                JadwalDistribusi j = cbJadwal.getItemAt(i);
                if (j.getIdJadwal() == d.getJadwal().getIdJadwal()) {
                    cbJadwal.setSelectedIndex(i);
                    break;
                }
            }
            // Cari item Menu di combobox
            for (int i = 0; i < cbMenu.getItemCount(); i++) {
                MenuMakanan m = cbMenu.getItemAt(i);
                if (m.getIdMenu() == d.getMenu().getIdMenu()) {
                    cbMenu.setSelectedIndex(i);
                    break;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan");
        }
    }

    void clear() {
        txtId.setText("");
        txtJumlah.setText("");
        txtKet.setText("");
    }

    public static void main(String[] args) {
        new DistribusiView();
    }
}
