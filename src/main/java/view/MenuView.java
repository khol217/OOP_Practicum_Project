package view;

import controller.MenuController;
import helper.Validator;
import model.MenuMakanan;
import helper.UIHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

public class MenuView extends JFrame {

    private MenuController controller = new MenuController();

    //---------------------------------
    // COMPONENT
    //---------------------------------
    private JLabel lblId = new JLabel("ID");
    private JLabel lblNama = new JLabel("Nama Menu");
    private JLabel lblKalori = new JLabel("Kalori (kcal)");
    private JLabel lblProtein = new JLabel("Protein (g)");
    private JLabel lblKarbo = new JLabel("Karbohidrat (g)");
    private JLabel lblLemak = new JLabel("Lemak (g)");
    private JLabel lblTanggal = new JLabel("Tanggal (yyyy-mm-dd)");

    private JTextField txtId = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtKalori = new JTextField();
    private JTextField txtProtein = new JTextField();
    private JTextField txtKarbo = new JTextField();
    private JTextField txtLemak = new JTextField();
    private JTextField txtTanggal = new JTextField();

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
    public MenuView() {
        initComponents();
        loadTable();
    }

    //---------------------------------
    // GUI
    //---------------------------------
    void initComponents() {
        setTitle("Kelola Menu");
        setSize(1000, 600);
        setMinimumSize(new Dimension(850, 520));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "KELOLA MENU MAKANAN",
                "Mengelola daftar menu makanan sehat beserta rincian kandungan gizinya",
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
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Style Labels
        lblId.setFont(UIHelper.FONT_LABEL);
        lblId.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblNama.setFont(UIHelper.FONT_LABEL);
        lblNama.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblKalori.setFont(UIHelper.FONT_LABEL);
        lblKalori.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblProtein.setFont(UIHelper.FONT_LABEL);
        lblProtein.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblKarbo.setFont(UIHelper.FONT_LABEL);
        lblKarbo.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblLemak.setFont(UIHelper.FONT_LABEL);
        lblLemak.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblTanggal.setFont(UIHelper.FONT_LABEL);
        lblTanggal.setForeground(UIHelper.COLOR_TEXT_DARK);

        // Style Input Fields
        txtId.setFont(UIHelper.FONT_FIELD);
        txtNama.setFont(UIHelper.FONT_FIELD);
        txtKalori.setFont(UIHelper.FONT_FIELD);
        txtProtein.setFont(UIHelper.FONT_FIELD);
        txtKarbo.setFont(UIHelper.FONT_FIELD);
        txtLemak.setFont(UIHelper.FONT_FIELD);
        txtTanggal.setFont(UIHelper.FONT_FIELD);

        // ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        formPanel.add(lblId, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtId, gbc);

        // Nama Menu
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        formPanel.add(lblNama, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtNama, gbc);

        // Kalori
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        formPanel.add(lblKalori, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtKalori, gbc);

        // Protein
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.0;
        formPanel.add(lblProtein, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtProtein, gbc);

        // Karbohidrat
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.0;
        formPanel.add(lblKarbo, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtKarbo, gbc);

        // Lemak
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.0;
        formPanel.add(lblLemak, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtLemak, gbc);

        // Tanggal
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0.0;
        formPanel.add(lblTanggal, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtTanggal, gbc);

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
        model.addColumn("Nama");
        model.addColumn("Kalori");
        model.addColumn("Protein");
        model.addColumn("Karbo");
        model.addColumn("Lemak");
        model.addColumn("Tanggal");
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
                txtNama.setText(model.getValueAt(row, 1).toString());
                txtKalori.setText(model.getValueAt(row, 2).toString());
                txtProtein.setText(model.getValueAt(row, 3).toString());
                txtKarbo.setText(model.getValueAt(row, 4).toString());
                txtLemak.setText(model.getValueAt(row, 5).toString());
                txtTanggal.setText(model.getValueAt(row, 6).toString());
            }
        });

        setVisible(true);
    }

    //---------------------------------
    // BUSINESS LOGIC METHODS
    //---------------------------------
    void loadTable() {
        model.setRowCount(0);
        List<MenuMakanan> list = controller.tampilSemua();
        for(MenuMakanan m : list){
            model.addRow(new Object[]{
                m.getIdMenu(),
                m.getNamaMenu(),
                m.getKalori(),
                m.getProtein(),
                m.getKarbohidrat(),
                m.getLemak(),
                m.getTanggal()
            });
        }
    }

    void tambah() {
        if(Validator.isEmpty(txtNama.getText())) {
            JOptionPane.showMessageDialog(this, "Nama Menu kosong");
            return;
        }
        try {
            MenuMakanan m = new MenuMakanan();
            m.setNamaMenu(txtNama.getText());
            m.setKalori(Integer.parseInt(txtKalori.getText()));
            m.setProtein(Integer.parseInt(txtProtein.getText()));
            m.setKarbohidrat(Integer.parseInt(txtKarbo.getText()));
            m.setLemak(Integer.parseInt(txtLemak.getText()));
            m.setTanggal(LocalDate.parse(txtTanggal.getText()));

            boolean berhasil = controller.tambah(m);
            if(berhasil){
                JOptionPane.showMessageDialog(this, "Data berhasil ditambah");
                loadTable();
                clear();
            } else {
                JOptionPane.showMessageDialog(this, "Data gagal ditambah");
            }
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Format data salah: " + ex.getMessage());
        }
    }

    void update() {
        if(Validator.isEmpty(txtId.getText())) {
            JOptionPane.showMessageDialog(this, "ID kosong, silakan cari data terlebih dahulu");
            return;
        }
        try {
            MenuMakanan m = new MenuMakanan();
            m.setIdMenu(Integer.parseInt(txtId.getText()));
            m.setNamaMenu(txtNama.getText());
            m.setKalori(Integer.parseInt(txtKalori.getText()));
            m.setProtein(Integer.parseInt(txtProtein.getText()));
            m.setKarbohidrat(Integer.parseInt(txtKarbo.getText()));
            m.setLemak(Integer.parseInt(txtLemak.getText()));
            m.setTanggal(LocalDate.parse(txtTanggal.getText()));

            boolean berhasil = controller.ubah(m);
            if(berhasil){
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate");
                loadTable();
                clear();
            } else {
                JOptionPane.showMessageDialog(this, "Data gagal diupdate");
            }
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Format data salah: " + ex.getMessage());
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
        MenuMakanan m = controller.cari(id);
        if(m != null){
            txtNama.setText(m.getNamaMenu());
            txtKalori.setText(String.valueOf(m.getKalori()));
            txtProtein.setText(String.valueOf(m.getProtein()));
            txtKarbo.setText(String.valueOf(m.getKarbohidrat()));
            txtLemak.setText(String.valueOf(m.getLemak()));
            txtTanggal.setText(m.getTanggal().toString());
        } else {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan");
        }
    }

    void clear() {
        txtId.setText("");
        txtNama.setText("");
        txtKalori.setText("");
        txtProtein.setText("");
        txtKarbo.setText("");
        txtLemak.setText("");
        txtTanggal.setText("");
    }

    public static void main(String[] args) {
        new MenuView();
    }
}