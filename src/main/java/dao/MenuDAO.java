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
import model.MenuMakanan;

public class MenuDAO
implements CrudInterface<MenuMakanan,Integer>{

    Connection conn =
            DatabaseConnection.getConnection();


    @Override
    public boolean insert(
            MenuMakanan menu){

        try{

            String sql=
            "INSERT INTO menu_makanan "
            +"(nama_menu,kalori,protein,"
            +"karbohidrat,lemak,tanggal)"
            +" VALUES(?,?,?,?,?,?)";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    menu.getNamaMenu()
            );

            ps.setInt(
                    2,
                    menu.getKalori()
            );

            ps.setInt(
                    3,
                    menu.getProtein()
            );

            ps.setInt(
                    4,
                    menu.getKarbohidrat()
            );

            ps.setInt(
                    5,
                    menu.getLemak()
            );

            ps.setDate(
                    6,
                    Date.valueOf(
                            menu.getTanggal()
                    )
            );

            return ps.executeUpdate()>0;

        }catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return false;
    }



    @Override
    public boolean update(
            MenuMakanan menu){

        try{

            String sql=
            "UPDATE menu_makanan SET "

            +"nama_menu=?,"

            +"kalori=?,"

            +"protein=?,"

            +"karbohidrat=?,"

            +"lemak=?,"

            +"tanggal=? "

            +"WHERE id_menu=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    menu.getNamaMenu()
            );

            ps.setInt(
                    2,
                    menu.getKalori()
            );

            ps.setInt(
                    3,
                    menu.getProtein()
            );

            ps.setInt(
                    4,
                    menu.getKarbohidrat()
            );

            ps.setInt(
                    5,
                    menu.getLemak()
            );

            ps.setDate(
                    6,
                    Date.valueOf(
                            menu.getTanggal()
                    )
            );

            ps.setInt(
                    7,
                    menu.getIdMenu()
            );

            return ps.executeUpdate()>0;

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

            "DELETE FROM menu_makanan "
            +"WHERE id_menu=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );

            return ps.executeUpdate()>0;

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return false;
    }



    @Override
    public MenuMakanan
    getById(Integer id){

        MenuMakanan menu =
                null;

        try{

            String sql=

            "SELECT * "
            +"FROM menu_makanan "
            +"WHERE id_menu=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );

            ResultSet rs=
                    ps.executeQuery();

            if(rs.next()){

                menu=
                        new MenuMakanan();

                menu.setIdMenu(
                        rs.getInt(
                                "id_menu"
                        )
                );

                menu.setNamaMenu(
                        rs.getString(
                                "nama_menu"
                        )
                );

                menu.setKalori(
                        rs.getInt(
                                "kalori"
                        )
                );

                menu.setProtein(
                        rs.getInt(
                                "protein"
                        )
                );

                menu.setKarbohidrat(
                        rs.getInt(
                                "karbohidrat"
                        )
                );

                menu.setLemak(
                        rs.getInt(
                                "lemak"
                        )
                );

                menu.setTanggal(
                        rs.getDate(
                                "tanggal"
                        ).toLocalDate()
                );

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return menu;
    }



    @Override
    public List<MenuMakanan>
    getAll(){

        List<MenuMakanan>
                list=
                new ArrayList<>();

        try{

            Statement st=
                    conn.createStatement();

            ResultSet rs=
                    st.executeQuery(

                    "SELECT * "
                    +"FROM menu_makanan"

                    );

            while(rs.next()){

                MenuMakanan m=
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

                m.setKalori(
                        rs.getInt(
                                "kalori"
                        )
                );

                m.setProtein(
                        rs.getInt(
                                "protein"
                        )
                );

                m.setKarbohidrat(
                        rs.getInt(
                                "karbohidrat"
                        )
                );

                m.setLemak(
                        rs.getInt(
                                "lemak"
                        )
                );

                m.setTanggal(
                        rs.getDate(
                                "tanggal"
                        ).toLocalDate()
                );

                list.add(m);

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
