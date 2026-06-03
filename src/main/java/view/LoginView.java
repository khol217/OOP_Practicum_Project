/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.LoginController;
import helper.Validator;
import model.User;
import helper.Session;
import helper.UIHelper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginView extends JFrame {

    //----------------------------------
    // COMPONENT
    //----------------------------------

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

        // Atur warna latar belakang modern
        getContentPane().setBackground(UIHelper.COLOR_BG_LIGHT);

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "LOGIN SISTEM MBG",
                "Program Makan Bergizi Gratis",
                400,
                null,
                null
        );
        add(headerPanel);

        //----------------------------------
        // USERNAME
        //----------------------------------

        lblUsername =
                new JLabel(
                "Username"
        );
        lblUsername.setFont(UIHelper.FONT_LABEL);
        lblUsername.setForeground(UIHelper.COLOR_TEXT_DARK);

        lblUsername.setBounds(
                50,
                100,
                100,
                25
        );

        add(
                lblUsername
        );


        txtUsername =
                new JTextField();
        txtUsername.setFont(UIHelper.FONT_FIELD);

        txtUsername.setBounds(
                150,
                100,
                190,
                28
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
        lblPassword.setFont(UIHelper.FONT_LABEL);
        lblPassword.setForeground(UIHelper.COLOR_TEXT_DARK);

        lblPassword.setBounds(
                50,
                145,
                100,
                25
        );

        add(
                lblPassword
        );


        txtPassword =
                new JPasswordField();
        txtPassword.setFont(UIHelper.FONT_FIELD);

        txtPassword.setBounds(
                150,
                145,
                190,
                28
        );

        add(
                txtPassword
        );



        //----------------------------------
        // BUTTON LOGIN
        //----------------------------------

        btnLogin =
                new JButton(
                "MASUK"
        );
        UIHelper.styleButton(btnLogin, true);

        btnLogin.setBounds(
                75,
                205,
                115,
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
                "KELUAR"
        );
        UIHelper.styleButton(btnExit, false);

        btnExit.setBounds(
                210,
                205,
                115,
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
