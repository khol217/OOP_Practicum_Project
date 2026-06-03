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
import model.Sekolah;

public class SekolahDAO
implements CrudInterface<Sekolah,Integer>{

    private Connection conn =
            DatabaseConnection.getConnection();



    @Override
    public boolean insert(
            Sekolah sekolah){

        try{

            String sql =

            "INSERT INTO sekolah"
            +"(nama_sekolah,"
            +"alamat,"
            +"kecamatan,"
            +"penanggung_jawab)"

            +"VALUES(?,?,?,?)";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    sekolah.getNamaSekolah()
            );

            ps.setString(
                    2,
                    sekolah.getAlamat()
            );

            ps.setString(
                    3,
                    sekolah.getKecamatan()
            );

            ps.setString(
                    4,
                    sekolah.getPenanggungJawab()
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



    @Override
    public boolean update(
            Sekolah sekolah){

        try{

            String sql=

            "UPDATE sekolah SET "

            +"nama_sekolah=?,"

            +"alamat=?,"

            +"kecamatan=?,"

            +"penanggung_jawab=? "

            +"WHERE id_sekolah=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    sekolah.getNamaSekolah()
            );

            ps.setString(
                    2,
                    sekolah.getAlamat()
            );

            ps.setString(
                    3,
                    sekolah.getKecamatan()
            );

            ps.setString(
                    4,
                    sekolah.getPenanggungJawab()
            );

            ps.setInt(
                    5,
                    sekolah.getIdSekolah()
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



    @Override
    public boolean delete(
            Integer id){

        try{

            String sql=

            "DELETE FROM sekolah "
            +"WHERE id_sekolah=?";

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



    @Override
    public Sekolah getById(
            Integer id){

        Sekolah sekolah=null;

        try{

            String sql=

            "SELECT * FROM sekolah "
            +"WHERE id_sekolah=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );

            ResultSet rs=
                    ps.executeQuery();

            if(rs.next()){

                sekolah=
                        new Sekolah();

                sekolah.setIdSekolah(
                        rs.getInt(
                                "id_sekolah"
                        )
                );

                sekolah.setNamaSekolah(
                        rs.getString(
                                "nama_sekolah"
                        )
                );

                sekolah.setAlamat(
                        rs.getString(
                                "alamat"
                        )
                );

                sekolah.setKecamatan(
                        rs.getString(
                                "kecamatan"
                        )
                );

                sekolah.setPenanggungJawab(
                        rs.getString(
                                "penanggung_jawab"
                        )
                );

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return sekolah;
    }



    @Override
    public List<Sekolah>
    getAll(){

        List<Sekolah>
                list=
                new ArrayList<>();

        try{

            Statement st=
                    conn.createStatement();

            ResultSet rs=

                    st.executeQuery(

                    "SELECT * "
                    +"FROM sekolah"

                    );

            while(rs.next()){

                Sekolah sekolah=
                        new Sekolah();

                sekolah.setIdSekolah(
                        rs.getInt(
                                "id_sekolah"
                        )
                );

                sekolah.setNamaSekolah(
                        rs.getString(
                                "nama_sekolah"
                        )
                );

                sekolah.setAlamat(
                        rs.getString(
                                "alamat"
                        )
                );

                sekolah.setKecamatan(
                        rs.getString(
                                "kecamatan"
                        )
                );

                sekolah.setPenanggungJawab(
                        rs.getString(
                                "penanggung_jawab"
                        )
                );

                list.add(
                        sekolah
                );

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
