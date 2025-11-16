/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.util.List;
import java.util.Map;

public interface IBaoCao<T> {

    public String taoBaoCaoKetQua(String maID);

    public Map<String, Integer> thongKeXepLoai(String maID);

    public List<T> lietKeCanhBao();
 
    public boolean xuatFileBaoCao(String noiDungBaoCao, String tenFile);
}
