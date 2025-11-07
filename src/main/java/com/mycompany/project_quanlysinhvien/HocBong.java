/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.time.LocalDate;

public class HocBong {
    
    // Thuộc tính dùng làm Khóa Chính
    private String maHocBong; 

    // Mã tham chiếu
    private String maSinhVien; 
    private String maHocKy; 

    // Thông tin Học bổng
    private String tenHocBong; // Ví dụ: "Học bổng Khuyến khích học tập"
    private double giaTri; // Số tiền hoặc giá trị học bổng
    private LocalDate ngayCap; 

    // Constructor đầy đủ
    public HocBong(String maHocBong, String maSinhVien, String maHocKy, String tenHocBong, double giaTri, LocalDate ngayCap) {
        this.maHocBong = maHocBong;
        this.maSinhVien = maSinhVien;
        this.maHocKy = maHocKy;
        this.tenHocBong = tenHocBong;
        this.giaTri = giaTri;
        this.ngayCap = ngayCap;
    }
    
    // Phương thức hiển thị
    public void hienThiChiTiet() {
        System.out.println("Ma hoc bong: " + maHocBong + 
                           " | Ten: " + tenHocBong + 
                           " | Gia tri: " + String.format("%,.0f VNĐ", giaTri) +
                           " | Ngay cap: " + ngayCap);
    }
    
    // ------------------- GETTER & SETTER --------------------

    public String getMaHocBong() { return maHocBong; }
    public void setMaHocBong(String maHocBong) { this.maHocBong = maHocBong; }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getMaHocKy() { return maHocKy; }
    public void setMaHocKy(String maHocKy) { this.maHocKy = maHocKy; }

    public String getTenHocBong() { return tenHocBong; }
    public void setTenHocBong(String tenHocBong) { this.tenHocBong = tenHocBong; }

    public double getGiaTri() { return giaTri; }
    public void setGiaTri(double giaTri) { this.giaTri = giaTri; }

    public LocalDate getNgayCap() { return ngayCap; }
    public void setNgayCap(LocalDate ngayCap) { this.ngayCap = ngayCap; }
}