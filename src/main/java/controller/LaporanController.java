/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.LaporanDAO;
import java.util.List;

public class LaporanController {

    LaporanDAO dao =
            new LaporanDAO();



    public int totalSiswa(){

        return dao.totalSiswa();

    }


    public int totalSekolah(){

        return dao.totalSekolah();

    }


    public int totalMenu(){

        return dao.totalMenu();

    }


    public int totalDistribusi(){

        return dao.totalDistribusi();

    }


    public int totalPetugas(){

        return dao.totalPetugas();

    }


    public int distribusiSelesai(){

        return dao.distribusiSelesai();

    }


    public int distribusiPending(){

        return dao.distribusiPending();

    }


    public int totalPenerima(){

        return dao.totalPenerima();

    }


    public List<String[]>
    laporanDistribusi(){

        return dao
                .laporanDistribusi();

    }

}
