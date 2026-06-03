/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static Connection conn;

    private static final String URL =
            "jdbc:mysql://localhost:3306/dummy_mbg";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "";



    // ===========================
    // CONNECT DATABASE
    // ===========================

    public static Connection
    getConnection(){

        try{

            if(
                conn == null
                ||

                conn.isClosed()
            ){

                conn =
                DriverManager.getConnection(

                        URL,
                        USER,
                        PASSWORD

                );

                System.out.println(
                        "Koneksi database berhasil"
                );

            }

        }

        catch(SQLException e){

            System.out.println(

            "Koneksi gagal : "
                    +

            e.getMessage()

            );

        }
        

        return conn;

    }
    
    



    // ===========================
    // CLOSE CONNECTION
    // ===========================

    public static void
    closeConnection(){

        try{

            if(
                    conn != null
                    &&

                    !conn.isClosed()
            ){

                conn.close();

                System.out.println(

                "Koneksi ditutup"

                );

            }

        }

        catch(SQLException e){

            System.out.println(

            e.getMessage()

            );

        }

    }

}
