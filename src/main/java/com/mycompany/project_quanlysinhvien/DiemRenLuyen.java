/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */

public class DiemRenLuyen{
    
    // Thuộc tính dùng làm Khóa Chính
    private String maDiemRL; 

    // Mã tham chiếu (Association Key)
    private String maSinhVien; 
    private String maHocKy; 

    // Thông tin Điểm Rèn luyện
    private int tongDiem; // Tổng điểm rèn luyện (thang 100)
    private String xepLoai; // Ví dụ: "Xuất sắc", "Tốt", "Khá"
    private boolean laKetQuaCuoiCung; // Đánh dấu bản ghi chính thức

    // Constructor đầy đủ
    public DiemRenLuyen(String maDiemRL, String maSinhVien, String maHocKy, int tongDiem, String xepLoai, boolean laKetQuaCuoiCung) {
        this.maDiemRL = maDiemRL;
        this.maSinhVien = maSinhVien;
        this.maHocKy = maHocKy;
        this.tongDiem = tongDiem;
        this.xepLoai = xepLoai;
        this.laKetQuaCuoiCung = laKetQuaCuoiCung;
    }
    
    // ------------------- LOGIC & HIỂN THỊ --------------------

    public void hienThiKetQua() {
        System.out.println("Ma DRL: " + maDiemRL + 
                           " | Ky: " + maHocKy + 
                           " | Điem: " + tongDiem + 
                           " | Xep loai: " + xepLoai +
                           (laKetQuaCuoiCung ? " (Chinh thuc)" : " (Chua chot)"));
    }
    
    // ------------------- GETTER & SETTER --------------------

    public String getMaDiemRL() { return maDiemRL; }
    public void setMaDiemRL(String maDiemRL) { this.maDiemRL = maDiemRL; }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getMaHocKy() { return maHocKy; }
    public void setMaHocKy(String maHocKy) { this.maHocKy = maHocKy; }

    public int getTongDiem() { return tongDiem; }
    public void setTongDiem(int tongDiem) { this.tongDiem = tongDiem; }

    public String getXepLoai() { return xepLoai; }
    public void setXepLoai(String xepLoai) { this.xepLoai = xepLoai; }

    public boolean isLaKetQuaCuoiCung() { return laKetQuaCuoiCung; }
    public void setLaKetQuaCuoiCung(boolean laKetQuaCuoiCung) { this.laKetQuaCuoiCung = laKetQuaCuoiCung; }
}
