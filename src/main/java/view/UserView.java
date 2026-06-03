/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

public class UserView
extends JFrame{

    //----------------------------------
    // CONTROLLER
    //----------------------------------

    UserController controller =
            new UserController();



    //----------------------------------
    // COMPONENT
    //----------------------------------

    JLabel lblId =
            new JLabel("ID");

    JLabel lblNama =
            new JLabel("Nama");

    JLabel lblUsername =
            new JLabel("Username");

    JLabel lblPassword =
            new JLabel("Password");

    JLabel lblRole =
            new JLabel("Role");


    JTextField txtId =
            new JTextField();

    JTextField txtNama =
            new JTextField();

    JTextField txtUsername =
            new JTextField();

    JTextField txtPassword =
            new JTextField();

    JComboBox<String>
            cbRole=

            new JComboBox<>(

            new String[]{

            "ADMIN",

            "PETUGAS"

            }

            );



    JButton btnTambah =
            new JButton("Tambah");

    JButton btnUpdate =
            new JButton("Update");

    JButton btnDelete =
            new JButton("Delete");

    JButton btnCari =
            new JButton("Cari");

    JButton btnClear =
            new JButton("Clear");

    JTable table =
            new JTable();

    DefaultTableModel model;



    //----------------------------------
    // CONSTRUCTOR
    //----------------------------------

    public UserView(){
    //----------------------------------
    // CEK ROLE
    //----------------------------------

    if(

    !Session.getUser()

    .getRole()

    .equalsIgnoreCase(
            "ADMIN"
    )

    ){

        JOptionPane.showMessageDialog(

                null,

                "Akses ditolak"

        );

        dispose();

        return;

    }
        initComponents();

        loadTable();

    }



    //----------------------------------
    // GUI
    //----------------------------------

    private void initComponents(){

        setTitle(
                "Kelola User"
        );

        setSize(
                850,
                500
        );

        setLocationRelativeTo(
                null
        );

        setLayout(null);

        // Atur latar belakang dan font
        getContentPane().setBackground(UIHelper.COLOR_BG_LIGHT);

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "KELOLA DATA USER",
                "Mengelola hak akses pengguna sistem (Admin / Petugas)",
                850,
                this,
                new DashboardView()
        );
        add(headerPanel);

        // INPUT LABELS & FIELDS (SHIFTED y BY +70)
        lblId.setFont(UIHelper.FONT_LABEL);
        lblId.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblId.setBounds(30, 100, 80, 25);

        txtId.setFont(UIHelper.FONT_FIELD);
        txtId.setBounds(120, 100, 150, 28);

        lblNama.setFont(UIHelper.FONT_LABEL);
        lblNama.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblNama.setBounds(30, 140, 80, 25);

        txtNama.setFont(UIHelper.FONT_FIELD);
        txtNama.setBounds(120, 140, 150, 28);

        lblUsername.setFont(UIHelper.FONT_LABEL);
        lblUsername.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblUsername.setBounds(30, 180, 80, 25);

        txtUsername.setFont(UIHelper.FONT_FIELD);
        txtUsername.setBounds(120, 180, 150, 28);

        lblPassword.setFont(UIHelper.FONT_LABEL);
        lblPassword.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblPassword.setBounds(30, 220, 80, 25);

        txtPassword.setFont(UIHelper.FONT_FIELD);
        txtPassword.setBounds(120, 220, 150, 28);

        lblRole.setFont(UIHelper.FONT_LABEL);
        lblRole.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblRole.setBounds(30, 260, 80, 25);

        cbRole.setFont(UIHelper.FONT_FIELD);
        cbRole.setBounds(120, 260, 150, 28);

        add(lblId);
        add(txtId);
        add(lblNama);
        add(txtNama);
        add(lblUsername);
        add(txtUsername);
        add(lblPassword);
        add(txtPassword);
        add(lblRole);
        add(cbRole);

        //--------------------------------
        // BUTTONS (SHIFTED y BY +70, STYLED)
        //--------------------------------
        UIHelper.styleButton(btnTambah, true);
        UIHelper.styleButton(btnUpdate, false);
        UIHelper.styleButton(btnDelete, false);
        UIHelper.styleButton(btnCari, false);
        UIHelper.styleButton(btnClear, false);

        btnTambah.setBounds(350, 110, 100, 32);
        btnUpdate.setBounds(470, 110, 100, 32);
        btnDelete.setBounds(590, 110, 100, 32);
        btnCari.setBounds(350, 160, 100, 32);
        btnClear.setBounds(470, 160, 100, 32);

        add(btnTambah);
        add(btnUpdate);
        add(btnDelete);
        add(btnCari);
        add(btnClear);

        //--------------------------------
        // TABLE
        //--------------------------------
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Username");
        model.addColumn("Role");

        table.setModel(model);
        UIHelper.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(30, 330, 790, 120);
        add(scroll);

        //--------------------------------
        // EVENT
        //--------------------------------
        btnTambah.addActionListener(e -> tambah());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());
        btnClear.addActionListener(e -> clear());

        table.addMouseListener(
        new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                int row = table.getSelectedRow();
                txtId.setText(model.getValueAt(row,0).toString());
                txtNama.setText(model.getValueAt(row,1).toString());
                txtUsername.setText(model.getValueAt(row,2).toString());
            }
        }
        );

        setVisible(true);

    }



    //----------------------------------
    // LOAD TABLE
    //----------------------------------

    void loadTable(){

        model.setRowCount(0);


        List<User>
        list=

        controller
        .tampilSemua();


        for(User u:list){

            model.addRow(

            new Object[]{

            u.getIdUser(),

            u.getNama(),

            u.getUsername(),

            u.getRole()

            }

            );

        }

    }



    //----------------------------------
    // TAMBAH
    //----------------------------------

    void tambah(){

        if(

        Validator.isEmpty(
                txtNama.getText()
        )

        ){

            JOptionPane
            .showMessageDialog(

            null,

            "Nama kosong"

            );

            return;

        }


        User u=
                new User();


        u.setNama(
                txtNama.getText()
        );

        u.setUsername(
                txtUsername.getText()
        );

        u.setPassword(
                txtPassword.getText()
        );

        u.setRole(

        cbRole
        .getSelectedItem()
        .toString()

        );


           boolean berhasil =

               controller.tambah(u);



        if(berhasil){

            JOptionPane.showMessageDialog(

                    this,

                    "Data berhasil ditambah"

            );

            loadTable();

            clear();

        }

        else{

            JOptionPane.showMessageDialog(

                    this,

                    "Data gagal ditambah"

            );

        }

        loadTable();

        clear();

    }



    //----------------------------------
    // UPDATE
    //----------------------------------

    void update(){

        User u=
                new User();

        u.setIdUser(

        Integer.parseInt(

        txtId.getText()

        )

        );

        u.setNama(
                txtNama.getText()
        );

        u.setUsername(
                txtUsername.getText()
        );

        u.setPassword(
                txtPassword.getText()
        );

        u.setRole(

        cbRole
        .getSelectedItem()
        .toString()

        );


   
                boolean berhasil =

              controller.ubah(u);



        if(berhasil){

            JOptionPane.showMessageDialog(

                    this,

                    "Data berhasil diupdate"

            );

            loadTable();

            clear();

        }

        else{

            JOptionPane.showMessageDialog(

                    this,

                    "Data gagal diupdate"

            );

        }

        loadTable();

    }



    //----------------------------------
    // DELETE
    //----------------------------------

    void hapus(){

    //---------------------------------
    // VALIDASI ID
    //---------------------------------

    if(

    txtId.getText().trim()
    .isEmpty()

    ){

        JOptionPane.showMessageDialog(

                this,

                "Pilih data terlebih dahulu"

        );

        return;

    }



    //---------------------------------
    // KONFIRMASI DELETE
    //---------------------------------

    int confirm =

            JOptionPane
            .showConfirmDialog(

            this,

            "Yakin ingin menghapus data?",

            "Konfirmasi Delete",

            JOptionPane.YES_NO_OPTION

            );



    if(confirm == JOptionPane.YES_OPTION){

        try{

            int id =

                    Integer.parseInt(

                    txtId.getText()

                    );



            boolean berhasil =

                    controller
                    .hapus(id);



            if(berhasil){

                JOptionPane.showMessageDialog(

                        this,

                        "Data berhasil dihapus"

                );

                loadTable();

                clear();

            }

            else{

                JOptionPane.showMessageDialog(

                        this,

                        "Data gagal dihapus"

                );

            }

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(

                    this,

                    "Error : "
                    +e.getMessage()

            );

        }

    }

}



    //----------------------------------
    // CARI
    //----------------------------------

    void cari(){

        int id=

        Integer.parseInt(

        txtId.getText()

        );


        User u=

        controller.cari(id);


        if(u!=null){

            txtNama.setText(
                    u.getNama()
            );

            txtUsername.setText(
                    u.getUsername()
            );

            txtPassword.setText(
                    u.getPassword()
            );
            
        }
               else{

            JOptionPane.showMessageDialog(

                    this,

                    "Data tidak ditemukan"

            );

        }

    }



    //----------------------------------
    // CLEAR
    //----------------------------------

    void clear(){

        txtId.setText("");

        txtNama.setText("");

        txtUsername.setText("");

        txtPassword.setText("");

    }



    //----------------------------------
    // MAIN
    //----------------------------------

    public static void main(
            String[] args){

        new UserView();

    }

}
