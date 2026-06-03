/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Distribusi {

    private int idDistribusi;

    private JadwalDistribusi jadwal;

    private MenuMakanan menu;

    private int jumlahPenerima;

    private String status;

    private String keterangan;


    public Distribusi(){}


    public Distribusi(
            int idDistribusi,
            JadwalDistribusi jadwal,
            MenuMakanan menu,
            int jumlahPenerima,
            String status,
            String keterangan){

        this.idDistribusi =
                idDistribusi;

        this.jadwal =
                jadwal;

        this.menu =
                menu;

        this.jumlahPenerima =
                jumlahPenerima;

        this.status =
                status;

        this.keterangan =
                keterangan;
    }


    public int getIdDistribusi() {
        return idDistribusi;
    }

    public void setIdDistribusi(
            int idDistribusi) {

        this.idDistribusi =
                idDistribusi;
    }


    public JadwalDistribusi getJadwal() {
        return jadwal;
    }

    public void setJadwal(
            JadwalDistribusi jadwal) {

        this.jadwal =
                jadwal;
    }


    public MenuMakanan getMenu() {
        return menu;
    }

    public void setMenu(
            MenuMakanan menu) {

        this.menu =
                menu;
    }


    public int getJumlahPenerima() {
        return jumlahPenerima;
    }

    public void setJumlahPenerima(
            int jumlahPenerima) {

        this.jumlahPenerima =
                jumlahPenerima;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status =
                status;
    }


    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(
            String keterangan) {

        this.keterangan =
                keterangan;
    }


    @Override
    public String toString(){

        return status +
                " - "
                + jumlahPenerima
                + " penerima";

    }

}
