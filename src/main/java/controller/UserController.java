/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import java.util.List;
import model.User;

public class UserController {

    UserDAO dao =
            new UserDAO();


    public boolean tambah(
            User user){

        return dao.insert(
                user
        );

    }


    public boolean ubah(
            User user){

        return dao.update(
                user
        );

    }


    public boolean hapus(
            int id){

        return dao.delete(
                id
        );

    }


    public User cari(
            int id){

        return dao.getById(
                id
        );

    }


    public List<User>
    tampilSemua(){

        return dao.getAll();

    }

}
