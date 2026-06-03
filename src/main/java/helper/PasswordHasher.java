/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;

import java.security.MessageDigest;

public class PasswordHasher {

    public static String
    hashPassword(
            String password){

        try{

            MessageDigest md=

            MessageDigest
            .getInstance(
                    "SHA-256"
            );

            byte[] bytes=

            md.digest(

            password.getBytes()

            );


            StringBuilder sb=
                    new StringBuilder();


            for(byte b:bytes){

                sb.append(

                String.format(
                "%02x",
                b
                )

                );

            }

            return sb.toString();

        }

        catch(Exception e){

            return null;

        }

    }

}
