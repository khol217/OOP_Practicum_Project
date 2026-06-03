/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;
import java.time.LocalDate;

public class MenuMakanan {

    private int idMenu;
    private String namaMenu;

    private int kalori;
    private int protein;
    private int karbohidrat;
    private int lemak;

    private LocalDate tanggal;

    public MenuMakanan(){}

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public int getKalori() {
        return kalori;
    }

    public void setKalori(int kalori) {
        this.kalori = kalori;
    }

    public int getProtein() {
        return protein;
    }

    public void setProtein(int protein) {
        this.protein = protein;
    }

    public int getKarbohidrat() {
        return karbohidrat;
    }

    public void setKarbohidrat(int karbohidrat) {
        this.karbohidrat = karbohidrat;
    }

    public int getLemak() {
        return lemak;
    }

    public void setLemak(int lemak) {
        this.lemak = lemak;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }
    
    @Override
public String toString(){

    return namaMenu;

}

}
