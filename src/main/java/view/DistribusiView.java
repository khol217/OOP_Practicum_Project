/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.DistribusiController;
import controller.JadwalController;
import controller.MenuController;

import model.Distribusi;
import model.JadwalDistribusi;
import model.MenuMakanan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.util.List;

public class DistribusiView
extends JFrame{

    //----------------------------------
    // CONTROLLER
    //----------------------------------

    DistribusiController controller =
            new DistribusiController();

    JadwalController jadwalController =
            new JadwalController();

    MenuController menuController =
            new MenuController();



    //----------------------------------
    // COMPONENT
    //----------------------------------

    JLabel lblId =
            new JLabel("ID");

    JLabel lblJadwal =
            new JLabel("Jadwal");

    JLabel lblMenu =
            new JLabel("Menu");

    JLabel lblJumlah =
            new JLabel("Jumlah");

    JLabel lblStatus =
            new JLabel("Status");

    JLabel lblKet =
            new JLabel("Keterangan");



    JTextField txtId =
            new JTextField();

    JTextField txtJumlah =
            new JTextField();



    JTextArea txtKet =
            new JTextArea();



    JComboBox<JadwalDistribusi>
            cbJadwal=
            new JComboBox<>();



    JComboBox<MenuMakanan>
            cbMenu=
            new JComboBox<>();



    JComboBox<String>
            cbStatus=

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



    //----------------------------------
    // CONSTRUCTOR
    //----------------------------------

    public DistribusiView(){

        initComponents();

        loadJadwal();

        loadMenu();

        loadTable();

    }



    //----------------------------------
    // GUI
    //----------------------------------

    void initComponents(){

        setTitle(
                "Kelola Distribusi"
        );

        setSize(
                1000,
                600
        );

        setLocationRelativeTo(
                null
        );

        setLayout(null);



        //----------------------------------
        // INPUT
        //----------------------------------

        lblId.setBounds(
                30,30,100,25);

        txtId.setBounds(
                170,30,200,25);



        lblJadwal.setBounds(
                30,70,100,25);

        cbJadwal.setBounds(
                170,70,250,25);



        lblMenu.setBounds(
                30,110,100,25);

        cbMenu.setBounds(
                170,110,250,25);



        lblJumlah.setBounds(
                30,150,120,25);

        txtJumlah.setBounds(
                170,150,200,25);



        lblStatus.setBounds(
                30,190,100,25);

        cbStatus.setBounds(
                170,190,200,25);



        lblKet.setBounds(
                30,230,100,25);


        JScrollPane ketScroll =
                new JScrollPane(
                        txtKet
                );

        ketScroll.setBounds(
                170,
                230,
                250,
                80
        );



        add(lblId);
        add(txtId);

        add(lblJadwal);
        add(cbJadwal);

        add(lblMenu);
        add(cbMenu);

        add(lblJumlah);
        add(txtJumlah);

        add(lblStatus);
        add(cbStatus);

        add(lblKet);
        add(ketScroll);



        //----------------------------------
        // BUTTON
        //----------------------------------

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



        //----------------------------------
        // TABLE
        //----------------------------------

        model=
        new DefaultTableModel();

        model.addColumn("ID");

        model.addColumn("Jadwal");

        model.addColumn("Menu");

        model.addColumn("Jumlah");

        model.addColumn("Status");

        model.addColumn("Keterangan");


        table.setModel(model);


        JScrollPane scroll=
                new JScrollPane(
                        table
                );

        scroll.setBounds(
                30,
                360,
                900,
                170
        );

        add(scroll);



        //----------------------------------
        // EVENT
        //----------------------------------

        btnTambah
        .addActionListener(
                e->tambah()
        );

        btnUpdate
        .addActionListener(
                e->update()
        );

        btnDelete
        .addActionListener(
                e->hapus()
        );

        btnCari
        .addActionListener(
                e->cari()
        );

        btnClear
        .addActionListener(
                e->clear()
        );
        
                                btnKembali.addActionListener(e -> {

    new DashboardView();

    dispose();

});



        table.addMouseListener(

        new MouseAdapter(){

            public void mouseClicked(
                    MouseEvent e){

                int row=
                table.getSelectedRow();

                txtId.setText(

                model.getValueAt(
                        row,
                        0
                ).toString()

                );

            }

        }

        );


        setVisible(true);

    }



    //----------------------------------
    // LOAD COMBO
    //----------------------------------

    void loadJadwal(){

        cbJadwal.removeAllItems();


        List<JadwalDistribusi>
        list=

        jadwalController
        .tampilSemua();


        for(

        JadwalDistribusi j
        : list

        ){

            cbJadwal.addItem(j);

        }

    }



    void loadMenu(){

        cbMenu.removeAllItems();


        List<MenuMakanan>
        list=

        menuController
        .tampilSemua();


        for(

        MenuMakanan m
        : list

        ){

            cbMenu.addItem(m);

        }

    }



    //----------------------------------
    // LOAD TABLE
    //----------------------------------

    void loadTable(){

        model.setRowCount(0);


        List<Distribusi>
        list=

        controller
        .tampilSemua();


        for(

        Distribusi d
        : list

        ){

            model.addRow(

            new Object[]{

            d.getIdDistribusi(),

            d.getJadwal()
            .getIdJadwal(),

            d.getMenu()
            .getNamaMenu(),

            d.getJumlahPenerima(),

            d.getStatus(),

            d.getKeterangan()

            }

            );

        }

    }



    //----------------------------------
    // INSERT
    //----------------------------------

    void tambah(){

        Distribusi d=
                new Distribusi();


        d.setJadwal(

        (JadwalDistribusi)

        cbJadwal
        .getSelectedItem()

        );


        d.setMenu(

        (MenuMakanan)

        cbMenu
        .getSelectedItem()

        );


        d.setJumlahPenerima(

        Integer.parseInt(

        txtJumlah.getText()

        )

        );


        d.setStatus(

        cbStatus
        .getSelectedItem()
        .toString()

        );


        d.setKeterangan(
                txtKet.getText()
        );


       
          boolean berhasil =

                controller.tambah(d);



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

        Distribusi d=
                new Distribusi();


        d.setIdDistribusi(

        Integer.parseInt(

        txtId.getText()

        )

        );


        d.setJadwal(
        (JadwalDistribusi)

        cbJadwal
        .getSelectedItem()

        );


        d.setMenu(
        (MenuMakanan)

        cbMenu
        .getSelectedItem()

        );


        d.setJumlahPenerima(

        Integer.parseInt(
        txtJumlah.getText()
        )

        );


        d.setStatus(

        cbStatus
        .getSelectedItem()
        .toString()

        );


        d.setKeterangan(
                txtKet.getText()
        );


        controller.ubah(d);
         boolean berhasil =

              controller.ubah(d);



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
    // SEARCH
    //----------------------------------

    void cari(){

    try{

        Distribusi d =

                controller.cari(

                Integer.parseInt(
                        txtId.getText()
                )

                );


        if(d != null){

            //----------------------------------
            // JUMLAH
            //----------------------------------

            txtJumlah.setText(

                    String.valueOf(

                    d.getJumlahPenerima()

                    )

            );


            //----------------------------------
            // KETERANGAN
            //----------------------------------

            txtKet.setText(

                    d.getKeterangan()

            );


            //----------------------------------
            // STATUS
            //----------------------------------

            cbStatus.setSelectedItem(

                    d.getStatus()

            );


            //----------------------------------
            // COMBO JADWAL
            //----------------------------------

            for(

                int i = 0;

                i < cbJadwal.getItemCount();

                i++

            ){

                JadwalDistribusi j =

                        cbJadwal.getItemAt(i);


                if(

                j.getIdJadwal()

                ==

                d.getJadwal()
                .getIdJadwal()

                ){

                    cbJadwal
                    .setSelectedIndex(i);

                    break;

                }

            }


            //----------------------------------
            // COMBO MENU
            //----------------------------------

            for(

                int i = 0;

                i < cbMenu.getItemCount();

                i++

            ){

                MenuMakanan m =

                        cbMenu.getItemAt(i);


                if(

                m.getIdMenu()

                ==

                d.getMenu()
                .getIdMenu()

                ){

                    cbMenu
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

    catch(Exception e){

        JOptionPane.showMessageDialog(

                this,

                "Error : "
                + e.getMessage()

        );

    }

}



    //----------------------------------
    // CLEAR
    //----------------------------------

    void clear(){

        txtId.setText("");

        txtJumlah.setText("");

        txtKet.setText("");

    }



    //----------------------------------
    // MAIN
    //----------------------------------

    public static void main(
            String[] args){

        new DistribusiView();

    }

}
