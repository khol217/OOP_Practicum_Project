/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Sekolah {

    private int idSekolah;
    private String namaSekolah;
    private String alamat;
    private String kecamatan;
    private String penanggungJawab;

    public Sekolah(){}

    public Sekolah(
            int idSekolah,
            String namaSekolah,
            String alamat,
            String kecamatan,
            String penanggungJawab){

        this.idSekolah=idSekolah;
        this.namaSekolah=namaSekolah;
        this.alamat=alamat;
        this.kecamatan=kecamatan;
        this.penanggungJawab=penanggungJawab;
    }

    public int getIdSekolah(){
        return idSekolah;
    }

    public void setIdSekolah(
            int idSekolah){

        this.idSekolah=idSekolah;
    }

    public String getNamaSekolah(){
        return namaSekolah;
    }

    public void setNamaSekolah(
            String namaSekolah){

        this.namaSekolah=namaSekolah;
    }

    public String getAlamat(){
        return alamat;
    }

    public void setAlamat(
            String alamat){

        this.alamat=alamat;
    }

    public String getKecamatan(){
        return kecamatan;
    }

    public void setKecamatan(
            String kecamatan){

        this.kecamatan=kecamatan;
    }

    public String getPenanggungJawab(){

        return penanggungJawab;
    }

    public void setPenanggungJawab(
            String penanggungJawab){

        this.penanggungJawab=
                penanggungJawab;
    }

    @Override
    public String toString(){

        return namaSekolah;

    }

}
