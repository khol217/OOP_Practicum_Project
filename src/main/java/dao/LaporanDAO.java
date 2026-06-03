/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LaporanDAO {

    private Connection conn =
            DatabaseConnection
            .getConnection();



    //--------------------------------
    // TOTAL SISWA
    //--------------------------------

    public int totalSiswa(){

        try{

            String sql =
                    "SELECT SUM(jumlah_penerima)" +
"FROM distribusi; ";

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;
    }



    //--------------------------------
    // TOTAL SEKOLAH
    //--------------------------------

    public int totalSekolah(){

        try{

            String sql =
                    "SELECT COUNT(*) "
                    +"FROM sekolah";

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;

    }



    //--------------------------------
    // TOTAL MENU
    //--------------------------------

    public int totalMenu(){

        try{

            String sql =
                    "SELECT COUNT(*) "
                    +"FROM menu_makanan";

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;

    }



    //--------------------------------
    // TOTAL DISTRIBUSI
    //--------------------------------

    public int totalDistribusi(){

        try{

            String sql =
                    "SELECT COUNT(*) "
                    +"FROM distribusi";

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;

    }



    //--------------------------------
    // TOTAL PETUGAS
    //--------------------------------

    public int totalPetugas(){

        try{

            String sql=

            "SELECT COUNT(*) "
            +"FROM users "
            +"WHERE role='PETUGAS'";

            Statement st=
                    conn.createStatement();

            ResultSet rs=
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;
    }



    //--------------------------------
    // DISTRIBUSI SELESAI
    //--------------------------------

    public int distribusiSelesai(){

        try{

            String sql=

            "SELECT COUNT(*) "

            +"FROM distribusi "

            +"WHERE status='SELESAI'";

            Statement st=
                    conn.createStatement();

            ResultSet rs=
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;

    }



    //--------------------------------
    // DISTRIBUSI PENDING
    //--------------------------------

    public int distribusiPending(){

        try{

            String sql=

            "SELECT COUNT(*) "

            +"FROM distribusi "

            +"WHERE status='PENDING'";

            Statement st=
                    conn.createStatement();

            ResultSet rs=
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;

    }



    //--------------------------------
    // TOTAL PENERIMA
    //--------------------------------

    public int totalPenerima(){

        try{

            String sql=

            "SELECT SUM("
            +"jumlah_penerima"
            +") FROM distribusi WHERE status = 'SELESAI'";

            Statement st=
                    conn.createStatement();

            ResultSet rs=
                    st.executeQuery(sql);

            if(rs.next()){

                return rs.getInt(1);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return 0;

    }



    //--------------------------------
    // LAPORAN DISTRIBUSI
    //--------------------------------

    public List<String[]>
    laporanDistribusi(){

        List<String[]>
                list=
                new ArrayList<>();

        try{

           String sql=

"SELECT "

+"j.tanggal,"

+"j.jam,"

+"s.nama_sekolah,"

+"m.nama_menu,"

+"d.jumlah_penerima,"

+"d.status "

+"FROM distribusi d "

+"JOIN jadwal_distribusi j "
+"ON d.id_jadwal=j.id_jadwal "

+"JOIN sekolah s "
+"ON j.id_sekolah=s.id_sekolah "

+"JOIN menu_makanan m "
+"ON d.id_menu=m.id_menu";


            Statement st=
                    conn.createStatement();

            ResultSet rs=
                    st.executeQuery(sql);


            while(rs.next()){

                String[] data={

        rs.getString(
                "tanggal"
        )

        +" "

        +

        rs.getString(
                "jam"
        ),

        rs.getString(
                "nama_sekolah"
        ),

        rs.getString(
                "nama_menu"
        ),

        rs.getString(
                "jumlah_penerima"
        ),

        rs.getString(
                "status"
        )

};

                list.add(data);

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return list;

    }

}
