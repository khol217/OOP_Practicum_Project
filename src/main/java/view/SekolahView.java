package view;

import controller.SekolahController;
import helper.Validator;
import model.Sekolah;
import helper.UIHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class SekolahView extends JFrame {

    private SekolahController controller = new SekolahController();

    //---------------------------------
    // COMPONENT
    //---------------------------------
    private JLabel lblId = new JLabel("ID");
    private JLabel lblNama = new JLabel("Nama Sekolah");
    private JLabel lblAlamat = new JLabel("Alamat");
    private JLabel lblKecamatan = new JLabel("Kecamatan");
    private JLabel lblPJ = new JLabel("Penanggung Jawab");

    private JTextField txtId = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextArea txtAlamat = new JTextArea();
    private JTextField txtKecamatan = new JTextField();
    private JTextField txtPJ = new JTextField();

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
    public SekolahView() {
        initComponents();
        loadTable();
    }

    //---------------------------------
    // GUI
    //---------------------------------
    void initComponents() {
        setTitle("Kelola Sekolah");
        setSize(950, 600);
        setMinimumSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "KELOLA DATA SEKOLAH",
                "Mengelola daftar sekolah penerima program Makan Bergizi Gratis",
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
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Style Labels
        lblId.setFont(UIHelper.FONT_LABEL);
        lblId.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblNama.setFont(UIHelper.FONT_LABEL);
        lblNama.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblAlamat.setFont(UIHelper.FONT_LABEL);
        lblAlamat.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblKecamatan.setFont(UIHelper.FONT_LABEL);
        lblKecamatan.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblPJ.setFont(UIHelper.FONT_LABEL);
        lblPJ.setForeground(UIHelper.COLOR_TEXT_DARK);

        // Style Input Fields
        txtId.setFont(UIHelper.FONT_FIELD);
        txtNama.setFont(UIHelper.FONT_FIELD);
        txtAlamat.setFont(UIHelper.FONT_FIELD);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        txtKecamatan.setFont(UIHelper.FONT_FIELD);
        txtPJ.setFont(UIHelper.FONT_FIELD);

        JScrollPane alamatScroll = new JScrollPane(txtAlamat);
        alamatScroll.setPreferredSize(new Dimension(220, 60));

        // ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        formPanel.add(lblId, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtId, gbc);

        // Nama Sekolah
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        formPanel.add(lblNama, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtNama, gbc);

        // Alamat
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(lblAlamat, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(alamatScroll, gbc);

        // Kecamatan
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.0;
        formPanel.add(lblKecamatan, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtKecamatan, gbc);

        // Penanggung Jawab
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.0;
        formPanel.add(lblPJ, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtPJ, gbc);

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
        model.addColumn("Alamat");
        model.addColumn("Kecamatan");
        model.addColumn("Penanggung Jawab");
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
                txtAlamat.setText(model.getValueAt(row, 2).toString());
                txtKecamatan.setText(model.getValueAt(row, 3).toString());
                txtPJ.setText(model.getValueAt(row, 4).toString());
            }
        });

        setVisible(true);
    }

    //---------------------------------
    // BUSINESS LOGIC METHODS
    //---------------------------------
    void loadTable() {
        model.setRowCount(0);
        List<Sekolah> list = controller.tampilSemua();
        for(Sekolah s : list){
            model.addRow(new Object[]{
                s.getIdSekolah(),
                s.getNamaSekolah(),
                s.getAlamat(),
                s.getKecamatan(),
                s.getPenanggungJawab()
            });
        }
    }

    void tambah() {
        if(Validator.isEmpty(txtNama.getText())) {
            JOptionPane.showMessageDialog(this, "Nama kosong");
            return;
        }
        Sekolah s = new Sekolah();
        s.setNamaSekolah(txtNama.getText());
        s.setAlamat(txtAlamat.getText());
        s.setKecamatan(txtKecamatan.getText());
        s.setPenanggungJawab(txtPJ.getText());

        boolean berhasil = controller.tambah(s);
        if(berhasil){
            JOptionPane.showMessageDialog(this, "Data berhasil ditambah");
            loadTable();
            clear();
        } else {
            JOptionPane.showMessageDialog(this, "Data gagal ditambah");
        }
    }

    void update() {
        if(Validator.isEmpty(txtId.getText())) {
            JOptionPane.showMessageDialog(this, "ID kosong, silakan cari data terlebih dahulu");
            return;
        }
        Sekolah s = new Sekolah();
        s.setIdSekolah(Integer.parseInt(txtId.getText()));
        s.setNamaSekolah(txtNama.getText());
        s.setAlamat(txtAlamat.getText());
        s.setKecamatan(txtKecamatan.getText());
        s.setPenanggungJawab(txtPJ.getText());

        boolean berhasil = controller.ubah(s);
        if(berhasil){
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate");
            loadTable();
            clear();
        } else {
            JOptionPane.showMessageDialog(this, "Data gagal diupdate");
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
        Sekolah s = controller.cari(id);
        if(s != null){
            txtNama.setText(s.getNamaSekolah());
            txtAlamat.setText(s.getAlamat());
            txtKecamatan.setText(s.getKecamatan());
            txtPJ.setText(s.getPenanggungJawab());
        } else {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan");
        }
    }

    void clear() {
        txtId.setText("");
        txtNama.setText("");
        txtAlamat.setText("");
        txtKecamatan.setText("");
        txtPJ.setText("");
    }

    public static void main(String[] args) {
        new SekolahView();
    }
}
