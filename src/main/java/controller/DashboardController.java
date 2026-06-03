/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

public class DashboardController {

    private LaporanController
            laporan =
            new LaporanController();



    //----------------------------------
    // TOTAL SISWA
    //----------------------------------

    public int totalSiswa(){

        return laporan
                .totalSiswa();

    }



    //----------------------------------
    // TOTAL SEKOLAH
    //----------------------------------

    public int totalSekolah(){

        return laporan
                .totalSekolah();

    }



    //----------------------------------
    // TOTAL MENU
    //----------------------------------

    public int totalMenu(){

        return laporan
                .totalMenu();

    }



    //----------------------------------
    // TOTAL DISTRIBUSI
    //----------------------------------

    public int totalDistribusi(){

        return laporan
                .totalDistribusi();

    }



    //----------------------------------
    // TOTAL PETUGAS
    //----------------------------------

    public int totalPetugas(){

        return laporan
                .totalPetugas();

    }



    //----------------------------------
    // DISTRIBUSI SELESAI
    //----------------------------------

    public int distribusiSelesai(){

        return laporan
                .distribusiSelesai();

    }



    //----------------------------------
    // DISTRIBUSI PENDING
    //----------------------------------

    public int distribusiPending(){

        return laporan
                .distribusiPending();

    }



    //----------------------------------
    // TOTAL PENERIMA
    //----------------------------------

    public int totalPenerima(){

        return laporan
                .totalPenerima();

    }

}