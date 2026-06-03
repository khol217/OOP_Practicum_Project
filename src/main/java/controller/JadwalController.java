/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.JadwalDAO;
import java.util.List;
import model.JadwalDistribusi;

public class JadwalController {

    JadwalDAO dao=
            new JadwalDAO();


    public boolean tambah(
            JadwalDistribusi j){

        return dao.insert(j);

    }


    public boolean ubah(
            JadwalDistribusi j){

        return dao.update(j);

    }


    public boolean hapus(
            int id){

        return dao.delete(id);

    }


    public JadwalDistribusi
    cari(int id){

        return dao.getById(
                id
        );

    }


    public List<
            JadwalDistribusi>
    tampilSemua(){

        return dao.getAll();

    }

}
