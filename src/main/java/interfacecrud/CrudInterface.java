/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfacecrud;

import java.util.List;

public interface CrudInterface<T, K> {

    // tambah data
    boolean insert(T data);


    // ubah data
    boolean update(T data);


    // hapus berdasarkan primary key
    boolean delete(K id);


    // cari berdasarkan primary key
    T getById(K id);


    // ambil seluruh data
    List<T> getAll();

}