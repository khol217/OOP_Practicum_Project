/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.SekolahController;
import helper.Validator;
import model.Sekolah;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class SekolahView extends JFrame {

    //---------------------------------
    // CONTROLLER
    //---------------------------------

    private SekolahController controller =
            new SekolahController();



    //---------------------------------
    // COMPONENT
    //---------------------------------

    JLabel lblId =
            new JLabel("ID");

    JLabel lblNama =
            new JLabel("Nama Sekolah");

    JLabel lblAlamat =
            new JLabel("Alamat");

    JLabel lblKecamatan =
            new JLabel("Kecamatan");

    JLabel lblPJ =
            new JLabel("Penanggung Jawab");



    JTextField txtId =
            new JTextField();

    JTextField txtNama =
            new JTextField();

    JTextArea txtAlamat =
            new JTextArea();

    JTextField txtKecamatan =
            new JTextField();

    JTextField txtPJ =
            new JTextField();



    JButton btnTambah =
            new JButton("Tambah");

    JButton btnUpdate =
            new JButton("Update");

    JButton btnDelete =
            new JButton("Delete");

    JButton btnCari =
            new JButton("Cari");

    JButton btnClear =
            new JButton("Clear");
    
        JButton btnKembali =
        new JButton("Kembali");


    JTable table =
            new JTable();

    DefaultTableModel model;



    //---------------------------------
    // CONSTRUCTOR
    //---------------------------------

    public SekolahView(){

        initComponents();

        loadTable();

    }



    //---------------------------------
    // GUI
    //---------------------------------

    void initComponents(){

        setTitle(
                "Kelola Sekolah"
        );

        setSize(
                950,
                600
        );

        setLocationRelativeTo(
                null
        );

        setLayout(null);



        //---------------------------------
        // INPUT
        //---------------------------------

        lblId.setBounds(
                30,30,100,25);

        txtId.setBounds(
                180,30,200,25);



        lblNama.setBounds(
                30,70,120,25);

        txtNama.setBounds(
                180,70,220,25);



        lblAlamat.setBounds(
                30,110,120,25);

        JScrollPane alamatScroll =
                new JScrollPane(
                        txtAlamat
                );

        alamatScroll.setBounds(
                180,
                110,
                220,
                70
        );



        lblKecamatan.setBounds(
                30,200,120,25);

        txtKecamatan.setBounds(
                180,200,220,25);



        lblPJ.setBounds(
                30,240,150,25);

        txtPJ.setBounds(
                180,240,220,25);



        add(lblId);
        add(txtId);

        add(lblNama);
        add(txtNama);

        add(lblAlamat);
        add(alamatScroll);

        add(lblKecamatan);
        add(txtKecamatan);

        add(lblPJ);
        add(txtPJ);



        //---------------------------------
        // BUTTON
        //---------------------------------

        btnTambah.setBounds(
                500,40,100,30);

        btnUpdate.setBounds(
                620,40,100,30);

        btnDelete.setBounds(
                740,40,100,30);

        btnCari.setBounds(
                500,90,100,30);

        btnClear.setBounds(
                620,90,100,30);



        add(btnTambah);
        add(btnUpdate);

        add(btnDelete);
        add(btnCari);

        add(btnClear);

              btnKembali.setBounds(
 740,90,100,30
);

add(btnKembali);

        //---------------------------------
        // TABLE
        //---------------------------------

        model =
                new DefaultTableModel();

        model.addColumn("ID");

        model.addColumn("Nama");

        model.addColumn("Alamat");

        model.addColumn("Kecamatan");

        model.addColumn("Penanggung Jawab");


        table.setModel(model);


        JScrollPane scroll =
                new JScrollPane(
                        table
                );

        scroll.setBounds(
                30,
                330,
                850,
                180
        );

        add(scroll);



        //---------------------------------
        // EVENT
        //---------------------------------

        btnTambah.addActionListener(
                e -> tambah()
        );

        btnUpdate.addActionListener(
                e -> update()
        );

        btnDelete.addActionListener(
                e -> hapus()
        );

        btnCari.addActionListener(
                e -> cari()
        );

        btnClear.addActionListener(
                e -> clear()
        );
        
                btnKembali.addActionListener(e -> {

    new DashboardView();

    dispose();

});


        table.addMouseListener(

        new MouseAdapter(){

            public void mouseClicked(
                    MouseEvent e){

                int row =
                        table.getSelectedRow();

                txtId.setText(
                model.getValueAt(row,0)
                .toString());

                txtNama.setText(
                model.getValueAt(row,1)
                .toString());

                txtAlamat.setText(
                model.getValueAt(row,2)
                .toString());

                txtKecamatan.setText(
                model.getValueAt(row,3)
                .toString());

                txtPJ.setText(
                model.getValueAt(row,4)
                .toString());

            }

        });



        setVisible(true);

    }



    //---------------------------------
    // LOAD TABLE
    //---------------------------------

    void loadTable(){

        model.setRowCount(0);


        List<Sekolah>
        list=

        controller
        .tampilSemua();


        for(Sekolah s:list){

            model.addRow(

            new Object[]{

            s.getIdSekolah(),

            s.getNamaSekolah(),

            s.getAlamat(),

            s.getKecamatan(),

            s.getPenanggungJawab()

            });

        }

    }



    //---------------------------------
    // INSERT
    //---------------------------------

    void tambah(){

        if(

        Validator.isEmpty(
                txtNama.getText())

        ){

            JOptionPane
            .showMessageDialog(

            null,

            "Nama kosong"

            );

            return;

        }


        Sekolah s =
                new Sekolah();

        s.setNamaSekolah(
                txtNama.getText());

        s.setAlamat(
                txtAlamat.getText());

        s.setKecamatan(
                txtKecamatan.getText());

        s.setPenanggungJawab(
                txtPJ.getText());


        
         boolean berhasil =

               controller.tambah(s);



        if(berhasil){

            JOptionPane.showMessageDialog(

                    this,

                    "Data berhasil ditambah"

            );

            loadTable();

            clear();

        }

        else{

            JOptionPane.showMessageDialog(

                    this,

                    "Data gagal ditambah"

            );

        }
        
        loadTable();

        clear();

    }



    //---------------------------------
    // UPDATE
    //---------------------------------

    void update(){

        Sekolah s =
                new Sekolah();


        s.setIdSekolah(

        Integer.parseInt(
                txtId.getText()));

        s.setNamaSekolah(
                txtNama.getText());

        s.setAlamat(
                txtAlamat.getText());

        s.setKecamatan(
                txtKecamatan.getText());

        s.setPenanggungJawab(
                txtPJ.getText());


       
          boolean berhasil =

               controller.ubah(s);



        if(berhasil){

            JOptionPane.showMessageDialog(

                    this,

                    "Data berhasil diupdate"

            );

            loadTable();

            clear();

        }

        else{

            JOptionPane.showMessageDialog(

                    this,

                    "Data gagal diupdate"

            );

        }

        loadTable();

    }



    //---------------------------------
    // DELETE
    //---------------------------------

 void hapus(){

    //---------------------------------
    // VALIDASI ID
    //---------------------------------

    if(

    txtId.getText().trim()
    .isEmpty()

    ){

        JOptionPane.showMessageDialog(

                this,

                "Pilih data terlebih dahulu"

        );

        return;

    }



    //---------------------------------
    // KONFIRMASI DELETE
    //---------------------------------

    int confirm =

            JOptionPane
            .showConfirmDialog(

            this,

            "Yakin ingin menghapus data?",

            "Konfirmasi Delete",

            JOptionPane.YES_NO_OPTION

            );



    if(confirm == JOptionPane.YES_OPTION){

        try{

            int id =

                    Integer.parseInt(

                    txtId.getText()

                    );



            boolean berhasil =

                    controller
                    .hapus(id);



            if(berhasil){

                JOptionPane.showMessageDialog(

                        this,

                        "Data berhasil dihapus"

                );

                loadTable();

                clear();

            }

            else{

                JOptionPane.showMessageDialog(

                        this,

                        "Data gagal dihapus"

                );

            }

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(

                    this,

                    "Error : "
                    +e.getMessage()

            );

        }

    }

}



    //---------------------------------
    // SEARCH
    //---------------------------------

    void cari(){

        Sekolah s=

        controller.cari(

        Integer.parseInt(
                txtId.getText()));


        if(s!=null){

            txtNama.setText(
                    s.getNamaSekolah());

            txtAlamat.setText(
                    s.getAlamat());

            txtKecamatan.setText(
                    s.getKecamatan());

            txtPJ.setText(
                    s.getPenanggungJawab());

        }
           else{

            JOptionPane.showMessageDialog(

                    this,

                    "Data tidak ditemukan"

            );

        }

    }



    //---------------------------------
    // CLEAR
    //---------------------------------

    void clear(){

        txtId.setText("");

        txtNama.setText("");

        txtAlamat.setText("");

        txtKecamatan.setText("");

        txtPJ.setText("");

    }



    //---------------------------------
    // MAIN
    //---------------------------------

    public static void main(
            String[] args){

        new SekolahView();

    }

}
