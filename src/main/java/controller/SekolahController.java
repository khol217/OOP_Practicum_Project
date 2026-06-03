/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.SekolahDAO;
import java.util.List;
import model.Sekolah;

public class SekolahController {

    SekolahDAO dao=
            new SekolahDAO();


    public boolean tambah(
            Sekolah s){

        return dao.insert(
                s
        );

    }


    public boolean ubah(
            Sekolah s){

        return dao.update(
                s
        );

    }


    public boolean hapus(
            int id){

        return dao.delete(
                id
        );

    }


    public Sekolah cari(
            int id){

        return dao.getById(
                id
        );

    }


    public List<Sekolah>
    tampilSemua(){

        return dao.getAll();

    }

}
