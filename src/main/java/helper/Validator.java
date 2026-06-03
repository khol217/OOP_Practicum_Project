/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;

public class Validator {



    //---------------------------------
    // CEK KOSONG
    //---------------------------------

    public static boolean
    isEmpty(String value){

        return value == null ||

               value.trim()
               .isEmpty();

    }



    //---------------------------------
    // CEK ANGKA
    //---------------------------------

    public static boolean
    isNumber(String value){

        try{

            Integer.parseInt(
                    value
            );

            return true;

        }

        catch(Exception e){

            return false;

        }

    }



    //---------------------------------
    // CEK PASSWORD
    //---------------------------------

    public static boolean
    validPassword(
            String password){

        return password
                .length() >= 6;

    }



    //---------------------------------
    // CEK USERNAME
    //---------------------------------

    public static boolean
    validUsername(
            String username){

        return username
                .length() >= 4;

    }



    //---------------------------------
    // CEK NIS
    //---------------------------------

    public static boolean
    validNIS(String nis){

        return nis.matches(
                "\\d+"
        );

    }



    //---------------------------------
    // CEK EMAIL
    //---------------------------------

    public static boolean
    validEmail(String email){

        return email.matches(

        "^[A-Za-z0-9+_.-]+@(.+)$"

        );

    }

}
