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

import model.JadwalDistribusi;
import model.Sekolah;
import model.User;

public class JadwalDAO
implements CrudInterface<
        JadwalDistribusi,
        Integer>{

    Connection conn =
            DatabaseConnection
            .getConnection();



    //----------------------------------
    // GET ALL
    //----------------------------------

    @Override
public List<JadwalDistribusi>
getAll(){

    List<JadwalDistribusi>
            list=
            new ArrayList<>();

    try{

        String sql=

        "SELECT jd.*, "

        +"s.nama_sekolah, "

        +"u.nama "

        +"FROM jadwal_distribusi jd "

        +"JOIN sekolah s "

        +"ON jd.id_sekolah=s.id_sekolah "

        +"JOIN users u "

        +"ON jd.id_petugas=u.id_user";


        Statement st=
                conn.createStatement();

        ResultSet rs=
                st.executeQuery(sql);



        while(rs.next()){

            JadwalDistribusi j=
                    new JadwalDistribusi();



            //----------------------------------
            // ID JADWAL
            //----------------------------------

            j.setIdJadwal(

                    rs.getInt(
                            "id_jadwal"
                    )

            );



            //----------------------------------
            // SEKOLAH
            //----------------------------------

            Sekolah s=
                    new Sekolah();

            s.setIdSekolah(

                    rs.getInt(
                            "id_sekolah"
                    )

            );

            s.setNamaSekolah(

                    rs.getString(
                            "nama_sekolah"
                    )

            );

            j.setSekolah(s);



            //----------------------------------
            // PETUGAS
            //----------------------------------

            User u=
                    new User();

            u.setIdUser(

                    rs.getInt(
                            "id_petugas"
                    )

            );

            u.setNama(

                    rs.getString(
                            "nama"
                    )

            );

            j.setPetugas(u);



            //----------------------------------
            // TANGGAL
            //----------------------------------

            j.setTanggal(

                    rs.getDate(
                            "tanggal"
                    ).toLocalDate()

            );



            //----------------------------------
            // JAM
            //----------------------------------

            j.setJam(

                    rs.getTime(
                            "jam"
                    ).toLocalTime()

            );



            //----------------------------------
            // STATUS
            //----------------------------------

            j.setStatus(

                    rs.getString(
                            "status"
                    )

            );



            list.add(j);

        }

    }

    catch(SQLException e){

        System.out.println(
                e.getMessage()
        );

    }

    return list;

}
    
    //----------------------------------
    // INSERT
    //----------------------------------

    @Override
    public boolean insert(
            JadwalDistribusi j){

        try{

            String sql=

            "INSERT INTO jadwal_distribusi "

            +"(id_sekolah,"
            +"id_petugas,"
            +"tanggal,"
            +"jam,"
            +"status)"

            +" VALUES(?,?,?,?,?)";


            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    j.getSekolah()
                    .getIdSekolah()
            );

            ps.setInt(
                    2,
                    j.getPetugas()
                    .getIdUser()
            );

            ps.setDate(
                    3,
                    Date.valueOf(
                            j.getTanggal()
                    )
            );

            ps.setTime(
                    4,
                    Time.valueOf(
                            j.getJam()
                    )
            );

            ps.setString(
                    5,
                    j.getStatus()
            );

            return ps.executeUpdate()>0;

        }

        catch(SQLException e){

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
            JadwalDistribusi j){

        try{

            String sql=

            "UPDATE jadwal_distribusi SET "

            +"id_sekolah=?,"

            +"id_petugas=?,"

            +"tanggal=?,"

            +"jam=?,"

            +"status=? "

            +"WHERE id_jadwal=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    j.getSekolah()
                    .getIdSekolah()
            );

            ps.setInt(
                    2,
                    j.getPetugas()
                    .getIdUser()
            );

            ps.setDate(
                    3,
                    Date.valueOf(
                            j.getTanggal()
                    )
            );

            ps.setTime(
                    4,
                    Time.valueOf(
                            j.getJam()
                    )
            );

            ps.setString(
                    5,
                    j.getStatus()
            );

            ps.setInt(
                    6,
                    j.getIdJadwal()
            );

            return ps.executeUpdate()>0;

        }

        catch(SQLException e){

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

            "DELETE FROM "
            +"jadwal_distribusi "
            +"WHERE id_jadwal=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );

            return ps.executeUpdate()>0;

        }

        catch(SQLException e){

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
    public JadwalDistribusi
    getById(
            Integer id){

        JadwalDistribusi jadwal=
                null;

        try{

            String sql=

            "SELECT * "
            +"FROM jadwal_distribusi "
            +"WHERE id_jadwal=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );

            ResultSet rs=
                    ps.executeQuery();

            if(rs.next()){

                jadwal=
                        new JadwalDistribusi();

                jadwal.setIdJadwal(
                        rs.getInt(
                                "id_jadwal"
                        )
                );

                Sekolah s=
                        new Sekolah();

                s.setIdSekolah(
                        rs.getInt(
                                "id_sekolah"
                        )
                );

                jadwal.setSekolah(
                        s
                );


                User u=
                        new User();

                u.setIdUser(
                        rs.getInt(
                                "id_petugas"
                        )
                );

                jadwal.setPetugas(
                        u
                );


                jadwal.setTanggal(

                        rs.getDate(
                                "tanggal"
                        ).toLocalDate()

                );

                jadwal.setJam(

                        rs.getTime(
                                "jam"
                        ).toLocalTime()

                );

                jadwal.setStatus(
                        rs.getString(
                                "status"
                        )
                );

            }

        }

        catch(SQLException e){

            System.out.println(
                    e.getMessage()
            );
        }

        return jadwal;

    }

}