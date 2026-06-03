/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import helper.PasswordHasher;
import java.util.List;
import model.User;

public class LoginController {

    private UserDAO dao =
            new UserDAO();


    //----------------------------------
    // LOGIN
    //----------------------------------

public User login(
        String username,
        String password){

    List<User> users =
            dao.getAll();

    System.out.println(
    "Jumlah user: "
    + users.size()
    );

    String hashed =
            PasswordHasher
            .hashPassword(password);

    System.out.println(
    "Input username: "
    + username
    );

    System.out.println(
    "Input password hash: "
    + hashed
    );


    for(User u : users){

        System.out.println(
        "DB username: "
        + u.getUsername()
        );

        System.out.println(
        "DB password: "
        + u.getPassword()
        );


        if(

        u.getUsername()
        .equals(username)

        &&

        u.getPassword()
        .equals(hashed)

        ){

            System.out.println(
            "LOGIN BERHASIL"
            );

            return u;

        }

    }

    System.out.println(
    "LOGIN GAGAL"
    );

    return null;
}




    //----------------------------------
    // ROLE ADMIN
    //----------------------------------

    public boolean isAdmin(
            User user){

        return

        user.getRole()

        .equalsIgnoreCase(
                "ADMIN"
        );

    }




    //----------------------------------
    // ROLE PETUGAS
    //----------------------------------

    public boolean isPetugas(
            User user){

        return

        user.getRole()

        .equalsIgnoreCase(
                "PETUGAS"
        );

    }
    
    

}
