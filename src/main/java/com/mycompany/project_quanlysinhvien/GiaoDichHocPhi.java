/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.time.LocalDateTime;

public class GiaoDichHocPhi {
    
    // Thuộc tính dùng làm Khóa Chính
    private String maGiaoDich; 

    // Mã tham chiếu (Association Key)
    private String maSinhVien; 
    private String maHocKy; 

    // Thông tin giao dịch
    private double soTien; // Dương nếu là Công nợ, Âm nếu là Nộp tiền/Hoàn trả
    private String loaiGiaoDich; // Ví dụ: "Nộp", "Công nợ", "Hoàn trả"
    private LocalDateTime thoiGianGiaoDich; 

    // Constructor đầy đủ
    public GiaoDichHocPhi(String maGiaoDich, String maSinhVien, String maHocKy, double soTien, String loaiGiaoDich, LocalDateTime thoiGianGiaoDich) {
        this.maGiaoDich = maGiaoDich;
        this.maSinhVien = maSinhVien;
        this.maHocKy = maHocKy;
        this.soTien = soTien;
        this.loaiGiaoDich = loaiGiaoDich;
        this.thoiGianGiaoDich = thoiGianGiaoDich;
    }
    
    // ------------------- LOGIC & HIỂN THỊ --------------------

    public void hienThiChiTietGiaoDich() {
        System.out.println("Ma GD: " + maGiaoDich + 
                           " | Loai: " + loaiGiaoDich + 
                           " | So tien: " + String.format("%,.0f VNĐ", soTien) +
                           " | Thoi gian: " + thoiGianGiaoDich);
    }
    
    // ------------------- GETTER & SETTER --------------------

    public String getMaGiaoDich() { return maGiaoDich; }
    public void setMaGiaoDich(String maGiaoDich) { this.maGiaoDich = maGiaoDich; }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getMaHocKy() { return maHocKy; }
    public void setMaHocKy(String maHocKy) { this.maHocKy = maHocKy; }

    public double getSoTien() { return soTien; }
    public void setSoTien(double soTien) { this.soTien = soTien; }

    public String getLoaiGiaoDich() { return loaiGiaoDich; }
    public void setLoaiGiaoDich(String loaiGiaoDich) { this.loaiGiaoDich = loaiGiaoDich; }

    public LocalDateTime getThoiGianGiaoDich() { return thoiGianGiaoDich; }
    public void setThoiGianGiaoDich(LocalDateTime thoiGianGiaoDich) { this.thoiGianGiaoDich = thoiGianGiaoDich; }
}
