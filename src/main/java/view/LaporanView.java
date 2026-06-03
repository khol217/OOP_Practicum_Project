/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.LaporanController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class LaporanView extends JFrame {

    //-----------------------------------
    // CONTROLLER
    //-----------------------------------

    LaporanController controller =
            new LaporanController();



    //-----------------------------------
    // COMPONENT
    //-----------------------------------

    JLabel lblTitle =
            new JLabel(
            "LAPORAN PROGRAM MBG"
            );

    JLabel lblTotalSiswa =
            new JLabel();

    JLabel lblTotalSekolah =
            new JLabel();

    JLabel lblTotalMenu =
            new JLabel();

    JLabel lblTotalDistribusi =
            new JLabel();

    JLabel lblTotalPetugas =
            new JLabel();

    JLabel lblPenerima =
            new JLabel();

    JLabel lblSelesai =
            new JLabel();

    JLabel lblPending =
            new JLabel();



    JButton btnRefresh =
            new JButton(
            "Refresh"
            );

    JButton btnKembali =
        new JButton("Kembali");

    JTable table =
            new JTable();

    DefaultTableModel model;



    //-----------------------------------
    // CONSTRUCTOR
    //-----------------------------------

    public LaporanView(){

        initComponents();

        loadStatistik();

        loadTable();

    }



    //-----------------------------------
    // GUI
    //-----------------------------------

    void initComponents(){

        setTitle(
                "Laporan MBG"
        );

        setSize(
                1100,
                650
        );

        setLocationRelativeTo(
                null
        );

        setLayout(null);



        //-----------------------------------
        // TITLE
        //-----------------------------------

        lblTitle.setBounds(
                450,
                20,
                300,
                30
        );

        add(lblTitle);



        //-----------------------------------
        // LABEL
        //-----------------------------------

        lblTotalSiswa.setBounds(
                50,70,250,25);

        lblTotalSekolah.setBounds(
                50,100,250,25);

        lblTotalMenu.setBounds(
                50,130,250,25);

        lblTotalDistribusi.setBounds(
                50,160,250,25);



        lblTotalPetugas.setBounds(
                350,70,250,25);

        lblPenerima.setBounds(
                350,100,250,25);

        lblSelesai.setBounds(
                350,130,250,25);

        lblPending.setBounds(
                350,160,250,25);



        add(lblTotalSiswa);
        add(lblTotalSekolah);

        add(lblTotalMenu);
        add(lblTotalDistribusi);

        add(lblTotalPetugas);
        add(lblPenerima);

        add(lblSelesai);
        add(lblPending);



        //-----------------------------------
        // BUTTON
        //-----------------------------------

        btnRefresh.setBounds(
                850,
                80,
                100,
                35
        );



        add(btnRefresh);


        btnKembali.setBounds(
        850,
        180,
        100,
        35
);

add(btnKembali);


        //-----------------------------------
        // TABLE
        //-----------------------------------

        model =
                new DefaultTableModel();

        model.addColumn("Tanggal");

        model.addColumn("Sekolah");

        model.addColumn("Menu");

        model.addColumn("Jumlah");

        model.addColumn("Status");


        table.setModel(
                model
        );


        JScrollPane scroll =
                new JScrollPane(
                        table
                );

        scroll.setBounds(
                40,
                240,
                980,
                280
        );

        add(scroll);



        //-----------------------------------
        // EVENT
        //-----------------------------------

        btnRefresh
        .addActionListener(

        e->{

            loadStatistik();

            loadTable();

        }

        );

        
        btnKembali.addActionListener(

e->{

    new DashboardView();

    dispose();

}

);


        setVisible(true);

    }



    //-----------------------------------
    // LOAD STATISTIK
    //-----------------------------------

    void loadStatistik(){

        lblTotalSiswa.setText(

        "Total Siswa : "

        +

        controller.totalSiswa()

        );


        lblTotalSekolah.setText(

        "Total Sekolah : "

        +

        controller.totalSekolah()

        );


        lblTotalMenu.setText(

        "Total Menu : "

        +

        controller.totalMenu()

        );


        lblTotalDistribusi.setText(

        "Total Distribusi : "

        +

        controller.totalDistribusi()

        );


        lblTotalPetugas.setText(

        "Total Petugas : "

        +

        controller.totalPetugas()

        );


        lblPenerima.setText(

        "Total Penerima : "

        +

        controller.totalPenerima()

        );


        lblSelesai.setText(

        "Distribusi Selesai : "

        +

        controller.distribusiSelesai()

        );


        lblPending.setText(

        "Distribusi Pending : "

        +

        controller.distribusiPending()

        );

    }



    //-----------------------------------
    // LOAD TABLE
    //-----------------------------------

    void loadTable(){

        model.setRowCount(0);


        List<String[]>
        data=

        controller
        .laporanDistribusi();



        for(

        String[] row
        : data

        ){

            model.addRow(row);

        }

    }



    //-----------------------------------
    // MAIN
    //-----------------------------------

    public static void main(
            String[] args){

        new LaporanView();

    }

}