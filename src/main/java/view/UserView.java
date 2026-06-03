package view;

import controller.UserController;
import helper.Validator;
import helper.Session;
import model.User;
import helper.UIHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class UserView extends JFrame {

    UserController controller = new UserController();

    //----------------------------------
    // COMPONENT
    //----------------------------------
    private JLabel lblId = new JLabel("ID");
    private JLabel lblNama = new JLabel("Nama");
    private JLabel lblUsername = new JLabel("Username");
    private JLabel lblPassword = new JLabel("Password");
    private JLabel lblRole = new JLabel("Role");

    private JTextField txtId = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtUsername = new JTextField();
    private JTextField txtPassword = new JTextField();
    
    private JComboBox<String> cbRole = new JComboBox<>(new String[]{"ADMIN", "PETUGAS"});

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
    public UserView() {
        if (!Session.getUser().getRole().equalsIgnoreCase("ADMIN")) {
            JOptionPane.showMessageDialog(null, "Akses ditolak");
            dispose();
            return;
        }
        initComponents();
        loadTable();
    }

    //----------------------------------
    // GUI
    //----------------------------------
    private void initComponents() {
        setTitle("Kelola User");
        setSize(850, 550);
        setMinimumSize(new Dimension(750, 480));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "KELOLA DATA USER",
                "Mengelola hak akses pengguna sistem (Admin / Petugas)",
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
        lblUsername.setFont(UIHelper.FONT_LABEL);
        lblUsername.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblPassword.setFont(UIHelper.FONT_LABEL);
        lblPassword.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblRole.setFont(UIHelper.FONT_LABEL);
        lblRole.setForeground(UIHelper.COLOR_TEXT_DARK);

        // Style Input Fields
        txtId.setFont(UIHelper.FONT_FIELD);
        txtNama.setFont(UIHelper.FONT_FIELD);
        txtUsername.setFont(UIHelper.FONT_FIELD);
        txtPassword.setFont(UIHelper.FONT_FIELD);
        cbRole.setFont(UIHelper.FONT_FIELD);

        // ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        formPanel.add(lblId, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtId, gbc);

        // Nama
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        formPanel.add(lblNama, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtNama, gbc);

        // Username
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        formPanel.add(lblUsername, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtUsername, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.0;
        formPanel.add(lblPassword, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtPassword, gbc);

        // Role
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.0;
        formPanel.add(lblRole, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cbRole, gbc);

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
        model.addColumn("Username");
        model.addColumn("Role");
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
                txtNama.setText(model.getValueAt(row, 1).toString());
                txtUsername.setText(model.getValueAt(row, 2).toString());
            }
        });

        setVisible(true);
    }

    //----------------------------------
    // BUSINESS LOGIC METHODS
    //----------------------------------
    void loadTable() {
        model.setRowCount(0);
        List<User> list = controller.tampilSemua();
        for(User u : list){
            model.addRow(new Object[]{
                u.getIdUser(),
                u.getNama(),
                u.getUsername(),
                u.getRole()
            });
        }
    }

    void tambah() {
        if(Validator.isEmpty(txtNama.getText())) {
            JOptionPane.showMessageDialog(this, "Nama kosong");
            return;
        }
        User u = new User();
        u.setNama(txtNama.getText());
        u.setUsername(txtUsername.getText());
        u.setPassword(txtPassword.getText());
        u.setRole(cbRole.getSelectedItem().toString());

        boolean berhasil = controller.tambah(u);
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
        User u = new User();
        u.setIdUser(Integer.parseInt(txtId.getText()));
        u.setNama(txtNama.getText());
        u.setUsername(txtUsername.getText());
        u.setPassword(txtPassword.getText());
        u.setRole(cbRole.getSelectedItem().toString());

        boolean berhasil = controller.ubah(u);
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
        User u = controller.cari(id);
        if(u != null){
            txtNama.setText(u.getNama());
            txtUsername.setText(u.getUsername());
            txtPassword.setText(u.getPassword());
            cbRole.setSelectedItem(u.getRole());
        } else {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan");
        }
    }

    void clear() {
        txtId.setText("");
        txtNama.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
    }

    public static void main(String[] args) {
        new UserView();
    }
}
