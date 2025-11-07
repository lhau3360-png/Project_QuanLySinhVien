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


public interface IQuanLy<T> {
    
    public boolean them(T doiTuong); 

    public boolean sua(String maID, T doiTuongMoi); 

    public boolean xoa(String maID);

    public T timKiemTheoMa(String maID);
    
    public List<T> layDanhSach();
}
