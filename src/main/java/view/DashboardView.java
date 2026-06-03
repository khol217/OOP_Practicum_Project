/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import helper.Session;
import controller.DashboardController;
import model.User;

import javax.swing.*;
import java.awt.*;

public class DashboardView
extends JFrame {

    //--------------------------------
    // CONTROLLER
    //--------------------------------

    DashboardController controller =
            new DashboardController();



    //--------------------------------
    // LABEL DASHBOARD
    //--------------------------------

    JLabel lblTitle;

    JLabel lblSiswa;
    JLabel lblSekolah;
    JLabel lblMenu;
    JLabel lblDistribusi;

    JLabel lblPetugas;
    JLabel lblPending;
    JLabel lblSelesai;
    JLabel lblPenerima;



    //--------------------------------
    // BUTTON MENU
    //--------------------------------

    JButton btnUser;
    JButton btnSekolah;

    JButton btnMenu;
    JButton btnJadwal;
    JButton btnDistribusi;

    JButton btnLaporan;

    JButton btnLogout;



    //--------------------------------
    // CONSTRUCTOR
    //--------------------------------

    public DashboardView(){

        initComponents();
         cekRole();
        loadDashboard();

    }
    
    //----------------------------------
// CEK ROLE
//----------------------------------

private void cekRole(){

    User user =

            Session.getUser();



    //----------------------------------
    // JIKA BUKAN ADMIN
    //----------------------------------

    if(

    !user.getRole()

    .equalsIgnoreCase(
            "ADMIN"
    )

    ){
            //----------------------------------
            // BUAT BUTTON G BISA DITEKEN
           //----------------------------------
        btnUser.setEnabled(false);

    }

}



    //--------------------------------
    // INIT GUI
    //--------------------------------

    private void initComponents(){

        setTitle(
                "Dashboard MBG"
        );

        setSize(
                850,
                600
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(
                null
        );

        setLayout(
                null
        );



        //--------------------------------
        // TITLE
        //--------------------------------

        lblTitle =
        new JLabel(
        "DASHBOARD SISTEM MBG"
        );

        lblTitle.setFont(

        new Font(

        "Arial",

        Font.BOLD,

        22

        )

        );

        lblTitle.setBounds(
                280,
                20,
                350,
                40
        );

        add(lblTitle);



        //--------------------------------
        // CARD STATISTIK
        //--------------------------------

        lblSiswa =
        new JLabel();

        lblSekolah =
        new JLabel();

        lblMenu =
        new JLabel();

        lblDistribusi =
        new JLabel();

        lblPetugas =
        new JLabel();

        lblPending =
        new JLabel();

        lblSelesai =
        new JLabel();

        lblPenerima =
        new JLabel();


        lblSiswa.setBounds(60,100,250,30);
        lblSekolah.setBounds(60,140,250,30);

        lblMenu.setBounds(60,180,250,30);
        lblDistribusi.setBounds(60,220,250,30);

        lblPetugas.setBounds(450,100,250,30);
        lblPending.setBounds(450,140,250,30);

        lblSelesai.setBounds(450,180,250,30);
        lblPenerima.setBounds(450,220,250,30);


        add(lblSiswa);
        add(lblSekolah);

        add(lblMenu);
        add(lblDistribusi);

        add(lblPetugas);
        add(lblPending);

        add(lblSelesai);
        add(lblPenerima);



//--------------------------------
// BUTTON MENU
//--------------------------------

btnUser =
new JButton(
"Kelola User"
);

btnSekolah =
new JButton(
"Kelola Sekolah"
);

btnMenu =
new JButton(
"Kelola Menu"
);

btnJadwal =
new JButton(
"Kelola Jadwal"
);

btnDistribusi =
new JButton(
"Kelola Distribusi"
);

btnLaporan =
new JButton(
"Laporan"
);

btnLogout =
new JButton(
"Logout"
);



//================================
// POSISI BUTTON DIRAPIHKAN
//================================

// BARIS 1
btnUser.setBounds(
        120,
        320,
        170,
        45
);

btnSekolah.setBounds(
        340,
        320,
        170,
        45
);

btnMenu.setBounds(
        560,
        320,
        170,
        45
);


// BARIS 2
btnJadwal.setBounds(
        120,
        390,
        170,
        45
);

btnDistribusi.setBounds(
        340,
        390,
        170,
        45
);

btnLaporan.setBounds(
        560,
        390,
        170,
        45
);


// LOGOUT
btnLogout.setBounds(
        355,
        485,
        130,
        42
);


add(btnUser);
add(btnSekolah);

add(btnMenu);

add(btnJadwal);
add(btnDistribusi);

add(btnLaporan);

add(btnLogout);


//--------------------------------
// ADD BUTTON
//--------------------------------

add(btnUser);

add(btnSekolah);

add(btnMenu);

add(btnJadwal);

add(btnDistribusi);

add(btnLaporan);

add(btnLogout);



        //--------------------------------
        // EVENT BUTTON
        //--------------------------------


        btnLogout.addActionListener(

        e->{

            new LoginView();

            dispose();

        }

        );



btnUser.addActionListener(e -> {

    new UserView();

    dispose();

});



btnSekolah.addActionListener(e -> {

    new SekolahView();

    dispose();

});

btnMenu.addActionListener(e -> {

    new MenuView();

    dispose();

});



btnJadwal.addActionListener(e -> {

    new JadwalView();

    dispose();

});



btnDistribusi.addActionListener(e -> {

    new DistribusiView();

    dispose();

});



btnLaporan.addActionListener(e -> {

    new LaporanView();

    dispose();

});



        setVisible(true);

    }



    //--------------------------------
    // LOAD DASHBOARD
    //--------------------------------

    private void loadDashboard(){

        lblSiswa.setText(

        "Total Siswa : "

        +

        controller.totalSiswa()

        );


        lblSekolah.setText(

        "Total Sekolah : "

        +

        controller.totalSekolah()

        );


        lblMenu.setText(

        "Total Menu : "

        +

        controller.totalMenu()

        );


        lblDistribusi.setText(

        "Total Distribusi : "

        +

        controller.totalDistribusi()

        );


        lblPetugas.setText(

        "Total Petugas : "

        +

        controller.totalPetugas()

        );


        lblPending.setText(

        "Distribusi Pending : "

        +

        controller.distribusiPending()

        );


        lblSelesai.setText(

        "Distribusi Selesai : "

        +

        controller.distribusiSelesai()

        );


        lblPenerima.setText(

        "Total Penerima : "

        +

        controller.totalPenerima()

        );

    }



    //--------------------------------
    // MAIN
    //--------------------------------

    public static void main(
            String[] args){

        new DashboardView();

    }

}