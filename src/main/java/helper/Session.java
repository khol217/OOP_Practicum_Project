/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;

import model.User;

public class Session {

    private static User userLogin;



    //----------------------------------
    // SET USER LOGIN
    //----------------------------------

    public static void setUser(
            User user){

        userLogin = user;

    }



    //----------------------------------
    // GET USER LOGIN
    //----------------------------------

    public static User getUser(){

        return userLogin;

    }



    //----------------------------------
    // LOGOUT
    //----------------------------------

    public static void logout(){

        userLogin = null;

    }

}