/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConnection;
import helper.PasswordHasher;
import interfacecrud.CrudInterface;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.User;

public class UserDAO
implements CrudInterface<
        User,
        Integer>{

    private Connection conn =
            DatabaseConnection
            .getConnection();



    //----------------------------------
    // INSERT USER
    //----------------------------------

    @Override
    public boolean insert(
            User user){

        try{

            String sql=

            "INSERT INTO users"

            +"(nama,"
            +"username,"
            +"password,"
            +"role)"

            +" VALUES(?,?,?,?)";


            PreparedStatement ps=
                    conn.prepareStatement(sql);


            ps.setString(
                    1,
                    user.getNama()
            );


            ps.setString(
                    2,
                    user.getUsername()
            );


            // PASSWORD HASH
            ps.setString(

                    3,

                    PasswordHasher
                    .hashPassword(

                    user.getPassword()

                    )

            );


            ps.setString(
                    4,
                    user.getRole()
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
    // UPDATE USER
    //----------------------------------

    @Override
    public boolean update(
            User user){

        try{

            String sql=

            "UPDATE users SET "

            +"nama=?,"

            +"username=?,"

            +"password=?,"

            +"role=? "

            +"WHERE id_user=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);


            ps.setString(
                    1,
                    user.getNama()
            );


            ps.setString(
                    2,
                    user.getUsername()
            );


            // HASH PASSWORD
            ps.setString(

                    3,

                    PasswordHasher
                    .hashPassword(

                    user.getPassword()

                    )

            );


            ps.setString(
                    4,
                    user.getRole()
            );


            ps.setInt(
                    5,
                    user.getIdUser()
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

            "DELETE FROM users "

            +"WHERE id_user=?";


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

            return false;

        }

    }



    //----------------------------------
    // GET BY ID
    //----------------------------------

    @Override
    public User getById(
            Integer id){

        User user=null;

        try{

            String sql=

            "SELECT * "

            +"FROM users "

            +"WHERE id_user=?";


            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id
            );


            ResultSet rs=
                    ps.executeQuery();


            if(rs.next()){

                user=
                        new User();

                user.setIdUser(
                        rs.getInt(
                                "id_user"
                        )
                );

                user.setNama(
                        rs.getString(
                                "nama"
                        )
                );

                user.setUsername(
                        rs.getString(
                                "username"
                        )
                );

                user.setPassword(
                        rs.getString(
                                "password"
                        )
                );

                user.setRole(
                        rs.getString(
                                "role"
                        )
                );

            }

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage()
            );

        }

        return user;

    }


//----------------------------------
// LOGIN
//----------------------------------

public User login(
        String username,
        String password){

    User user = null;

    try{

        String sql =

        "SELECT * FROM users "
        + "WHERE username=?";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(
                1,
                username
        );

        ResultSet rs =
                ps.executeQuery();


        if(rs.next()){

            String dbPassword =

            rs.getString(
                    "password"
            );


            //--------------------------------
            // CEK HASH PASSWORD
            //--------------------------------

            String inputHash =

            PasswordHasher
            .hashPassword(
                    password
            );


            if(

            dbPassword.equals(
                    inputHash
            )

            ){

                user =
                        new User();

                user.setIdUser(
                        rs.getInt(
                                "id_user"
                        ));

                user.setNama(
                        rs.getString(
                                "nama"
                        ));

                user.setUsername(
                        rs.getString(
                                "username"
                        ));

                user.setRole(
                        rs.getString(
                                "role"
                        ));

            }

        }

    }

    catch(Exception e){

        System.out.println(
                e.getMessage()
        );

    }

    return user;

}
    
    //----------------------------------
    // GET ALL
    //----------------------------------

    @Override
    public List<User>
    getAll(){

        List<User>
                list=
                new ArrayList<>();


        try{

            Statement st=
                    conn.createStatement();

            ResultSet rs=

            st.executeQuery(

            "SELECT * FROM users"

            );


            while(rs.next()){

                User u=
                        new User();

                u.setIdUser(
                        rs.getInt(
                                "id_user"
                        )
                );

                u.setNama(
                        rs.getString(
                                "nama"
                        )
                );

                u.setUsername(
                        rs.getString(
                                "username"
                        )
                );

                u.setPassword(
                        rs.getString(
                                "password"
                        )
                );

                u.setRole(
                        rs.getString(
                                "role"
                        )
                );

                list.add(u);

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