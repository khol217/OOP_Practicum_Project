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

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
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
    
          JButton btnKembali =
        new JButton("Kembali");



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



        lblId.setBounds(30,30,120,25);
        txtId.setBounds(180,30,200,25);

        lblSekolah.setBounds(30,70,120,25);
        cbSekolah.setBounds(180,70,220,25);

        lblPetugas.setBounds(30,110,120,25);
        cbPetugas.setBounds(180,110,220,25);

        lblTanggal.setBounds(30,150,120,25);
        txtTanggal.setBounds(180,150,220,25);

        lblJam.setBounds(30,190,120,25);
        txtJam.setBounds(180,190,220,25);

        lblStatus.setBounds(30,230,120,25);
        cbStatus.setBounds(180,230,220,25);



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
        // BUTTON
        //---------------------------------

        btnTambah.setBounds(
                500,40,100,30);

        btnUpdate.setBounds(
                620,40,100,30);

        btnDelete.setBounds(
                740,40,100,30);

        btnCari.setBounds(
                500,90,100,30);

        btnClear.setBounds(
                620,90,100,30);


        add(btnTambah);
        add(btnUpdate);

        add(btnDelete);
        add(btnCari);

        add(btnClear);
        
                              btnKembali.setBounds(
 740,90,100,30
);

add(btnKembali);


        //---------------------------------
        // TABLE
        //---------------------------------

        model =
                new DefaultTableModel();

        model.addColumn("ID");

        model.addColumn("Sekolah");

        model.addColumn("Petugas");

        model.addColumn("Tanggal");

        model.addColumn("Jam");

        model.addColumn("Status");


        table.setModel(model);


        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBounds(
                30,
                330,
                900,
                200
        );

        add(scroll);



        //---------------------------------
        // EVENT
        //---------------------------------

        btnTambah.addActionListener(
                e -> tambah());

        btnUpdate.addActionListener(
                e -> update());

        btnDelete.addActionListener(
                e -> hapus());

        btnCari.addActionListener(
                e -> cari());

        btnClear.addActionListener(
                e -> clear());
        
                        btnKembali.addActionListener(e -> {

    new DashboardView();

    dispose();

});



        table.addMouseListener(

        new MouseAdapter(){

            public void mouseClicked(
                    MouseEvent e){

                int row =
                        table.getSelectedRow();

                txtId.setText(

                model.getValueAt(row,0)
                .toString()

                );

                txtTanggal.setText(

                model.getValueAt(row,3)
                .toString()

                );

                txtJam.setText(

                model.getValueAt(row,4)
                .toString()

                );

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
