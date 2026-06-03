/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author muham
 */
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import view.LoginView;

public class MBG_Praktikum_PBO {

     public static void main(String[] args) {

        try {

            // memakai tampilan native OS
            UIManager.setLookAndFeel(

            UIManager
            .getSystemLookAndFeelClassName()

            );

        }

        catch(

        ClassNotFoundException |

        InstantiationException |

        IllegalAccessException |

        UnsupportedLookAndFeelException e

        ){

            System.out.println(

            "Look and Feel gagal : "

            + e.getMessage()

            );

        }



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
