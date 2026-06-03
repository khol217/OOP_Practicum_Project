/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.MenuDAO;
import java.util.List;
import model.MenuMakanan;

public class MenuController {

    MenuDAO dao =
            new MenuDAO();


    public boolean tambah(
            MenuMakanan m){

        return dao.insert(m);

    }


    public boolean ubah(
            MenuMakanan m){

        return dao.update(m);

    }


    public boolean hapus(
            int id){

        return dao.delete(id);

    }


    public MenuMakanan cari(
            int id){

        return dao.getById(
                id
        );

    }


    public List<MenuMakanan>
    tampilSemua(){

        return dao.getAll();

    }

}
