    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConnection;
import interfacecrud.CrudInterface;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Distribusi;
import model.JadwalDistribusi;
import model.MenuMakanan;

public class DistribusiDAO
implements CrudInterface<
        Distribusi,
        Integer>{

    private Connection conn =
            DatabaseConnection
            .getConnection();



    //----------------------------------
    // INSERT
    //----------------------------------

    @Override
    public boolean insert(
            Distribusi d){

        try{

            String sql=

            "INSERT INTO distribusi "

            +"(id_jadwal,"
            +"id_menu,"
            +"jumlah_penerima,"
            +"status,"
            +"keterangan)"

            +" VALUES(?,?,?,?,?)";


            PreparedStatement ps=
                    conn.prepareStatement(sql);


            ps.setInt(

                    1,

                    d.getJadwal()
                    .getIdJadwal()

            );


            ps.setInt(

                    2,

                    d.getMenu()
                    .getIdMenu()

            );


            ps.setInt(

                    3,

                    d.getJumlahPenerima()

            );


            ps.setString(

                    4,

                    d.getStatus()

            );


            ps.setString(

                    5,

                    d.getKeterangan()

            );


            return
            ps.executeUpdate()>0;

        }

        catch(Exception e){

            System.out.println(

                    e.getMessage()

            );

        }

        return false;

    }




    //----------------------------------
    // UPDATE
    //----------------------------------

    @Override
    public boolean update(
            Distribusi d){

        try{

            String sql=

            "UPDATE distribusi SET "

            +"id_jadwal=?,"

            +"id_menu=?,"

            +"jumlah_penerima=?,"

            +"status=?,"

            +"keterangan=? "

            +"WHERE id_distribusi=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);


            ps.setInt(

                    1,

                    d.getJadwal()
                    .getIdJadwal()

            );


            ps.setInt(

                    2,

                    d.getMenu()
                    .getIdMenu()

            );


            ps.setInt(

                    3,

                    d.getJumlahPenerima()

            );


            ps.setString(

                    4,

                    d.getStatus()

            );


            ps.setString(

                    5,

                    d.getKeterangan()

            );


            ps.setInt(

                    6,

                    d.getIdDistribusi()

            );


            return
            ps.executeUpdate()>0;

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );
        }

        return false;

    }




    //----------------------------------
    // DELETE
    //----------------------------------

    @Override
    public boolean delete(
            Integer id){

        try{

            String sql=

            "DELETE FROM distribusi "

            +"WHERE id_distribusi=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );

            return
            ps.executeUpdate()>0;

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );
        }

        return false;

    }




    //----------------------------------
    // GET BY ID
    //----------------------------------

    @Override
    public Distribusi getById(
            Integer id){

        Distribusi distribusi=
                null;

        try{

            String sql=

            "SELECT * "

            +"FROM distribusi "

            +"WHERE id_distribusi=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );


            ResultSet rs=
                    ps.executeQuery();


            if(rs.next()){

                distribusi=
                        new Distribusi();


                distribusi
                .setIdDistribusi(

                        rs.getInt(
                                "id_distribusi"
                        )

                );


                JadwalDistribusi j=
                        new JadwalDistribusi();

                j.setIdJadwal(

                        rs.getInt(
                                "id_jadwal"
                        )

                );

                distribusi
                .setJadwal(j);



                MenuMakanan m=
                        new MenuMakanan();

                m.setIdMenu(

                        rs.getInt(
                                "id_menu"
                        )

                );

                distribusi
                .setMenu(m);



                distribusi
                .setJumlahPenerima(

                        rs.getInt(
                                "jumlah_penerima"
                        )

                );


                distribusi
                .setStatus(

                        rs.getString(
                                "status"
                        )

                );


                distribusi
                .setKeterangan(

                        rs.getString(
                                "keterangan"
                        )

                );

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );
        }

        return distribusi;

    }




    //----------------------------------
    // GET ALL
    //----------------------------------

@Override
public List<Distribusi> getAll(){

    List<Distribusi> list =
            new ArrayList<>();

    try{

        String sql =

        "SELECT d.*, " +

        "m.nama_menu, " +

        "j.tanggal, " +
        "j.jam " +

        "FROM distribusi d " +

        "JOIN menu_makanan m " +
        "ON d.id_menu = m.id_menu " +

        "JOIN jadwal_distribusi j " +
        "ON d.id_jadwal = j.id_jadwal";


        Statement st =
                conn.createStatement();

        ResultSet rs =
                st.executeQuery(sql);


        while(rs.next()){

            Distribusi d =
                    new Distribusi();

            //----------------------------------
            // ID DISTRIBUSI
            //----------------------------------

            d.setIdDistribusi(

                    rs.getInt(
                            "id_distribusi"
                    )

            );


            //----------------------------------
            // JADWAL
            //----------------------------------

            JadwalDistribusi j =
                    new JadwalDistribusi();

            j.setIdJadwal(

                    rs.getInt(
                            "id_jadwal"
                    )

            );

            j.setTanggal(

                    rs.getDate(
                            "tanggal"
                    ).toLocalDate()

            );

            j.setJam(

                    rs.getTime(
                            "jam"
                    ).toLocalTime()

            );

            d.setJadwal(j);


            //----------------------------------
            // MENU
            //----------------------------------

            MenuMakanan m =
                    new MenuMakanan();

            m.setIdMenu(

                    rs.getInt(
                            "id_menu"
                    )

            );

            m.setNamaMenu(

                    rs.getString(
                            "nama_menu"
                    )

            );

            d.setMenu(m);


            //----------------------------------
            // DATA LAIN
            //----------------------------------

            d.setJumlahPenerima(

                    rs.getInt(
                            "jumlah_penerima"
                    )

            );

            d.setStatus(

                    rs.getString(
                            "status"
                    )

            );

            d.setKeterangan(

                    rs.getString(
                            "keterangan"
                    )

            );


            list.add(d);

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
