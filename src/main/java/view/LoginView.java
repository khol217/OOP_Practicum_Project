/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.LoginController;
import helper.Validator;
import model.User;
import helper.Session;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginView extends JFrame {

    //----------------------------------
    // COMPONENT
    //----------------------------------

    private JLabel lblTitle;

    private JLabel lblUsername;
    private JLabel lblPassword;

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private JButton btnLogin;
    private JButton btnExit;

    LoginController controller =
            new LoginController();



    //----------------------------------
    // CONSTRUCTOR
    //----------------------------------

    public LoginView(){

        initComponents();

    }



    //----------------------------------
    // INIT GUI
    //----------------------------------

    private void initComponents(){

        setTitle(
                "Login Sistem MBG"
        );

        setSize(
                400,
                300
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(
                null
        );

        setLayout(
                null
        );



        //----------------------------------
        // TITLE
        //----------------------------------

        lblTitle =
                new JLabel(
                "LOGIN SISTEM MBG"
        );

        lblTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        lblTitle.setBounds(
                95,
                20,
                250,
                30
        );

        add(
                lblTitle
        );



        //----------------------------------
        // USERNAME
        //----------------------------------

        lblUsername =
                new JLabel(
                "Username"
        );

        lblUsername.setBounds(
                50,
                80,
                100,
                25
        );

        add(
                lblUsername
        );


        txtUsername =
                new JTextField();

        txtUsername.setBounds(
                150,
                80,
                180,
                25
        );

        add(
                txtUsername
        );



        //----------------------------------
        // PASSWORD
        //----------------------------------

        lblPassword =
                new JLabel(
                "Password"
        );

        lblPassword.setBounds(
                50,
                120,
                100,
                25
        );

        add(
                lblPassword
        );


        txtPassword =
                new JPasswordField();

        txtPassword.setBounds(
                150,
                120,
                180,
                25
        );

        add(
                txtPassword
        );



        //----------------------------------
        // BUTTON LOGIN
        //----------------------------------

        btnLogin =
                new JButton(
                "LOGIN"
        );

        btnLogin.setBounds(
                80,
                190,
                100,
                35
        );

        add(
                btnLogin
        );



        //----------------------------------
        // BUTTON EXIT
        //----------------------------------

        btnExit =
                new JButton(
                "EXIT"
        );

        btnExit.setBounds(
                210,
                190,
                100,
                35
        );

        add(
                btnExit
        );



        //----------------------------------
        // EVENT LOGIN
        //----------------------------------

        btnLogin.addActionListener(

                (ActionEvent e)

                        -> login()

        );



        //----------------------------------
        // EVENT EXIT
        //----------------------------------

        btnExit.addActionListener(

                e -> System.exit(0)

        );


        setVisible(true);

    }



    //----------------------------------
    // LOGIN FUNCTION
    //----------------------------------

    private void login(){

        String username =

                txtUsername
                .getText();

        String password =

                String.valueOf(

                txtPassword
                .getPassword()

                );



        //----------------------------------
        // VALIDASI
        //----------------------------------

        if(

                Validator.isEmpty(
                        username
                )

                ||

                Validator.isEmpty(
                        password
                )

        ){

            JOptionPane.showMessageDialog(

                    this,

                    "Username / Password kosong"

            );

            return;

        }



        //----------------------------------
        // CEK LOGIN
        //----------------------------------

        User user =

                controller.login(

                        username,

                        password

                );



        if(user != null){

    //----------------------------------
    // SIMPAN SESSION
    //----------------------------------

    Session.setUser(user);


    JOptionPane.showMessageDialog(

            this,

            "Login berhasil\n"

            +"Role : "

            +user.getRole()

    );


    new DashboardView();

    dispose();

}

        else{

            JOptionPane.showMessageDialog(

                    this,

                    "Login gagal"

            );

        }

    }



    //----------------------------------
    // MAIN
    //----------------------------------

    public static void main(
            String[] args){

        new LoginView();

    }

}
