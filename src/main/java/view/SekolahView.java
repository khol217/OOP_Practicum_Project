/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.SekolahController;
import helper.Validator;
import model.Sekolah;
import helper.UIHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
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

        // Atur latar belakang dan font
        getContentPane().setBackground(UIHelper.COLOR_BG_LIGHT);

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "KELOLA DATA SEKOLAH",
                "Mengelola daftar sekolah penerima program Makan Bergizi Gratis",
                950,
                this,
                new DashboardView()
        );
        add(headerPanel);

        //---------------------------------
        // INPUT (SHIFTED y BY +70)
        //---------------------------------
        lblId.setFont(UIHelper.FONT_LABEL);
        lblId.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblId.setBounds(30, 100, 100, 25);

        txtId.setFont(UIHelper.FONT_FIELD);
        txtId.setBounds(180, 100, 200, 28);

        lblNama.setFont(UIHelper.FONT_LABEL);
        lblNama.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblNama.setBounds(30, 140, 120, 25);

        txtNama.setFont(UIHelper.FONT_FIELD);
        txtNama.setBounds(180, 140, 220, 28);

        lblAlamat.setFont(UIHelper.FONT_LABEL);
        lblAlamat.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblAlamat.setBounds(30, 180, 120, 25);

        txtAlamat.setFont(UIHelper.FONT_FIELD);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);

        JScrollPane alamatScroll =
                new JScrollPane(
                        txtAlamat
                );
        alamatScroll.setBounds(180, 180, 220, 70);

        lblKecamatan.setFont(UIHelper.FONT_LABEL);
        lblKecamatan.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblKecamatan.setBounds(30, 270, 120, 25);

        txtKecamatan.setFont(UIHelper.FONT_FIELD);
        txtKecamatan.setBounds(180, 270, 220, 28);

        lblPJ.setFont(UIHelper.FONT_LABEL);
        lblPJ.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblPJ.setBounds(30, 310, 150, 25);

        txtPJ.setFont(UIHelper.FONT_FIELD);
        txtPJ.setBounds(180, 310, 220, 28);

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
        // BUTTONS (SHIFTED y BY +70, STYLED)
        //---------------------------------
        UIHelper.styleButton(btnTambah, true);
        UIHelper.styleButton(btnUpdate, false);
        UIHelper.styleButton(btnDelete, false);
        UIHelper.styleButton(btnCari, false);
        UIHelper.styleButton(btnClear, false);

        btnTambah.setBounds(500, 110, 100, 32);
        btnUpdate.setBounds(620, 110, 100, 32);
        btnDelete.setBounds(740, 110, 100, 32);
        btnCari.setBounds(500, 160, 100, 32);
        btnClear.setBounds(620, 160, 100, 32);

        add(btnTambah);
        add(btnUpdate);
        add(btnDelete);
        add(btnCari);
        add(btnClear);

        //---------------------------------
        // TABLE
        //---------------------------------
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Alamat");
        model.addColumn("Kecamatan");
        model.addColumn("Penanggung Jawab");

        table.setModel(model);
        UIHelper.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(30, 400, 890, 140);
        add(scroll);

        //---------------------------------
        // EVENT
        //---------------------------------
        btnTambah.addActionListener(e -> tambah());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());
        btnClear.addActionListener(e -> clear());

        table.addMouseListener(
        new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                int row = table.getSelectedRow();
                txtId.setText(model.getValueAt(row,0).toString());
                txtNama.setText(model.getValueAt(row,1).toString());
                txtAlamat.setText(model.getValueAt(row,2).toString());
                txtKecamatan.setText(model.getValueAt(row,3).toString());
                txtPJ.setText(model.getValueAt(row,4).toString());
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
