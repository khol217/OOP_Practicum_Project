/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.DistribusiDAO;
import java.util.List;
import model.Distribusi;

public class DistribusiController {

    DistribusiDAO dao =
            new DistribusiDAO();


    public boolean tambah(
            Distribusi d){

        return dao.insert(d);

    }


    public boolean ubah(
            Distribusi d){

        return dao.update(d);

    }


    public boolean hapus(
            int id){

        return dao.delete(
                id
        );

    }


    public Distribusi cari(
            int id){

        return dao.getById(
                id
        );

    }


    public List<Distribusi>
    tampilSemua(){

        return dao.getAll();

    }

}
