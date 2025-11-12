/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
public class KetQuaHocTap {
    private String maSinhVien; // Tham chiếu đến SinhVien
    private String maHocPhan; // Tham chiếu đến HocPhan
    private String maHocKy; // Tham chiếu đến HocKy
    private double diemThanhPhan; 
    private double diemCuoiKy;
    private double diemHe10;
    private double diemHe4; 
    private String ketQua; 

    // Constructor
    public KetQuaHocTap(String maSinhVien, String maHocPhan, String maHocKy, 
                        double diemThanhPhan, double diemCuoiKy, double diemHe10, 
                        double diemHe4, String ketQua) {
        this.maSinhVien = maSinhVien;
        this.maHocPhan = maHocPhan;
        this.maHocKy = maHocKy;
        this.diemThanhPhan = diemThanhPhan;
        this.diemCuoiKy = diemCuoiKy;
        this.diemHe10 = diemHe10;
        this.diemHe4 = diemHe4;
        this.ketQua = ketQua;
    }
    
    // Phương thức hiển thị
    public void hienThiKetQua() {
        System.out.println("Hoc phan: " + maHocPhan + " | Diem 10: " + String.format("%.1f", diemHe10) + " | Điểm 4: " + diemHe4);
    }
    public double tinhDiemTongKet() {
        double tongKet = (this.diemThanhPhan * 0.4) + (this.diemCuoiKy * 0.6);
        
        // Cập nhật thuộc tính diemHe10 (Làm tròn 2 chữ số thập phân)
        this.diemHe10 = Math.round(tongKet * 100.0) / 100.0; 
        
        return this.diemHe10;
    }
    
    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getMaHocPhan() { return maHocPhan; }
    public void setMaHocPhan(String maHocPhan) { this.maHocPhan = maHocPhan; }

    public String getMaHocKy() { return maHocKy; }
    public void setMaHocKy(String maHocKy) { this.maHocKy = maHocKy; }

    public double getDiemThanhPhan() { return diemThanhPhan; }
    public void setDiemThanhPhan(double diemThanhPhan) { this.diemThanhPhan = diemThanhPhan; }

    public double getDiemCuoiKy() { return diemCuoiKy; }
    public void setDiemCuoiKy(double diemCuoiKy) { this.diemCuoiKy = diemCuoiKy; }

    public double getDiemHe10() { return diemHe10; }
    public void setDiemHe10(double diemHe10) { this.diemHe10 = diemHe10; }

    public double getDiemHe4() { return diemHe4; }
    public void setDiemHe4(double diemHe4) { this.diemHe4 = diemHe4; }

    public String getKetQua() { return ketQua; }
    public void setKetQua(String ketQua) { this.ketQua = ketQua; }
}
