/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.JadwalController;
import controller.SekolahController;
import controller.UserController;
import java.awt.HeadlessException;

import model.JadwalDistribusi;
import model.Sekolah;
import model.User;
import helper.UIHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.List;

public class JadwalView extends JFrame{

    //---------------------------------
    // CONTROLLER
    //---------------------------------

    JadwalController jadwalController =
            new JadwalController();

    SekolahController sekolahController =
            new SekolahController();

    UserController userController =
            new UserController();



    //---------------------------------
    // COMPONENT
    //---------------------------------

    JLabel lblId =
            new JLabel("ID Jadwal");

    JLabel lblSekolah =
            new JLabel("Sekolah");

    JLabel lblPetugas =
            new JLabel("Petugas");

    JLabel lblTanggal =
            new JLabel("Tanggal");

    JLabel lblJam =
            new JLabel("Jam");

    JLabel lblStatus =
            new JLabel("Status");



    JTextField txtId =
            new JTextField();

    JTextField txtTanggal =
            new JTextField();
    // yyyy-mm-dd

    JTextField txtJam =
            new JTextField();
    // HH:mm



    JComboBox<Sekolah>
            cbSekolah =
            new JComboBox<>();



    JComboBox<User>
            cbPetugas =
            new JComboBox<>();



    JComboBox<String>
            cbStatus =

            new JComboBox<>(

            new String[]{

            "PENDING",

            "SELESAI"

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



    //---------------------------------
    // CONSTRUCTOR
    //---------------------------------

    public JadwalView(){

        initComponents();

        loadSekolah();

        loadPetugas();

        loadTable();

    }



    //---------------------------------
    // GUI
    //---------------------------------

    void initComponents(){

        setTitle(
                "Kelola Jadwal"
        );

        setSize(
                1000,
                600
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
                "KELOLA JADWAL DISTRIBUSI",
                "Mengatur dan memantau jadwal pengiriman makanan ke sekolah penerima",
                1000,
                this,
                new DashboardView()
        );
        add(headerPanel);

        //---------------------------------
        // INPUT (SHIFTED y BY +70)
        //---------------------------------
        lblId.setFont(UIHelper.FONT_LABEL);
        lblId.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblId.setBounds(30, 100, 120, 25);

        txtId.setFont(UIHelper.FONT_FIELD);
        txtId.setBounds(180, 100, 200, 28);

        lblSekolah.setFont(UIHelper.FONT_LABEL);
        lblSekolah.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblSekolah.setBounds(30, 140, 120, 25);

        cbSekolah.setFont(UIHelper.FONT_FIELD);
        cbSekolah.setBounds(180, 140, 220, 28);

        lblPetugas.setFont(UIHelper.FONT_LABEL);
        lblPetugas.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblPetugas.setBounds(30, 180, 120, 25);

        cbPetugas.setFont(UIHelper.FONT_FIELD);
        cbPetugas.setBounds(180, 180, 220, 28);

        lblTanggal.setFont(UIHelper.FONT_LABEL);
        lblTanggal.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblTanggal.setBounds(30, 220, 120, 25);

        txtTanggal.setFont(UIHelper.FONT_FIELD);
        txtTanggal.setBounds(180, 220, 220, 28);

        lblJam.setFont(UIHelper.FONT_LABEL);
        lblJam.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblJam.setBounds(30, 260, 120, 25);

        txtJam.setFont(UIHelper.FONT_FIELD);
        txtJam.setBounds(180, 260, 220, 28);

        lblStatus.setFont(UIHelper.FONT_LABEL);
        lblStatus.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblStatus.setBounds(30, 300, 120, 25);

        cbStatus.setFont(UIHelper.FONT_FIELD);
        cbStatus.setBounds(180, 300, 220, 28);

        add(lblId);
        add(txtId);
        add(lblSekolah);
        add(cbSekolah);
        add(lblPetugas);
        add(cbPetugas);
        add(lblTanggal);
        add(txtTanggal);
        add(lblJam);
        add(txtJam);
        add(lblStatus);
        add(cbStatus);

        //---------------------------------
        // BUTTONS (SHIFTED y BY +70, STYLED)
        //---------------------------------
        UIHelper.styleButton(btnTambah, true);
        UIHelper.styleButton(btnUpdate, false);
        UIHelper.styleButton(btnDelete, false);
        UIHelper.styleButton(btnCari, false);
        UIHelper.styleButton(btnClear, false);

        btnTambah.setBounds(500, 110, 100, 32);
        btnUpdate.setBounds(620, 110, 100, 32);
        btnDelete.setBounds(740, 110, 100, 32);
        btnCari.setBounds(500, 160, 100, 32);
        btnClear.setBounds(620, 160, 100, 32);

        add(btnTambah);
        add(btnUpdate);
        add(btnDelete);
        add(btnCari);
        add(btnClear);

        //---------------------------------
        // TABLE
        //---------------------------------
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
        scroll.setBounds(30, 390, 940, 160);
        add(scroll);

        //---------------------------------
        // EVENT
        //---------------------------------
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
                txtTanggal.setText(model.getValueAt(row,3).toString());
                txtJam.setText(model.getValueAt(row,4).toString());
            }
        });

        setVisible(true);

    }



    //---------------------------------
    // LOAD COMBOBOX
    //---------------------------------

    void loadSekolah(){

        cbSekolah.removeAllItems();

        List<Sekolah>
        list=

        sekolahController
        .tampilSemua();


        for(Sekolah s:list){

            cbSekolah.addItem(s);

        }

    }



void loadPetugas(){

    cbPetugas.removeAllItems();

    List<User>
    list=

    userController
    .tampilSemua();



    for(User u:list){

        //---------------------------------
        // HANYA ROLE PETUGAS
        //---------------------------------

        if(

        u.getRole()
        .equalsIgnoreCase(
                "PETUGAS"
        )

        ){

            cbPetugas.addItem(u);

        }

    }

}



    //---------------------------------
    // LOAD TABLE
    //---------------------------------

    void loadTable(){

        model.setRowCount(0);

        List<JadwalDistribusi>
        list=

        jadwalController
        .tampilSemua();


        for(JadwalDistribusi j:list){

            model.addRow(

            new Object[]{

            j.getIdJadwal(),

            j.getSekolah()
            .getNamaSekolah(),

            j.getPetugas()
            .getNama(),

            j.getTanggal(),

            j.getJam(),

            j.getStatus()

            });

        }

    }



    //---------------------------------
    // INSERT
    //---------------------------------

   void tambah(){

    try{

        JadwalDistribusi j =
                new JadwalDistribusi();



        //---------------------------------
        // SEKOLAH
        //---------------------------------

        j.setSekolah(

        (Sekolah)

        cbSekolah.getSelectedItem()

        );



        //---------------------------------
        // PETUGAS
        //---------------------------------

        j.setPetugas(

        (User)

        cbPetugas.getSelectedItem()

        );



        //---------------------------------
        // TANGGAL
        //---------------------------------

        j.setTanggal(

        LocalDate.parse(

        txtTanggal.getText()

        )

        );



        //---------------------------------
        // JAM
        //---------------------------------

        j.setJam(

        LocalTime.parse(

        txtJam.getText()

        )

        );



        //---------------------------------
        // STATUS
        //---------------------------------

        j.setStatus(

        cbStatus
        .getSelectedItem()
        .toString()

        );



        //---------------------------------
        // INSERT
        //---------------------------------

        boolean berhasil =

                jadwalController
                .tambah(j);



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

    }

    catch(HeadlessException e){

        JOptionPane.showMessageDialog(

                this,

                "Error : "
                +e.getMessage()

        );

    }

}



    //---------------------------------
    // UPDATE
    //---------------------------------

   void update(){

    try{

        JadwalDistribusi j =
                new JadwalDistribusi();



        j.setIdJadwal(

        Integer.parseInt(
                txtId.getText())

        );



        j.setSekolah(

        (Sekolah)
        cbSekolah.getSelectedItem()

        );



        j.setPetugas(

        (User)
        cbPetugas.getSelectedItem()

        );



        j.setTanggal(

        LocalDate.parse(
                txtTanggal.getText())

        );



        j.setJam(

        LocalTime.parse(
                txtJam.getText())

        );



        j.setStatus(

        cbStatus
        .getSelectedItem()
        .toString()

        );



        boolean berhasil =

                jadwalController
                .ubah(j);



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

    }

    catch(HeadlessException | NumberFormatException e){

        JOptionPane.showMessageDialog(

                this,

                "Error : "
                +e.getMessage()

        );

    }

}



    //---------------------------------
    // DELETE
    //---------------------------------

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

                    jadwalController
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



    //---------------------------------
    // SEARCH
    //---------------------------------

    void cari(){

    try{

        JadwalDistribusi j=

        jadwalController
        .cari(

        Integer.parseInt(
                txtId.getText())

        );



        if(j!=null){

            //---------------------------------
            // TANGGAL
            //---------------------------------

            txtTanggal.setText(

            j.getTanggal()
            .toString()

            );



            //---------------------------------
            // JAM
            //---------------------------------

            txtJam.setText(

            j.getJam()
            .toString()

            );



            //---------------------------------
            // STATUS
            //---------------------------------

            cbStatus.setSelectedItem(

                    j.getStatus()

            );



            //---------------------------------
            // SEKOLAH
            //---------------------------------

            for(

                int i=0;

                i<cbSekolah.getItemCount();

                i++

            ){

                Sekolah s =

                        cbSekolah
                        .getItemAt(i);



                if(

                s.getIdSekolah()

                ==

                j.getSekolah()
                .getIdSekolah()

                ){

                    cbSekolah
                    .setSelectedIndex(i);

                    break;

                }

            }



            //---------------------------------
            // PETUGAS
            //---------------------------------

            for(

                int i=0;

                i<cbPetugas.getItemCount();

                i++

            ){

                User u =

                        cbPetugas
                        .getItemAt(i);



                if(

                u.getIdUser()

                ==

                j.getPetugas()
                .getIdUser()

                ){

                    cbPetugas
                    .setSelectedIndex(i);

                    break;

                }

            }

        }

        else{

            JOptionPane.showMessageDialog(

                    this,

                    "Data tidak ditemukan"

            );

        }

    }

    catch(HeadlessException | NumberFormatException e){

        JOptionPane.showMessageDialog(

                this,

                "Error : "
                +e.getMessage()

        );

    }

}



    //---------------------------------
    // CLEAR
    //---------------------------------

    void clear(){

        txtId.setText("");

        txtTanggal.setText("");

        txtJam.setText("");

    }



    //---------------------------------
    // MAIN
    //---------------------------------

    public static void main(
            String[] args){

        new JadwalView();

    }

}
