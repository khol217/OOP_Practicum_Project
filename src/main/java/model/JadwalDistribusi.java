/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class JadwalDistribusi {

    private int idJadwal;

    private Sekolah sekolah;

    private User petugas;

    private LocalDate tanggal;

    private LocalTime jam;

    private String status;


    public JadwalDistribusi(){}


    public int getIdJadwal() {
        return idJadwal;
    }

    public void setIdJadwal(
            int idJadwal) {

        this.idJadwal =
                idJadwal;
    }


    public Sekolah getSekolah() {
        return sekolah;
    }

    public void setSekolah(
            Sekolah sekolah) {

        this.sekolah =
                sekolah;
    }


    public User getPetugas() {
        return petugas;
    }

    public void setPetugas(
            User petugas) {

        this.petugas =
                petugas;
    }


    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(
            LocalDate tanggal) {

        this.tanggal =
                tanggal;
    }


    public LocalTime getJam() {
        return jam;
    }

    public void setJam(
            LocalTime jam) {

        this.jam =
                jam;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status =
                status;
    }


    @Override
    public String toString(){

        return tanggal
                +" "
                +jam;

    }

}