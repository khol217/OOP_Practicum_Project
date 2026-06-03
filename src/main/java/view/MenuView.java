/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.MenuController;
import helper.Validator;
import model.MenuMakanan;
import helper.UIHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

public class MenuView extends JFrame{

    //---------------------------------
    // CONTROLLER
    //---------------------------------

    MenuController controller =
            new MenuController();



    //---------------------------------
    // COMPONENT
    //---------------------------------

    JLabel lblId =
            new JLabel("ID");

    JLabel lblNama =
            new JLabel("Nama Menu");

    JLabel lblKalori =
            new JLabel("Kalori");

    JLabel lblProtein =
            new JLabel("Protein");

    JLabel lblKarbo =
            new JLabel("Karbohidrat");

    JLabel lblLemak =
            new JLabel("Lemak");

    JLabel lblTanggal =
            new JLabel("Tanggal");



    JTextField txtId =
            new JTextField();

    JTextField txtNama =
            new JTextField();

    JTextField txtKalori =
            new JTextField();

    JTextField txtProtein =
            new JTextField();

    JTextField txtKarbo =
            new JTextField();

    JTextField txtLemak =
            new JTextField();

    JTextField txtTanggal =
            new JTextField();
    // format yyyy-mm-dd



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

    public MenuView(){

        initComponents();

        loadTable();

    }



    //---------------------------------
    // GUI
    //---------------------------------

    void initComponents(){

        setTitle("Kelola Menu");

        setSize(
                1000,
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
                "KELOLA MENU MAKANAN",
                "Mengelola daftar menu makanan sehat beserta rincian kandungan gizinya",
                1000,
                this,
                new DashboardView()
        );
        add(headerPanel);

        //---------------------------------
        // INPUT (SHIFTED y BY +70)
        //---------------------------------
        lblId.setFont(UIHelper.FONT_LABEL);
        lblId.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblId.setBounds(30, 100, 120, 25);

        txtId.setFont(UIHelper.FONT_FIELD);
        txtId.setBounds(170, 100, 200, 28);

        lblNama.setFont(UIHelper.FONT_LABEL);
        lblNama.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblNama.setBounds(30, 140, 120, 25);

        txtNama.setFont(UIHelper.FONT_FIELD);
        txtNama.setBounds(170, 140, 200, 28);

        lblKalori.setFont(UIHelper.FONT_LABEL);
        lblKalori.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblKalori.setBounds(30, 180, 120, 25);

        txtKalori.setFont(UIHelper.FONT_FIELD);
        txtKalori.setBounds(170, 180, 200, 28);

        lblProtein.setFont(UIHelper.FONT_LABEL);
        lblProtein.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblProtein.setBounds(30, 220, 120, 25);

        txtProtein.setFont(UIHelper.FONT_FIELD);
        txtProtein.setBounds(170, 220, 200, 28);

        lblKarbo.setFont(UIHelper.FONT_LABEL);
        lblKarbo.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblKarbo.setBounds(30, 260, 120, 25);

        txtKarbo.setFont(UIHelper.FONT_FIELD);
        txtKarbo.setBounds(170, 260, 200, 28);

        lblLemak.setFont(UIHelper.FONT_LABEL);
        lblLemak.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblLemak.setBounds(30, 300, 120, 25);

        txtLemak.setFont(UIHelper.FONT_FIELD);
        txtLemak.setBounds(170, 300, 200, 28);

        lblTanggal.setFont(UIHelper.FONT_LABEL);
        lblTanggal.setForeground(UIHelper.COLOR_TEXT_DARK);
        lblTanggal.setBounds(30, 340, 120, 25);

        txtTanggal.setFont(UIHelper.FONT_FIELD);
        txtTanggal.setBounds(170, 340, 200, 28);

        add(lblId);
        add(txtId);
        add(lblNama);
        add(txtNama);
        add(lblKalori);
        add(txtKalori);
        add(lblProtein);
        add(txtProtein);
        add(lblKarbo);
        add(txtKarbo);
        add(lblLemak);
        add(txtLemak);
        add(lblTanggal);
        add(txtTanggal);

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
        model.addColumn("Kalori");
        model.addColumn("Protein");
        model.addColumn("Karbo");
        model.addColumn("Lemak");
        model.addColumn("Tanggal");

        table.setModel(model);
        UIHelper.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(30, 420, 940, 130);
        add(scroll);

        //---------------------------------
        // EVENT
        //---------------------------------
        btnTambah.addActionListener(e->tambah());
        btnUpdate.addActionListener(e->update());
        btnDelete.addActionListener(e->hapus());
        btnCari.addActionListener(e->cari());
        btnClear.addActionListener(e->clear());

        table.addMouseListener(
        new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                int row = table.getSelectedRow();
                txtId.setText(model.getValueAt(row,0).toString());
                txtNama.setText(model.getValueAt(row,1).toString());
                txtKalori.setText(model.getValueAt(row,2).toString());
                txtProtein.setText(model.getValueAt(row,3).toString());
                txtKarbo.setText(model.getValueAt(row,4).toString());
                txtLemak.setText(model.getValueAt(row,5).toString());
                txtTanggal.setText(model.getValueAt(row,6).toString());
            }
        });

        setVisible(true);

    }



    //---------------------------------
    // LOAD TABLE
    //---------------------------------

    void loadTable(){

        model.setRowCount(0);

        List<MenuMakanan>
        list=

        controller
        .tampilSemua();


        for(MenuMakanan m:list){

            model.addRow(

            new Object[]{

            m.getIdMenu(),

            m.getNamaMenu(),

            m.getKalori(),

            m.getProtein(),

            m.getKarbohidrat(),

            m.getLemak(),

            m.getTanggal()

            });

        }

    }



    //---------------------------------
    // INSERT
    //---------------------------------

    void tambah(){

        MenuMakanan m =
                new MenuMakanan();

        m.setNamaMenu(
                txtNama.getText());

        m.setKalori(
        Integer.parseInt(
                txtKalori.getText()));

        m.setProtein(
        Integer.parseInt(
                txtProtein.getText()));

        m.setKarbohidrat(
        Integer.parseInt(
                txtKarbo.getText()));

        m.setLemak(
        Integer.parseInt(
                txtLemak.getText()));

        m.setTanggal(

        LocalDate.parse(
                txtTanggal.getText())
        );


       
          boolean berhasil =

                controller.tambah(m);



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

        MenuMakanan m =
                new MenuMakanan();

        m.setIdMenu(

        Integer.parseInt(
                txtId.getText()));

        m.setNamaMenu(
                txtNama.getText());

        m.setKalori(
        Integer.parseInt(
                txtKalori.getText()));

        m.setProtein(
        Integer.parseInt(
                txtProtein.getText()));

        m.setKarbohidrat(
        Integer.parseInt(
                txtKarbo.getText()));

        m.setLemak(
        Integer.parseInt(
                txtLemak.getText()));

        m.setTanggal(
        LocalDate.parse(
                txtTanggal.getText())
        );


        
         boolean berhasil =

             controller.ubah(m);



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

        MenuMakanan m=

        controller.cari(

        Integer.parseInt(
                txtId.getText()));

        if(m!=null){

            txtNama.setText(
                    m.getNamaMenu());

            txtKalori.setText(
            String.valueOf(
                    m.getKalori()));

            txtProtein.setText(
            String.valueOf(
                    m.getProtein()));

            txtKarbo.setText(
            String.valueOf(
                    m.getKarbohidrat()));

            txtLemak.setText(
            String.valueOf(
                    m.getLemak()));

            txtTanggal.setText(
                    m.getTanggal()
                    .toString());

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

        txtKalori.setText("");

        txtProtein.setText("");

        txtKarbo.setText("");

        txtLemak.setText("");

        txtTanggal.setText("");

    }



    //---------------------------------
    // MAIN
    //---------------------------------

    public static void main(
            String[] args){

        new MenuView();

    }

}