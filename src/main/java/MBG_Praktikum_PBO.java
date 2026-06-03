/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author muham
 */
import helper.UIHelper;
import view.LoginView;

public class MBG_Praktikum_PBO {

     public static void main(String[] args) {

        UIHelper.setupLookAndFeel();



        //---------------------------------
        // JALANKAN APLIKASI
        //---------------------------------

        java.awt.EventQueue
        .invokeLater(

        ()->{

            new LoginView()
            .setVisible(true);

        }

        );

    }
}
